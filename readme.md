# Character Manager FX v0.7 — Kelompok [5]

Migrasi Character Manager dari Swing (v0.6) ke JavaFX + FXML (v0.7).
Mata Kuliah Java Visual (SIH-6406) · UNPRI Prodi Sistem Informasi.

## Anggota dan Peran
| Nama | NIM | Peran | Username GitHub | Branch |
|------|-----|-------|-----------------|--------|
| [Katerina Hutagalung] | [253303621250] | Model Manager      | [KaterinaHutagalung] | feature/model |
| [Melinda Sabella Br Sebayang] | [253303621264] | View Manager       | [melindasebayang1] | feature/view |
| [Tisa Kiranta Br Tarigan] | [253303621277] | Controller Manager | [tisakiranta] | feature/controller |

## Teknologi
Java 17 · JavaFX 21 · Maven · Scene Builder · VS Code

## Cara Menjalankan
    git clone [url-repo]
    cd [nama-repo]
    mvn javafx:run

## Struktur Project
    src/main/java/com/unpri/charactermanager/
      CharacterManagerApp.java
      model/       (Model Manager)
      view/        (CharacterController — Controller Manager)
    src/main/resources/com/unpri/charactermanager/view/
      CharacterView.fxml   (View Manager)

## Alur MVC (tombol Simpan)
View (klik Simpan) -> Controller.handleSave() -> Model.addCharacter()
-> Controller.refreshList() -> View (kartu dan bar status diperbarui)

## Screenshot
![Aplikasi kosong] ![alt text](01-kosong.png)
![Aplikasi berisi data] ![alt text](02-data.png)
![Pesan error validasi] ![alt text](03-error.png)
![Scene Builder](docs/04-scene-builder.png)

## Bukti Model Bersih
Perintah: grep -rn "javafx\|javax.swing" src/main/java/com/unpri/charactermanager/model
Hasil: (kosong)

## Tabel Uji
| No | Input | Hasil diharapkan | Hasil nyata | Lapisan yang menangkap |
|----|-------|------------------|-------------|------------------------|
| 1 | Nama kosong | Menampilkan pesan "Nama tidak boleh kosong" | Menampilkan pesan validasi nama | Model / Controller |
| 2 | Level 0 | Menolak karakter karena level tidak valid | Karakter tidak berhasil ditambahkan | Model |
| 3 | Nama karakter duplikat | Menampilkan pesan bahwa nama karakter sudah digunakan | Karakter duplikat ditolak | Model |
| 4 | Nama karakter valid | Karakter berhasil ditambahkan ke daftar | Karakter berhasil ditambahkan | Controller / Model |
| 5 | Menghapus karakter yang tersedia | Karakter berhasil dihapus dari daftar | Karakter berhasil dihapus | Controller / Model |
| 6 | Nama hanya berisi spasi | Menampilkan pesan "Nama tidak boleh kosong" | Nama ditolak oleh validasi | Model |
| 7 | Level melebihi batas maksimum | Menolak karakter dengan level tidak valid | Karakter tidak berhasil ditambahkan | Model |
| 8 | Tipe karakter tidak dipilih | Menampilkan pesan bahwa tipe karakter wajib dipilih | Input ditolak oleh validasi | Controller |
| 9 | Menambahkan lebih dari 15 karakter | Menolak penambahan karakter ke-16 | Penambahan karakter ditolak | Model |
| 10 | Nama "Gandalf", tipe MAGE, level 5 | Karakter berhasil dibuat dan ditampilkan pada daftar | Karakter berhasil ditambahkan | Controller / Model |

## Kolaborasi Git
- Merge strategy: [Squash and merge / Merge commit]
- Pull Request yang sudah merged:
  - [PR #1 judul](url)
  - [PR #2 judul](url)
  - [PR #3 judul](url)

## Pembagian Kerja (jika kelompok 2 orang, tulis perangkapan peran)
[uraian singkat]

## Analisis Individu (Google Docs, Bagian E di AP22)
- [Nama 1]: (https://drive.google.com/drive/folders/1GDpGSehpl1rFAJP5rvpOAjihPJ6iotqP)
- [Nama 2]: (https://drive.google.com/file/d/1amrlB69u9_TdT9xmmJbUV_x59rCXgIld/view?usp=drive_link)
- [Nama 3]: (https://drive.google.com/file/d/1JySNmVMBavL3sczMWIEWQ2_XO_pnU9Pz/view?usp=drive_link)


