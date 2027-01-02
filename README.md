# Sistem Pengelolaan Data Putusan Narkotika

Aplikasi berbasis Java untuk mengelola, mencari, memfilter, dan menganalisis data putusan pengadilan terkait perkara narkotika menggunakan implementasi struktur data dan algoritma.

Proyek ini dikembangkan untuk memenuhi tugas Ujian Akhir Semester (UAS) mata kuliah Struktur Data, Program Studi Informatika, Universitas Muhammadiyah Malang, Semester Ganjil 2026/2027.

## Identitas Kelompok

**Anggota Kelompok:**

1. Farhan Nugi Dwirafif — 202510370110092
2. Muhammad Nurul Iman — 202510370110097

## Deskripsi Proyek

Aplikasi mengelola 50 data putusan perkara narkotika dari Pengadilan Negeri Garut. Dataset disimpan dalam format CSV dan diproses menggunakan struktur data yang diimplementasikan sendiri.

Pengembangan UAS berfokus pada penerapan struktur data pohon, graph, algoritma traversal, dan Minimum Spanning Tree (MST).

**Tujuan proyek:**

- Menerapkan struktur data linier dan nonlinier.
- Mengimplementasikan Binary Tree, Binary Search Tree, dan AVL Tree.
- Mengimplementasikan Graph menggunakan representasi adjacency list.
- Menerapkan Breadth-First Search (BFS) dan Depth-First Search (DFS).
- Menerapkan algoritma Kruskal untuk membentuk Minimum Spanning Tree atau Minimum Spanning Forest.
- Menguji kebenaran, integrasi, dan performa struktur data serta algoritma.

## Struktur Data dan Algoritma

### 1. Dynamic Array

Dynamic Array digunakan untuk menyimpan kumpulan data putusan dengan kapasitas yang dapat bertambah secara dinamis.

Operasi meliputi penambahan, pengambilan, penghapusan, dan pencarian elemen.

### 2. Stack

Stack menggunakan prinsip LIFO (*Last In, First Out*) dan digunakan untuk menyimpan riwayat aktivitas serta mendukung proses DFS.

### 3. Queue

Queue menggunakan prinsip FIFO (*First In, First Out*) dan digunakan untuk mendukung proses traversal BFS.

### 4. Binary Tree

Binary Tree digunakan untuk merepresentasikan struktur pohon biner dengan maksimal dua anak pada setiap node.

### 5. Binary Search Tree (BST)

BST mengatur data berdasarkan aturan nilai lebih kecil pada subtree kiri dan nilai lebih besar pada subtree kanan. Struktur ini mendukung operasi pencarian, penambahan, dan penghapusan data.

### 6. AVL Tree

AVL Tree merupakan Binary Search Tree yang menjaga keseimbangan tinggi subtree melalui rotasi. Implementasi mencakup rotasi LL, RR, LR, dan RL serta penyeimbangan setelah penghapusan.

### 7. Graph

Graph merepresentasikan hubungan antarputusan menggunakan adjacency list.

Setiap putusan menjadi vertex. Dua putusan dihubungkan apabila memiliki jenis narkotika yang sama atau pasal terbukti yang sama.

### 8. Breadth-First Search (BFS)

BFS melakukan traversal graph secara melebar menggunakan Queue. Algoritma mengunjungi vertex berdasarkan tingkat kedekatannya dari vertex awal.

### 9. Depth-First Search (DFS)

DFS melakukan traversal graph secara mendalam menggunakan Stack. Algoritma menelusuri jalur sedalam mungkin sebelum kembali ke vertex sebelumnya.

### 10. Kruskal Minimum Spanning Tree

Algoritma Kruskal digunakan untuk memilih edge dengan bobot terkecil tanpa membentuk siklus.

Bobot edge dihitung menggunakan selisih absolut vonis kedua putusan dalam satuan bulan:

```text
bobot = |vonisA - vonisB|
```

Implementasi menggunakan Disjoint Set untuk mendeteksi siklus dan menggabungkan komponen.

Jika graph terhubung, hasilnya berupa Minimum Spanning Tree. Jika graph tidak terhubung, hasilnya berupa Minimum Spanning Forest.

Untuk graph terhubung dengan `n` vertex, MST memiliki `n-1` edge. Untuk graph tidak terhubung dengan `k` komponen, Minimum Spanning Forest memiliki `n-k` edge.

## Analisis Kinerja

Pengujian performa dilakukan menggunakan dataset dengan ukuran 10, 25, dan 50 data putusan.

Metrik pengujian meliputi:

| Struktur/Algoritma | Metrik |
|---|---|
| BST | Tinggi tree dan jumlah perbandingan pencarian |
| AVL Tree | Tinggi tree, jumlah perbandingan, dan jumlah rotasi |
| Graph BFS | Jumlah vertex dikunjungi dan edge diperiksa |
| Graph DFS | Jumlah vertex dikunjungi dan edge diperiksa |
| Kruskal MST | Edge terpilih, edge ditolak, jumlah komponen, total bobot, dan waktu eksekusi |

Hasil eksperimen dan analisis lebih lanjut dapat dilihat pada direktori `docs/trace/`.

## Fitur Aplikasi

| Fitur | Keterangan |
|---|---|
| Impor data | Membaca dataset putusan dari CSV |
| Pengelolaan data | Menambah, mengubah, dan menghapus putusan |
| Pencarian | Mencari berdasarkan Case ID atau nomor perkara |
| Filter | Memfilter berdasarkan jenis narkotika, berat, pasal, dan vonis |
| Statistik | Menghitung statistik data putusan |
| Pengurutan | Mengurutkan data berdasarkan vonis |
| Audit | Menampilkan riwayat aktivitas |
| Binary Tree | Mengelola representasi pohon biner |
| BST | Pencarian dan pengelolaan data terurut |
| AVL Tree | Pencarian dan pengelolaan pohon seimbang |
| Graph | Merepresentasikan hubungan antarputusan |
| BFS dan DFS | Melakukan traversal graph |
| Kruskal MST | Menentukan Minimum Spanning Tree atau Forest |

## Teknologi

- Java 25
- Apache Maven
- JUnit 5
- Apache PDFBox
- IntelliJ IDEA
- Git dan GitHub

## Struktur Direktori

```text
uts-struktur-data-narkotika-kelompok-17/
├── data/
│   └── putusan-50.csv
├── docs/
│   ├── adr/
│   ├── demo/
│   ├── trace/
│   └── data-provenance.csv
├── src/
│   ├── main/
│   │   └── java/
│   │       ├── datastructure/
│   │       ├── graph/
│   │       ├── model/
│   │       ├── mst/
│   │       ├── repository/
│   │       ├── service/
│   │       ├── tree/
│   │       └── Main.java
│   └── test/
│       └── java/
│           ├── datastructure/
│           ├── graph/
│           ├── model/
│           ├── mst/
│           ├── repository/
│           ├── service/
│           └── tree/
├── pom.xml
├── README.md
├── CONTRIBUTIONS.md
└── AI_USAGE.md
```

## Persyaratan Sistem

Sebelum menjalankan aplikasi, pastikan perangkat memiliki:

- JDK 25.
- Apache Maven.
- Git jika ingin mengambil repository.

## Cara Build

Jalankan perintah berikut dari direktori utama proyek:

```bash
mvn clean compile
```

## Cara Menjalankan Pengujian

Untuk menjalankan seluruh pengujian:

```bash
mvn clean test
```

Untuk menjalankan pengujian Graph:

```bash
mvn "-Dtest=GraphTest,GraphTraversalTest" test
```

Untuk menjalankan pengujian AVL Tree:

```bash
mvn "-Dtest=AVLTreeTest" test
```

Untuk menjalankan pengujian Kruskal:

```bash
mvn "-Dtest=KruskalMSTTest" test
```

Untuk menjalankan pengujian performa:

```bash
mvn "-Dtest=TreePerformanceTest,GraphPerformanceTest,KruskalPerformanceTest" test
```

Pengujian mencakup operasi struktur data, integrasi, traversal, rotasi AVL, pengelolaan graph, serta algoritma Kruskal.

## Cara Menjalankan Aplikasi

Jalankan perintah berikut dari direktori utama proyek:

```bash
mvn org.codehaus.mojo:exec-maven-plugin:3.5.0:java -Dexec.mainClass=Main
```

Alternatifnya, buka proyek melalui IntelliJ IDEA dan jalankan file:

```text
src/main/java/Main.java
```

Pastikan dataset tersedia pada lokasi:

```text
data/putusan-50.csv
```

## Dataset dan Sumber Data

Dataset utama tersimpan pada:

```text
data/putusan-50.csv
```

Data bersumber dari Direktori Putusan Mahkamah Agung Republik Indonesia.

Nama terdakwa disamarkan menggunakan kode anonim. Informasi yang tidak ditemukan pada dokumen sumber tidak diperkirakan atau dibuat-buat.

Informasi sumber dan halaman untuk setiap atribut penting dicatat dalam:

```text
docs/data-provenance.csv
```

## Dokumentasi Tambahan

- `docs/adr/` — Catatan keputusan desain dan implementasi.
- `docs/trace/` — Dokumentasi trace, eksperimen, dan analisis performa.
- `docs/demo/` — Bukti demonstrasi aplikasi.
- `CONTRIBUTIONS.md` — Catatan kontribusi anggota kelompok.
- `AI_USAGE.md` — Dokumentasi penggunaan dan verifikasi AI.

## Repository dan Rilis

**Repository:**

https://github.com/heinsenhan-lab/uts-struktur-data-narkotika-kelompok-17

**Tag rilis UAS:** `uas-v1.0`
