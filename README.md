# Tugas Praktikum I/O Java (GUI Version) ☕

Welcome to the VS Code Java world! Repositori ini berisi penyelesaian Tugas Praktikum 3.5 mengenai operasi Input/Output (I/O) di Java. Pada tugas ini, program dikembangkan menggunakan antarmuka grafis (GUI) memanfaatkan *library* `javax.swing` (`JFileChooser` dan `JOptionPane`), sehingga interaksi pengguna lebih intuitif melalui jendela dialog.

## 📁 Folder Structure

The workspace contains the following main folders by default:

- `src`: Folder utama untuk menyimpan *source code* dan file pendukung. Di proyek ini berisi:
  - `FileCopyGUI.java` : Program untuk menyalin (copy) file secara *byte per byte* menggunakan jendela pemilihan file.
  - `VowelCounter.java` : Program pembaca file teks (`.txt`) untuk menghitung total kemunculan huruf vokal (A, I, U, E, O).
  - `sumber.txt` : File teks *dummy* yang disediakan untuk memudahkan pengujian kedua program di atas.
- `bin`: Folder tempat file *compiled output* (berakhiran `.class`) akan di-generate secara otomatis oleh VS Code.
- `lib`: Folder untuk menyimpan dependensi eksternal *(Catatan: Proyek ini hanya menggunakan library bawaan Java, sehingga folder ini kosong/tidak digunakan)*.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## 🚀 Cara Menjalankan Program (Getting Started)

Karena aplikasi ini sudah mengadopsi antarmuka grafis, cara menjalankannya sangat mudah dan tidak lagi membutuhkan argumen dari terminal:

1. Buka folder proyek ini di **Visual Studio Code**.
2. Masuk ke dalam folder `src` dan buka salah satu file Java (`FileCopyGUI.java` atau `VowelCounter.java`).
3. Klik tombol **Run (Play)** di pojok kanan atas editor VS Code.
4. Ikuti instruksi pada kotak dialog *pop-up* yang muncul di layar Anda.

---
*Tugas Praktikum - Politeknik Negeri Malang (Polinema) PSDKU Lumajang.*