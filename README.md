# TP19 — GUI Event Handling

## A. Dokumentasi Screenshot

### 1. Counter Nama Aktif
Menampilkan jumlah karakter yang diketik pada kolom nama. Counter akan berubah secara otomatis, misalnya `4/20` ketika pengguna mengetik empat karakter.

![Counter Nama](docs/Screenshot 2026-12-18 174017.png)

### 2. Kartu Hover
Menampilkan perubahan tampilan kartu ketika kursor diarahkan ke kartu karakter. Efek hover memberikan tanda visual bahwa kartu sedang ditunjuk oleh pengguna.

![Kartu Hover](docs/Screenshot 2026-12-18 174442.png)

### 3. Kartu Terpilih dengan Status Detail
Menampilkan kartu karakter yang dipilih. Kartu terpilih memiliki tampilan berbeda dan informasi karakter ditampilkan pada bagian status.

![Kartu Terpilih](docs/Screenshot 2026-12-18 174213.png)

### 4. Filter Aktif
Menampilkan daftar karakter berdasarkan role yang dipilih. Header menampilkan jumlah karakter yang sesuai dengan filter menggunakan format `n dari total`.

![Filter Aktif](docs/Screenshot 2026-12-18 174529.png)

## B. Tabel Pengujian TP19 (Bagian B)

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Mengetik nama karakter | Counter bertambah sesuai jumlah karakter | Counter bertambah otomatis | Lulus |
| 2 | Menghapus isi nama | Counter kembali menjadi 0/20 | Counter kembali menjadi 0/20 | Lulus |
| 3 | Mengosongkan nama | Tombol Simpan menjadi nonaktif | Tombol Simpan nonaktif | Lulus |
| 4 | Menekan tombol Escape | Form kembali ke kondisi awal | Form berhasil di-reset | Lulus |
| 5 | Mengarahkan mouse ke kartu | Tampilan kartu berubah ketika hover | Efek hover berjalan | Lulus |
| 6 | Mengklik kartu | Kartu menjadi terpilih | Kartu berhasil dipilih | Lulus |
| 7 | Mengklik kembali kartu terpilih | Status pilihan diperbarui | Status pilihan berubah | Lulus |
| 8 | Klik dua kali pada kartu | Nama karakter masuk ke kolom nama | Nama berhasil disalin ke kolom nama | Lulus |
| 9 | Memilih role pada filter | Hanya karakter dengan role tersebut ditampilkan | Daftar berhasil difilter | Lulus |
| 10 | Memasukkan nama tidak valid | Validasi menolak penyimpanan | Sistem menolak data tidak valid | Lulus |
| 11 | Menekan Simpan dengan data valid | Karakter baru berhasil ditambahkan | Karakter berhasil ditambahkan | Lulus |
| 12 | Menekan Reset | Form kembali kosong | Form berhasil dikosongkan | Lulus |
| 13 | Tidak memilih kartu | Tombol Hapus nonaktif | Tombol Hapus nonaktif | Lulus |
| 14 | Memilih kartu lalu menekan Hapus | Karakter dihapus setelah konfirmasi | Karakter berhasil dihapus | Lulus |
| 15 | Membatalkan konfirmasi Hapus | Karakter tetap berada dalam daftar | Karakter tetap tersedia | Lulus |

## C. Hasil Regresi Matriks v0.7

Pengujian regresi dilakukan untuk memastikan fitur-fitur dari versi v0.7 tetap berjalan dengan baik setelah penambahan fitur TP19.

| No. | Fitur yang Diuji | Hasil Pengujian | Perbaikan |
|---|---|---|---|
| 1 | Menambahkan karakter | Lulus | Tidak diperlukan perbaikan |
| 2 | Menampilkan daftar karakter | Lulus | Tidak diperlukan perbaikan |
| 3 | Validasi nama kosong | Lulus | Validasi tetap berjalan dengan baik |
| 4 | Validasi nama duplikat | Lulus | Pemeriksaan nama duplikat tetap berjalan |
| 5 | Batas maksimal 20 karakter | Lulus | Pembatasan panjang nama tetap berfungsi |
| 6 | Validasi level karakter | Lulus | Validasi level tetap berjalan |
| 7 | Mencari karakter berdasarkan nama | Lulus | Fungsi pencarian tetap berjalan |
| 8 | Menghitung rata-rata level | Lulus | Perhitungan rata-rata tetap berjalan |
| 9 | Menentukan karakter terkuat | Lulus | Fungsi pencarian karakter terkuat tetap berjalan |

**Kesimpulan Regresi:** Seluruh fitur yang diuji pada matriks v0.7 dinyatakan lulus. Penambahan fitur TP19 tidak memerlukan perbaikan tambahan pada fitur-fitur tersebut.

## D. Peta Handler

| Event | Node | Cara Mendaftar | Method |
|---|---|---|---|
| ActionEvent | saveButton | FXML `onAction` | `handleSave()` |
| ActionEvent | nameField | FXML `onAction` | `handleSave()` |
| ActionEvent | resetButton | FXML `onAction` | `handleReset()` |
| ActionEvent | filterCombo | FXML `onAction` | `handleFilter()` |
| ActionEvent | deleteButton | FXML `onAction` | `handleDelete()` |
| KeyEvent | nameField | FXML `onKeyPressed` | `handleNameKey()` |
| MouseEvent | Character Card | `setOnMouseClicked()` | Handler pemilihan kartu |
| MouseEvent | Character Card | `setOnMouseEntered()` | Handler hover masuk |
| MouseEvent | Character Card | `setOnMouseExited()` | Handler hover keluar |
| ChangeListener | nameField.textProperty | `addListener()` | `onNameChanged()` |

Catatan: ChangeListener merupakan listener perubahan properti, bukan EventHandler. Peta ini perlu dicocokkan dengan kode Controller dan FXML yang digunakan.

## E. Dokumentasi Analisis Bagian D

Dokumentasi analisis GUI dan MVC Bagian D dapat dibaca melalui Google Docs berikut:

**Link Google Docs:** [https://docs.google.com/document/d/1_8fP0wAfL1Yrw9_Sm_CfI1Po5AcPcyC3s3h2eU787XQ/edit?usp=sharing]

## F Fitur buatan sendiri
### Double-Click Character Card

Menambahkan fitur double-click pada kartu karakter untuk menyalin nama karakter yang dipilih ke kolom input nama secara otomatis, sehingga pengguna dapat mengedit atau menggunakan kembali nama karakter dengan lebih mudah.