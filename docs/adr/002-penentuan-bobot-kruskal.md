
# ADR 002: Penentuan Bobot Edge pada Algoritma Kruskal

## Status
Diterima

## Konteks
Algoritma Kruskal membutuhkan bobot pada setiap edge untuk menentukan urutan pemilihan edge dengan bobot terkecil.

Graph proyek menghubungkan dua putusan apabila memiliki kesamaan jenis narkotika atau pasal terbukti.

## Keputusan
Bobot setiap edge ditentukan berdasarkan selisih absolut jumlah vonis penjara antara dua putusan.

Rumus:

`bobot = |vonisA - vonisB|`

Satuan bobot menggunakan bulan.

Edge dengan bobot lebih kecil akan diprioritaskan oleh algoritma Kruskal.

## Alasan
1. Nilai vonis tersedia dalam data putusan.
2. Selisih absolut menghasilkan bobot yang tidak negatif.
3. Perhitungan sederhana dan dapat diterapkan pada seluruh pasangan putusan yang terhubung.
4. Bobot memungkinkan algoritma Kruskal menentukan minimum spanning forest.

## Konsekuensi
1. Edge dengan selisih vonis lebih kecil memiliki prioritas lebih tinggi.
2. Jika graph tidak terhubung, hasilnya berupa minimum spanning forest.
3. Total bobot menunjukkan akumulasi selisih vonis dari seluruh edge yang dipilih.
4. Bobot ini merupakan ukuran pembanding berdasarkan selisih vonis, bukan ukuran tingkat kesamaan atau hubungan hukum secara langsung.
