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

## B. Tabel Pengujian TP19

| No. | Aksi Pengujian | Hasil yang Diharapkan | Hasil Aktual | Status |
|---|---|---|---|---|
| 1 | Mengetik nama karakter | Counter bertambah sesuai jumlah karakter | Sesuai hasil pengujian | Lulus jika sesuai |
| 2 | Menghapus isi nama | Counter kembali menjadi 0/20 | Sesuai hasil pengujian | Lulus jika sesuai |
| 3 | Mengosongkan nama | Tombol Simpan menjadi nonaktif | Sesuai hasil pengujian | Lulus jika sesuai |
| 4 | Menekan tombol Escape | Form kembali ke kondisi awal | Sesuai hasil pengujian | Lulus jika sesuai |
| 5 | Mengarahkan mouse ke kartu | Tampilan kartu berubah ketika hover | Sesuai hasil pengujian | Lulus jika sesuai |
| 6 | Mengklik kartu | Kartu menjadi terpilih | Sesuai hasil pengujian | Lulus jika sesuai |
| 7 | Mengklik kembali kartu terpilih | Status pilihan diperbarui sesuai mekanisme toggle | Sesuai hasil pengujian | Lulus jika sesuai |
| 8 | Klik dua kali pada kartu | Nama karakter masuk ke kolom nama dan mendapat fokus | Sesuai hasil pengujian | Lulus jika sesuai |
| 9 | Memilih role pada filter | Hanya karakter dengan role tersebut ditampilkan | Sesuai hasil pengujian | Lulus jika sesuai |
| 10 | Memasukkan nama tidak valid | Validasi menolak penyimpanan | Sesuai hasil pengujian | Lulus jika sesuai |
| 11 | Menekan Simpan dengan data valid | Karakter baru berhasil ditambahkan | Sesuai hasil pengujian | Lulus jika sesuai |
| 12 | Menekan Reset | Form kembali kosong | Sesuai hasil pengujian | Lulus jika sesuai |
| 13 | Tidak memilih kartu | Tombol Hapus nonaktif | Sesuai hasil pengujian | Lulus jika sesuai |
| 14 | Memilih kartu lalu menekan Hapus | Karakter dihapus setelah konfirmasi | Sesuai hasil pengujian | Lulus jika sesuai |
| 15 | Membatalkan konfirmasi Hapus | Karakter tetap berada dalam daftar | Sesuai hasil pengujian | Lulus jika sesuai |

## C. Hasil Regresi Matriks v0.7

| No. | Fitur yang Diuji | Hasil Pengujian | Perbaikan |
|---|---|---|---|
| 1 | Menambahkan karakter | Periksa hasil pengujian | Tidak ada jika berjalan normal |
| 2 | Menampilkan daftar karakter | Periksa hasil pengujian | Tidak ada jika berjalan normal |
| 3 | Validasi nama kosong | Periksa hasil pengujian | Menambahkan validasi nama |
| 4 | Validasi nama duplikat | Periksa hasil pengujian | Menolak nama yang sudah digunakan |
| 5 | Validasi panjang nama maksimal 20 karakter | Periksa hasil pengujian | Membatasi panjang nama |
| 6 | Validasi level karakter | Periksa hasil pengujian | Memastikan level sesuai ketentuan |
| 7 | Mencari karakter berdasarkan nama | Periksa hasil pengujian | Menggunakan fungsi pencarian Model |
| 8 | Menghitung rata-rata level | Periksa hasil pengujian | Menggunakan perhitungan pada Model |
| 9 | Menentukan karakter dengan level tertinggi | Periksa hasil pengujian | Menggunakan fungsi findStrongest() |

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