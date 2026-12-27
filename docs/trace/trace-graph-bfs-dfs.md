# Trace Graph BFS dan DFS

## 1. Tujuan Pengujian

Pengujian dilakukan untuk membuktikan implementasi Graph, Breadth First Search (BFS), dan Depth First Search (DFS) pada data putusan narkotika.

Struktur graph menggunakan adjacency list dengan `DynamicArray`. BFS menggunakan `Queue`, sedangkan DFS menggunakan `AuditStack`.

## 2. Skenario Graph

Contoh menggunakan tujuh vertex:

| Vertex | Keterangan |
|---|---|
| A | Putusan A |
| B | Putusan B |
| C | Putusan C |
| D | Putusan D |
| E | Putusan E |
| F | Putusan F |
| G | Putusan G (terisolasi) |

Edge ditambahkan dengan urutan berikut:

1. A-B
2. A-C
3. B-D
4. C-D
5. C-E
6. E-F

Graph memiliki siklus A-B-D-C-A dan satu vertex terisolasi, yaitu G.

## 3. Penelusuran BFS dari A

BFS mengunjungi vertex berdasarkan tingkat kedekatan. Vertex yang ditemukan dimasukkan ke queue dan ditandai sebagai visited agar tidak dimasukkan kembali.

| Langkah | Vertex diproses | Queue setelah proses | Visited |
|---|---|---|---|
| 1 | A | B, C | A, B, C |
| 2 | B | C, D | A, B, C, D |
| 3 | C | D, E | A, B, C, D, E |
| 4 | D | E | A, B, C, D, E |
| 5 | E | F | A, B, C, D, E, F |
| 6 | F | Kosong | A, B, C, D, E, F |

Hasil BFS dari A:

`A → B → C → D → E → F`

Vertex G tidak dikunjungi karena tidak terhubung dengan komponen A.

## 4. Penelusuran DFS dari A

DFS menggunakan stack untuk menelusuri vertex sedalam mungkin sebelum kembali ke vertex sebelumnya.

Urutan tetangga dibalik ketika dimasukkan ke stack agar urutan kunjungan mengikuti urutan adjacency list.

| Langkah | Vertex diproses | Stack setelah proses (bawah → atas) | Visited |
|---|---|---|---|
| 1 | A | C, B | A |
| 2 | B | C, D | A, B |
| 3 | D | C, C | A, B, D |
| 4 | C | C, E | A, B, D, C |
| 5 | E | C, F | A, B, D, C, E |
| 6 | F | C | A, B, D, C, E, F |
| 7 | C (dilewati) | Kosong | A, B, D, C, E, F |

Vertex C yang muncul kembali di stack dilewati karena sudah masuk ke visited.

Hasil DFS dari A:

`A → B → D → C → E → F`

## 5. Pengujian Vertex Terisolasi

Penelusuran dimulai dari vertex G yang tidak memiliki edge.

| Algoritma | Vertex awal | Hasil |
|---|---|---|
| BFS | G | G |
| DFS | G | G |

Hasil tersebut menunjukkan bahwa BFS dan DFS tetap dapat menangani vertex terisolasi.

## 6. Kesimpulan

Berdasarkan skenario pengujian:

1. Graph dapat menyimpan vertex dan edge dua arah menggunakan adjacency list.
2. Siklus tidak menyebabkan kunjungan vertex berulang dalam hasil BFS maupun DFS.
3. BFS menggunakan queue untuk mengunjungi vertex berdasarkan tingkat kedekatan.
4. DFS menggunakan stack untuk melakukan penelusuran mendalam.
5. Vertex terisolasi dapat ditelusuri secara mandiri.
6. Urutan traversal konsisten dengan urutan penambahan tetangga pada graph.

## 7. Implementasi dan Pengujian

File implementasi:
- `src/main/java/graph/Graph.java`
- `src/main/java/graph/GraphTraversal.java`

File pengujian:
- `src/test/java/graph/GraphTest.java`
- `src/test/java/graph/GraphTraversalTest.java`

Perintah pengujian:

```bash
mvn -Dtest=GraphTest,GraphTraversalTest test
```

Pengujian keseluruhan:

```bash
mvn clean test
```

Catatan: tabel di atas merupakan trace skenario contoh berdasarkan urutan penambahan edge yang dicantumkan, bukan salinan output aktual dari program.