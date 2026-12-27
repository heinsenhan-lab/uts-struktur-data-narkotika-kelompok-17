# AI Usage Disclosure

Dokumen ini menjelaskan penggunaan Artificial Intelligence (AI) selama pengembangan proyek **Sistem Pengelolaan Data Putusan Narkotika** untuk memenuhi tugas Ujian Tengah Semester (UTS) dan Ujian Akhir Semester (UAS) mata kuliah Struktur Data, Universitas Muhammadiyah Malang.

## 1. Identitas Penggunaan AI

| Keterangan | Detail |
|---|---|
| AI Tool | ChatGPT |
| Platform | OpenAI |
| Pengguna | Farhan Nugi Dwirafif dan Muhammad Nurul Iman |
| Metode penggunaan | Satu akun dan satu percakapan ChatGPT yang digunakan bersama |
| Tujuan | Konsultasi konsep, perencanaan, implementasi, debugging, pengujian, analisis, dan dokumentasi |

Kedua anggota menggunakan satu percakapan ChatGPT yang sama agar konteks, riwayat diskusi, keputusan teknis, dan perkembangan proyek tetap tersambung. Penggunaan AI dilakukan secara bersama-sama maupun bergantian sesuai kebutuhan pengerjaan.

## 2. Rincian Penggunaan AI

### A. Pemahaman Persyaratan dan Perencanaan Proyek

- **Tanggal:** Selama pengerjaan UTS dan UAS.
- **Anggota:** Farhan Nugi Dwirafif dan Muhammad Nurul Iman.
- **Tujuan:** Memahami persyaratan tugas dan menyusun tahapan pengembangan.
- **Ringkasan prompt:** Meminta penjelasan panduan UTS dan UAS, kebutuhan aplikasi, struktur proyek, pembagian pekerjaan, dan persyaratan implementasi.
- **Bagian yang digunakan:** Penjelasan persyaratan, daftar kebutuhan, dan arahan tahapan pengerjaan.
- **Perubahan oleh anggota:** Menyesuaikan rencana kerja berdasarkan panduan tugas dan keputusan kelompok.
- **Verifikasi:** Membandingkan hasil perencanaan dengan dokumen panduan UTS dan UAS.

### B. Perancangan dan Implementasi Struktur Data

- **Tanggal:** Selama pengerjaan UTS dan UAS.
- **Anggota:** Farhan Nugi Dwirafif dan Muhammad Nurul Iman.
- **Tujuan:** Memahami dan mengembangkan struktur data menggunakan Java.
- **Ringkasan prompt:** Meminta penjelasan konsep, algoritma operasi, dan contoh implementasi Dynamic Array, Stack, Queue, Binary Tree, Binary Search Tree, dan AVL Tree.
- **Bagian yang digunakan:** Penjelasan konsep, contoh algoritma, dan saran perbaikan kode.
- **Perubahan oleh anggota:** Menyesuaikan implementasi dengan kebutuhan aplikasi, struktur package, dan ketentuan penggunaan struktur data buatan sendiri.
- **Verifikasi:** Menguji operasi struktur data melalui unit test dan integration test.

### C. Implementasi Graph dan Traversal

- **Tanggal:** Selama pengerjaan UAS.
- **Anggota:** Muhammad Nurul Iman dan Farhan Nugi Dwirafif.
- **Tujuan:** Memahami representasi graph dan implementasi algoritma BFS serta DFS.
- **Ringkasan prompt:** Meminta penjelasan adjacency list, operasi vertex dan edge, penggunaan Queue dan Stack, visited, serta alur BFS dan DFS.
- **Bagian yang digunakan:** Penjelasan konsep graph, contoh traversal, dan saran implementasi.
- **Perubahan oleh anggota:** Menyesuaikan aturan hubungan antarputusan berdasarkan jenis narkotika atau pasal terbukti, serta mengintegrasikan graph dengan data putusan.
- **Verifikasi:** Menjalankan pengujian graph, operasi vertex dan edge, siklus, vertex terisolasi, dan traversal dari beberapa titik awal.

### D. Implementasi Minimum Spanning Tree

- **Tanggal:** Selama pengerjaan UAS.
- **Anggota:** Farhan Nugi Dwirafif dan Muhammad Nurul Iman.
- **Tujuan:** Memahami dan mengimplementasikan Minimum Spanning Tree menggunakan algoritma Kruskal.
- **Ringkasan prompt:** Meminta penjelasan algoritma Kruskal, Disjoint Set, Union-Find, pengurutan edge, dan penentuan bobot.
- **Bagian yang digunakan:** Penjelasan algoritma, contoh perhitungan, dan saran implementasi.
- **Perubahan oleh anggota:** Menggunakan selisih absolut lama vonis dalam bulan sebagai bobot edge dan mengintegrasikan algoritma Kruskal dengan graph proyek.
- **Verifikasi:** Memeriksa edge terpilih, edge ditolak, total bobot, jumlah komponen, serta kondisi graph terhubung dan tidak terhubung.

### E. Pengolahan Dataset Putusan

- **Tanggal:** Selama pengerjaan UTS dan UAS.
- **Anggota:** Farhan Nugi Dwirafif dan Muhammad Nurul Iman.
- **Tujuan:** Membantu pengolahan dan pemeriksaan dataset putusan pengadilan.
- **Ringkasan prompt:** Meminta bantuan memahami ekstraksi dokumen PDF, penyusunan data CSV, dan penanganan informasi yang tidak lengkap.
- **Bagian yang digunakan:** Arahan ekstraksi, struktur kolom CSV, dan pemeriksaan data.
- **Perubahan oleh anggota:** Menyesuaikan hasil ekstraksi dan dataset berdasarkan dokumen putusan yang menjadi sumber.
- **Verifikasi:** Memeriksa jumlah record, keunikan Case ID, format CSV, dan kesesuaian informasi dengan dokumen sumber.

### F. Integrasi Fitur Aplikasi

- **Tanggal:** Selama pengerjaan UAS.
- **Anggota:** Farhan Nugi Dwirafif dan Muhammad Nurul Iman.
- **Tujuan:** Mengintegrasikan struktur data dan algoritma ke dalam aplikasi pengelolaan putusan.
- **Ringkasan prompt:** Meminta bantuan memahami alur integrasi Binary Tree, BST, AVL Tree, Graph, BFS, DFS, dan Kruskal MST dengan PutusanDataManager serta Main.java.
- **Bagian yang digunakan:** Penjelasan alur program, saran integrasi antarkelas, dan contoh kode menu demonstrasi.
- **Perubahan oleh anggota:** Menyesuaikan kode dengan struktur kelas dan method yang telah tersedia dalam proyek.
- **Verifikasi:** Melakukan build, menjalankan aplikasi, dan menguji menu serta operasi yang telah diintegrasikan.

### G. Debugging dan Pengujian

- **Tanggal:** Selama pengerjaan UTS dan UAS.
- **Anggota:** Farhan Nugi Dwirafif dan Muhammad Nurul Iman.
- **Tujuan:** Menemukan dan memperbaiki kesalahan implementasi.
- **Ringkasan prompt:** Memberikan pesan error, potongan kode, dan keluaran terminal untuk meminta analisis penyebab masalah.
- **Bagian yang digunakan:** Penjelasan error dan arahan perbaikan terkait Java, Maven, JUnit, struktur data, dan algoritma.
- **Perubahan oleh anggota:** Memeriksa dan menerapkan perbaikan yang sesuai pada kode serta konfigurasi proyek.
- **Verifikasi:** Menjalankan kembali pengujian menggunakan Maven, termasuk perintah `mvn clean test`.

### H. Analisis Kinerja dan Eksperimen

- **Tanggal:** Selama pengerjaan UAS.
- **Anggota:** Farhan Nugi Dwirafif dan Muhammad Nurul Iman.
- **Tujuan:** Memahami metrik dan menyusun analisis kinerja struktur data serta algoritma.
- **Ringkasan prompt:** Meminta penjelasan skenario eksperimen untuk subset 10, 25, dan 50 putusan serta metrik tinggi tree, perbandingan key, rotasi AVL, vertex dan edge yang diperiksa, dan biaya MST.
- **Bagian yang digunakan:** Arahan pengukuran, interpretasi kompleksitas, dan format pencatatan hasil.
- **Perubahan oleh anggota:** Menjalankan eksperimen pada program dan mencatat hasil pengukuran yang diperoleh.
- **Verifikasi:** Membandingkan catatan dengan keluaran program dan hasil pengujian, kemudian mendokumentasikannya pada `docs/trace/` atau dokumentasi eksperimen terkait.

### I. Penggunaan Git dan GitHub

- **Tanggal:** Selama pengerjaan UTS dan UAS.
- **Anggota:** Farhan Nugi Dwirafif dan Muhammad Nurul Iman.
- **Tujuan:** Memahami alur kolaborasi dan pengelolaan perubahan repository.
- **Ringkasan prompt:** Meminta panduan penggunaan branch, staging, commit, push, Pull Request, review, merge, dan tag.
- **Bagian yang digunakan:** Penjelasan perintah Git dan alur kolaborasi repository.
- **Perubahan oleh anggota:** Menjalankan perintah Git dan mengelola perubahan repository sesuai pembagian pekerjaan kelompok.
- **Verifikasi:** Memeriksa status repository, riwayat commit, Pull Request, review, branch, dan tag melalui GitHub.

### J. Penyusunan Dokumentasi

- **Tanggal:** Selama pengerjaan UTS dan UAS.
- **Anggota:** Farhan Nugi Dwirafif dan Muhammad Nurul Iman.
- **Tujuan:** Menyusun dokumentasi teknis dan administratif proyek.
- **Ringkasan prompt:** Meminta bantuan menyusun dan memperbaiki README.md, CONTRIBUTIONS.md, AI_USAGE.md, Architecture Decision Records (ADR), dan dokumentasi eksperimen.
- **Bagian yang digunakan:** Struktur dokumentasi, penjelasan keputusan teknis, petunjuk menjalankan aplikasi, dan format pengungkapan penggunaan AI.
- **Perubahan oleh anggota:** Menyesuaikan dokumentasi dengan implementasi, hasil pengujian, pembagian pekerjaan, dan kondisi repository yang sebenarnya.
- **Verifikasi:** Membandingkan dokumentasi dengan kode, hasil pengujian, riwayat GitHub, dan persyaratan tugas.

## 3. Batasan Penggunaan AI

- ChatGPT digunakan sebagai alat bantu pembelajaran dan pengembangan, bukan pengganti pemahaman serta tanggung jawab anggota kelompok.
- Saran kode dari AI tidak langsung dianggap benar dan harus diperiksa sebelum digunakan.
- Struktur data dan algoritma harus dipahami oleh anggota kelompok agar dapat dijelaskan saat demonstrasi maupun evaluasi.
- Data putusan harus mengacu pada dokumen sumber yang dapat diverifikasi.
- AI tidak digunakan untuk mengarang isi putusan, hasil pengujian, hasil eksperimen, atau riwayat kontribusi anggota.
- Hasil pengujian dan pengukuran kinerja harus berasal dari eksekusi program yang sebenarnya.
- Riwayat commit, Pull Request, dan review harus mencerminkan aktivitas yang benar-benar dilakukan.
- Keputusan akhir terkait implementasi dan dokumentasi tetap menjadi tanggung jawab anggota kelompok.

## 4. Tanggung Jawab Anggota

Kedua anggota bertanggung jawab memahami, memeriksa, dan memastikan kebenaran hasil pekerjaan yang dikumpulkan.

Penggunaan satu percakapan ChatGPT dilakukan untuk menjaga kesinambungan konteks pengerjaan dan mempermudah kolaborasi. Setiap hasil yang digunakan tetap ditinjau, diuji, dan disesuaikan dengan kebutuhan proyek oleh anggota kelompok.

Dokumen ini merupakan pengungkapan penggunaan AI selama pengembangan proyek. Seluruh implementasi, pengujian, hasil eksperimen, dan kontribusi yang dilaporkan harus dapat diperiksa melalui kode sumber, hasil eksekusi, dokumentasi, serta riwayat repository.
