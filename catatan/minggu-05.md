# Catatan Minggu 05: Abstraction
## Yang saya kerjakan
pada minggu kelima, saya mempelajari konsep abstractiondalam java.Saya mengubah class Aset menjadi abstract class dan mengimplementasikan method bisaDipinjam(). Saya juga mengimplementasikan interface AturanDenda pada class DendaFlat dan DendaProgresif. Setelah selesai melakukan perubahan kode, saya menjalankan pengujian menggunakan script yang tersedia dan mendapatkan hasil BUILD SUCCESS.
## Keputusan desain
Saya memilih menggunakan abstract class pada Aset karena class tersebut menjadi dasar bagi beberapa jenis aset, seperti Ruang, Laptop, dan AlatLab. Method hitungDenda() dibuat abstract agar setiap subclass memiliki perhitungan denda masing-masing.

Untuk denda progresif, saya menggunakan rumus:

Denda Progresif = Denda Flat + (Denda Harian × Hari Keterlambatan² / 30).

Rumus ini dipilih agar denda semakin besar seiring bertambahnya hari keterlambatan.
## Kendala
Kendala yang saya alami adalah saat mengubah class Aset menjadi abstract dan memperbaiki method yang masih memiliki kode TODO. Saya juga sempat mengalami kesalahan penulisan kurung kurawal dan method yang tertulis dua kali. Saya mengatasinya dengan memeriksa kembali kode dan memperbaiki bagian yang salah. Setelah itu, pengujian berhasil dijalankan dengan hasil BUILD SUCCESS.
## Penggunaan AI
-Alat yang dipakai: ChatGPT.
-Bagian yang dibantu AI: Class Aset, DendaFlat, dan DendaProgresif.
-Prompt utama:
"Apa yang perlu saya kerjakan untuk Minggu 5 Abstraction?"
"Tolong periksa kode Aset.java saya."
"Tunjukkan bagian kode yang perlu diganti agar implementasi DendaProgresif benar."
-Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya mengikuti saran perbaikan kode, tetapi meminta penjelasan dan petunjuk lokasi perubahan agar lebih mudah memahami dan menerapkannya sendiri.
-Satu hal yang saya pahami lebih baik sekarang: Saya memahami bahwa abstract class dapat digunakan sebagai dasar bagi subclass dan interface digunakan untuk menetapkan aturan yang harus diimplementasikan oleh class. Saya juga memahami bahwa method abstract harus diimplementasikan oleh subclass konkret.