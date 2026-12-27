# Dokumentasi Eksperimen AVL Tree dan Kruskal MST

## 1. Eksperimen AVL Tree

### Tujuan
Memastikan AVL Tree mempertahankan keseimbangan setelah operasi penyisipan dan penghapusan data.

### Skenario Pengujian
Pengujian menggunakan data:

`50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 45, 55, 65, 75, 90`

Penghapusan dilakukan secara berurutan:

`10, 25, 30, 70, 50, 90`

### Proses Pengujian
1. Memasukkan seluruh data ke AVL Tree.
2. Memeriksa keseimbangan setiap node.
3. Menghapus data satu per satu.
4. Memeriksa kembali keseimbangan setiap node setelah penghapusan.
5. Memastikan jumlah data sesuai dengan jumlah elemen yang tersisa.

### Hasil
- Seluruh operasi penghapusan berhasil.
- Keseimbangan AVL tetap terjaga setelah setiap penghapusan.
- Jumlah akhir data adalah 9 node.
- Pengujian rotasi LL, RR, LR, dan RL juga tersedia pada `AVLTreeTest`.

## 2. Eksperimen Kruskal MST

### Tujuan
Menguji kemampuan algoritma Kruskal dalam memilih edge dengan bobot minimum dan menghasilkan minimum spanning tree maupun minimum spanning forest.

### Definisi Bobot
Bobot edge dihitung menggunakan selisih absolut lama vonis dua putusan:

`w(A,B) = |vonisA - vonisB|`

Satuan bobot adalah bulan.

### Skenario 1: Graph Terhubung

Terdapat 6 vertex dengan nilai vonis:

| Vertex | Vonis |
|---|---:|
| A | 10 |
| B | 20 |
| C | 30 |
| D | 40 |
| E | 50 |
| F | 60 |

Edge yang tersedia:
- A-B
- B-C
- C-D
- D-E
- E-F
- A-C
- B-D
- C-E
- D-F
- A-F

Lima edge pertama memiliki bobot 10. Edge tambahan memiliki bobot lebih besar.

### Hasil yang Diharapkan

| Keterangan | Hasil |
|---|---:|
| Jumlah vertex | 6 |
| Jumlah edge awal | 10 |
| Edge terpilih | 5 |
| Edge ditolak | 5 |
| Total bobot MST | 50 |
| Jumlah komponen | 1 |

Pembuktian manual:

MST untuk graph terhubung dengan 6 vertex membutuhkan 5 edge. Setiap edge memiliki bobot minimal 10. Dengan demikian, batas minimum total bobot adalah:

`5 × 10 = 50`

Hasil algoritma Kruskal menghasilkan total bobot 50 sehingga mencapai nilai minimum.

### Skenario 2: Graph Terputus

Graph memiliki dua komponen:
- Komponen pertama: A-B-C.
- Komponen kedua: D-E-F.

Setiap edge yang tersedia memiliki bobot 10.

### Hasil yang Diharapkan

| Keterangan | Hasil |
|---|---:|
| Jumlah vertex | 6 |
| Jumlah komponen | 2 |
| Edge terpilih | 4 |
| Total bobot forest | 40 |

Pembuktian:

Jumlah edge minimum spanning forest mengikuti rumus:

`Jumlah edge = n - k`

`= 6 - 2 = 4`

Hasil Kruskal sesuai dengan rumus tersebut.

## 3. Lokasi Implementasi dan Pengujian

| Komponen | Lokasi |
|---|---|
| AVL Tree | `src/main/java/tree/AVLTree.java` |
| Pengujian AVL | `src/test/java/tree/AVLTreeTest.java` |
| Kruskal MST | `src/main/java/mst/KruskalMST.java` |
| Disjoint Set | `src/main/java/mst/DisjointSet.java` |
| Weighted Edge | `src/main/java/mst/WeightedEdge.java` |
| Kruskal Result | `src/main/java/mst/KruskalResult.java` |
| Pengujian MST | `src/test/java/mst/KruskalMSTTest.java` |
| Pengujian integrasi | `src/test/java/mst/KruskalMSTIntegrationTest.java` |

## 4. Perintah Pengujian

Pengujian AVL:

`mvn -Dtest=AVLTreeTest test`

Pengujian MST:

`mvn -Dtest=KruskalMSTTest test`

Pengujian seluruh aplikasi:

`mvn clean test`

## 5. Kesimpulan

Berdasarkan pengujian otomatis, AVL Tree mampu mempertahankan keseimbangan setelah operasi penghapusan. Algoritma Kruskal mampu memilih edge dengan bobot minimum pada graph terhubung dan menghasilkan minimum spanning forest pada graph terputus.

## Hasil Eksperimen Performa BST dan AVL

Pengujian performa dilakukan menggunakan dataset sebanyak 10, 25, dan 50 putusan. Data dimasukkan mengikuti urutan yang terdapat pada CSV. Target pencarian adalah data terakhir pada setiap subset.

### Hasil pengukuran struktur pohon

| Jumlah Data | Tinggi BST | Tinggi AVL | Perbandingan BST | Perbandingan AVL | Rotasi AVL |
|---:|---:|---:|---:|---:|---:|
| 10 | 10 | 4 | 10 | 4 | 6 |
| 25 | 25 | 5 | 25 | 5 | 20 |
| 50 | 50 | 6 | 50 | 6 | 44 |

### Hasil pengukuran waktu pencarian

| Jumlah Data | Linear Search (ns/search) | BST (ns/search) | AVL (ns/search) |
|---:|---:|---:|---:|
| 10 | 1952 | 1994 | 635 |
| 25 | 2782 | 433 | 108 |
| 50 | 4473 | 467 | 69 |

### Analisis

Hasil eksperimen menunjukkan bahwa Binary Search Tree (BST) mengalami ketidakseimbangan karena urutan data yang dimasukkan. Tinggi BST meningkat dari 10 menjadi 50 ketika jumlah data bertambah dari 10 menjadi 50.

Sebaliknya, AVL Tree mempertahankan keseimbangan melalui rotasi. Pada 50 data, tinggi AVL hanya 6 dan pencarian membutuhkan 6 perbandingan, sedangkan BST membutuhkan 50 perbandingan.

Jumlah rotasi AVL meningkat seiring bertambahnya data, yaitu 6, 20, dan 44 rotasi. Rotasi tersebut merupakan konsekuensi dari proses menjaga keseimbangan pohon.

Waktu pencarian merupakan hasil pengukuran satu kali dengan 1000 pengulangan sehingga dapat berubah pada pengujian berikutnya. Oleh karena itu, tinggi pohon dan jumlah perbandingan digunakan sebagai indikator utama dalam membandingkan performa struktur data.

### Kesimpulan

Berdasarkan eksperimen, AVL Tree lebih efektif untuk menjaga keseimbangan dan mendukung pencarian dibandingkan BST biasa pada urutan data yang diuji. BST dapat memiliki performa menyerupai pencarian linear apabila pohon terbentuk tidak seimbang, sedangkan AVL mempertahankan tinggi pohon yang lebih rendah.


## 4. Eksperimen Performa Graph dan Kruskal

### A. Hasil Pengujian Graph

Pengujian dilakukan menggunakan 10, 25, dan 50 data putusan.

| Jumlah Data | Vertex | Edge | BFS Dikunjungi | DFS Dikunjungi | Edge Diperiksa |
|---:|---:|---:|---:|---:|---:|
| 10 | 10 | 31 | 9 | 9 | 62 |
| 25 | 25 | 191 | 23 | 23 | 382 |
| 50 | 50 | 860 | 48 | 48 | 1720 |

BFS dan DFS menghasilkan jumlah kunjungan yang sama karena keduanya dimulai dari vertex yang sama dan menjangkau komponen yang sama.

Tidak semua vertex dikunjungi karena graph memiliki beberapa komponen yang tidak saling terhubung. Pada graph tidak berarah, setiap edge dapat diperiksa dari kedua arah sehingga jumlah pemeriksaan edge mencapai dua kali jumlah edge pada komponen yang dijangkau.

### B. Hasil Pengujian Kruskal MST

| Jumlah Data | Vertex | Edge | Terpilih | Ditolak | Komponen | Total Bobot |
|---:|---:|---:|---:|---:|---:|---:|
| 10 | 10 | 31 | 8 | 23 | 2 | 78 |
| 25 | 25 | 191 | 22 | 169 | 3 | 204 |
| 50 | 50 | 860 | 47 | 813 | 3 | 228 |

Waktu eksekusi:

| Jumlah Data | Waktu Eksekusi |
|---:|---:|
| 10 | 977.300 ns |
| 25 | 1.290.900 ns |
| 50 | 5.439.400 ns |

Bobot setiap edge dihitung menggunakan selisih absolut vonis kedua putusan dalam satuan bulan:

`|vonisA - vonisB|`

Hasil menunjukkan bahwa Kruskal membentuk minimum spanning forest karena graph memiliki lebih dari satu komponen.

Jumlah edge yang dipilih sesuai rumus:

`Jumlah edge terpilih = jumlah vertex - jumlah komponen`

Pada pengujian 50 data, Kruskal memilih 47 edge dari 860 edge yang tersedia dan menghasilkan 3 komponen.

### C. Kesimpulan Eksperimen

Pengujian menunjukkan bahwa implementasi BFS dan DFS dapat melakukan traversal secara konsisten pada graph yang memiliki banyak komponen. Sementara itu, algoritma Kruskal mampu memilih edge dengan bobot minimum tanpa membentuk siklus pada setiap komponen.

Bertambahnya jumlah data menyebabkan jumlah vertex dan edge meningkat serta waktu eksekusi cenderung bertambah. Hasil pengujian ini menjadi bukti pengujian performa struktur Graph dan algoritma MST pada dataset putusan narkotika.
