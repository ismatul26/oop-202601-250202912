# Catatan Minggu 04 : Polymorphism
## Yang saya kerjakan
Pada minggu keempat, saya mengerjakan materi polymorphism pada Java. Saya menambahkan method hitungDenda(int hariTerlambat) pada kelas Aset dan melakukan override pada kelas Ruang, Laptop, dan AlatLab. Saya juga membuat dua method cari() dengan parameter berbeda pada kelas KatalogAset untuk menerapkan overloading. Setelah selesai, saya menjalankan pengujian sampai Minggu 4 dan seluruh 27 tes berhasil tanpa error.
## Keputusan desain
Saya menggunakan method overriding pada kelas Ruang, Laptop, dan AlatLab agar setiap jenis aset memiliki perhitungan denda yang berbeda. Ruang menggunakan pengali 1, Laptop 2, dan AlatLab 4. Saya menggunakan method overloading pada KatalogAset agar pencarian dapat dilakukan berdasarkan nama saja atau berdasarkan nama sekaligus jenis aset. Perhitungan denda menggunakan nilai Varian.aktif().dendaPerHari.
## Kendala
Saya sempat mengalami kesulitan dalam penulisan kode Java, terutama pada import, penulisan parameter method, dan kondisi pencarian aset. Saya mengatasinya dengan memeriksa kembali kode, memperbaiki bagian yang salah, dan menjalankan pengujian menggunakan perintah .\scripts\uji.ps1 -Minggu 4.
## Penggunaan AI
- Alat yang dipakai: ChatGPT.
- Bagian yang dibantu AI: Kelas Aset, Ruang, Laptop, AlatLab, dan KatalogAset.
- Prompt utama:

Bantu saya memahami dan mengerjakan polymorphism pada Java.

Periksa kode hitungDenda pada setiap jenis aset.

Bantu memperbaiki method cari() pada KatalogAset.

- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya mengikuti dan menyesuaikan perbaikan kode berdasarkan struktur proyek serta hasil pengujian agar kode sesuai dengan ketentuan tugas.
- Satu hal yang saya pahami lebih baik sekarang: Saya memahami perbedaan overriding dan overloading. Overriding digunakan untuk mengubah perilaku method dari kelas induk pada kelas turunan, sedangkan overloading menggunakan nama method yang sama dengan parameter berbeda.