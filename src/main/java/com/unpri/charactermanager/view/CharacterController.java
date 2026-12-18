
package com.unpri.charactermanager.view;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import java.util.List;
import java.util.Locale;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Control;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.VBox;

public class CharacterController {

    private static final String ALL_ROLES = "SEMUA";

    @FXML private Label countLabel;
    @FXML private Label nameCounter;
    @FXML private Label messageLabel;
    @FXML private Label statusLabel;
    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeCombo;
    @FXML private ComboBox<String> filterCombo;
    @FXML private Spinner<Integer> levelSpinner;
    @FXML private Button saveButton;
    @FXML private Button resetButton;
    @FXML private Button deleteButton;
    @FXML private VBox cardsBox;

    private CharacterManager manager;
    private Label selectedCard;
    private Character selectedCharacter;

    @FXML
    private void initialize() {
        typeCombo.getItems().setAll(CharacterType.values());
        typeCombo.getSelectionModel().selectFirst();

        levelSpinner.setValueFactory(
                new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 99, 1));
        levelSpinner.setEditable(true);

        filterCombo.getItems().clear();
        filterCombo.getItems().add(ALL_ROLES);

        for (CharacterType type : CharacterType.values()) {
            filterCombo.getItems().add(type.name());
        }

        filterCombo.getSelectionModel().selectFirst();

        saveButton.setDisable(true);
        deleteButton.setDisable(true);

        nameField.textProperty().addListener(
                (observable, oldText, newText) -> onNameChanged(newText));

        clearMessage();
        refreshList();
    }

    public void setManager(CharacterManager manager) {
        this.manager = manager;
        refreshList();
    }

   private void onNameChanged(String newText) {
    String text = newText == null ? "" : newText;

    nameCounter.setText(text.length() + "/20");

    saveButton.setDisable(
            text.trim().isEmpty() || text.length() > 20
    );

    clearMessage();
}

    @FXML
    private void handleNameKey(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            nameField.requestFocus();
            event.consume();
        }
    }

    @FXML
    private void handleSave() {
        clearMessage();

        String name = nameField.getText() == null
                ? ""
                : nameField.getText().trim();

        String nameProblem = validateName(name);

        if (nameProblem != null) {
            showError(nameProblem, nameField);
            nameField.requestFocus();
            return;
        }

        if (manager == null) {
            showError("Model belum terhubung", nameField);
            return;
        }

        int level;

        try {
            levelSpinner.commitValue();

            String rawLevel = levelSpinner.isEditable()
                    && levelSpinner.getEditor() != null
                    ? levelSpinner.getEditor().getText().trim()
                    : String.valueOf(levelSpinner.getValue());

            level = Integer.parseInt(rawLevel);

        } catch (NumberFormatException ex) {
            showError("Level harus berupa angka", levelSpinner);
            levelSpinner.requestFocus();
            return;
        }

        CharacterType role = typeCombo.getValue();

        if (role == null) {
            showError("Role wajib dipilih", typeCombo);
            typeCombo.requestFocus();
            return;
        }

        try {
            Character created = new Character(name, role, level);
            manager.addCharacter(created);

        } catch (IllegalArgumentException ex) {
            String message = ex.getMessage() == null || ex.getMessage().isBlank()
                    ? "Data karakter tidak valid"
                    : ex.getMessage();

            showError(message, levelSpinner);
            levelSpinner.requestFocus();
            return;
        }

        resetForm();
        showSuccess("Tersimpan: " + name);
        nameField.requestFocus();

        refreshList();
    }

    @FXML
    private void handleReset() {
        resetForm();
        nameField.requestFocus();
    }

    
    @FXML
private void handleFilter() {
    if (manager != null) {
        refreshList();

        String selectedRole = filterCombo.getValue();

        if (selectedRole == null || ALL_ROLES.equals(selectedRole)) {
            statusLabel.setText("Menampilkan semua karakter");
        } else {
            statusLabel.setText("Filter aktif: " + selectedRole);
        }
    }
}

    @FXML
    private void handleDelete() {
        if (selectedCharacter == null || manager == null) {
            return;
        }

        Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
        confirmation.setTitle("Konfirmasi Hapus");
        confirmation.setHeaderText("Hapus karakter?");

        confirmation.setContentText(
                "Apakah kamu yakin ingin menghapus "
                        + selectedCharacter.getName() + "?");

        ButtonType result = confirmation.showAndWait()
                .orElse(ButtonType.CANCEL);

        if (result != ButtonType.OK) {
            return;
        }

        String deletedName = selectedCharacter.getName();

        manager.removeCharacter(deletedName);

        selectedCard = null;
        selectedCharacter = null;

        deleteButton.setDisable(true);

        refreshList();

        statusLabel.setText(
                "Karakter " + deletedName + " berhasil dihapus.");
    }

    private String validateName(String name) {
        if (name.isEmpty()) {
            return "Nama wajib diisi";
        }

        if (name.length() < 3 || name.length() > 20) {
            return "Nama harus 3-20 karakter";
        }

        if (!name.matches("[A-Za-z ]+")) {
            return "Nama hanya huruf dan spasi";
        }

        if (manager != null && manager.isNameTaken(name)) {
            return "Nama sudah dipakai";
        }

        return null;
    }

    private List<Character> visibleCharacters() {
        String choice = filterCombo.getValue();

        if (choice == null || ALL_ROLES.equals(choice)) {
            return manager.getAllCharacters();
        }

        return manager.findByType(CharacterType.valueOf(choice));
    }

    private void refreshList() {
        cardsBox.getChildren().clear();

        selectedCard = null;
        selectedCharacter = null;

        deleteButton.setDisable(true);

        if (manager == null) {
            cardsBox.getChildren().add(
                    createEmptyLabel("Belum ada karakter tersimpan"));

            setSummaryText(0, "Menunggu Model");
            return;
        }

        List<Character> characters = visibleCharacters();

        if (characters.isEmpty()) {
            cardsBox.getChildren().add(
                    createEmptyLabel("Tidak ada karakter pada filter ini"));

        } else {
            for (Character character : characters) {
                cardsBox.getChildren().add(createCard(character));
            }
        }

        int total = manager.getTotalCharacters();

        countLabel.setText(
                characters.size() == total
                        ? total + " karakter"
                        : characters.size() + " dari " + total + " karakter");

        setSummaryText(total, "Siap");
    }

    private Label createEmptyLabel(String text) {
        Label empty = new Label(text);

        empty.setStyle(
                "-fx-text-fill: #636e72;"
                        + "-fx-font-style: italic;"
                        + "-fx-padding: 12 4;");

        return empty;
    }

    private void setSummaryText(int total, String stateText) {
        double average = manager == null
                ? 0.0
                : manager.getAverageLevel();

        String formatted = String.format(Locale.US, "%.1f", average);

        statusLabel.setText(
                "Total: " + total
                        + " karakter | Rata-rata Lv: "
                        + formatted + " | " + stateText);
    }

    private Label createCard(Character character) {
        Label card = new Label(
                character.getName()
                        + " | " + character.getType()
                        + " | Lv." + character.getLevel()
                        + " | HP:" + character.getHitPoints()
                        + " | ATK:" + character.getAttackPower());

        card.setMaxWidth(Double.MAX_VALUE);

        card.setStyle(
                "-fx-background-color: #dfe6e9;"
                        + "-fx-background-radius: 6;"
                        + "-fx-padding: 8 12;");

        // Event: Mouse masuk ke kartu (Hover)
       card.setOnMouseEntered(event -> {
    if (card != selectedCard) {
        card.setStyle(
                "-fx-background-color: #a29bfe;"
                        + "-fx-text-fill: white;"
                        + "-fx-background-radius: 6;"
                        + "-fx-padding: 8 12;"
                        + "-fx-cursor: hand;");
    }

        });

        // Event: Mouse keluar dari kartu
card.setOnMouseExited(event -> {
    if (card != selectedCard) {
        card.setStyle(
                "-fx-background-color: #dfe6e9;"
                        + "-fx-text-fill: black;"
                        + "-fx-background-radius: 6;"
                        + "-fx-padding: 8 12;"
                        + "-fx-cursor: hand;");
    }
        });

        // Event: Klik satu kali atau dua kali
        card.setOnMouseClicked(event -> {

            if (event.getClickCount() == 2) {

                // Double-click: masukkan nama ke kolom input
                nameField.setText(character.getName());

                nameField.requestFocus();

                nameField.positionCaret(
                        nameField.getText().length());

            } else if (event.getClickCount() == 1) {

                // Single-click: pilih kartu
                selectCard(card, character);
            }
        });

        return card;
    }

    private void selectCard(Label card, Character character) {

        if (selectedCard == card) {

           card.setStyle(
        "-fx-background-color: #6c5ce7;"
                + "-fx-text-fill: white;"
                + "-fx-font-weight: bold;"
                + "-fx-border-color: #4834d4;"
                + "-fx-border-width: 2;"
                + "-fx-border-radius: 6;"
                + "-fx-background-radius: 6;"
                + "-fx-padding: 8 12;"
                + "-fx-cursor: hand;");

            selectedCard = null;
            selectedCharacter = null;

            deleteButton.setDisable(true);

            setSummaryText(manager.getTotalCharacters(), "Siap");
            return;
        }

        if (selectedCard != null) {
            selectedCard.setStyle(
                    "-fx-background-color: #dfe6e9;"
                            + "-fx-background-radius: 6;"
                            + "-fx-padding: 8 12;");
        }

        selectedCard = card;
        selectedCharacter = character;

        card.setStyle(
                "-fx-background-color: #6c5ce7;"
                        + "-fx-text-fill: white;"
                        + "-fx-background-radius: 6;"
                        + "-fx-padding: 8 12;");

        deleteButton.setDisable(false);

        statusLabel.setText(
                "Terpilih: " + character.getName()
                        + " | Role: " + character.getType()
                        + " | Level: " + character.getLevel()
                        + " | HP: " + character.getHitPoints()
                        + " | ATK: " + character.getAttackPower());
    }

    private void resetForm() {
        nameField.clear();

        typeCombo.getSelectionModel().selectFirst();

        if (levelSpinner.getValueFactory() != null) {
            levelSpinner.getValueFactory().setValue(1);
        }

        if (levelSpinner.getEditor() != null) {
            levelSpinner.getEditor().setText("1");
        }

        clearMessage();
    }

    private void showError(String text, Control source) {
        messageLabel.setText(text);
        messageLabel.setStyle("-fx-text-fill: #d63031;");

        if (source != null) {
            source.setStyle(
                    "-fx-border-color: #d63031;"
                            + "-fx-border-width: 2;");
        }
    }

    private void showSuccess(String text) {
        messageLabel.setText(text);
        messageLabel.setStyle("-fx-text-fill: #0a8f6a;");
    }

    private void clearMessage() {
        messageLabel.setText(" ");
        messageLabel.setStyle("");

        nameField.setStyle("");
        typeCombo.setStyle("");
        levelSpinner.setStyle("");
    }
}
