Bank Queue Simulation System (Java & Python)
Sistem simulasi antrian pelayanan publik (seperti Bank) yang mengimplementasikan struktur data Queue menggunakan Fixed-Sized Array. Proyek ini menyediakan dua versi bahasa pemrograman, yaitu Java (Swing) dan Python (Tkinter).

🎥 Demo Video
Lihat simulasi lengkap dan fitur panggilan suara melalui tautan berikut:https://youtu.be/3upA2hRiTzk?si=kTSrQCTazlk4Ck54
Tonton Demo di YouTube

🚀 Fitur Utama
Ambil Antrian: Input nama pelanggan, sistem akan meng-generate nomor antrian secara otomatis.

Daftar Real-time: Menampilkan seluruh daftar antrian yang sedang menunggu (Nomor & Nama).

Panggil Antrian: Memproses antrian terdepan (FIFO) dan mengeluarkan suara panggilan otomatis.

GUI Interface: Tampilan user-friendly berbasis desktop.

Voice Announcement: Integrasi suara untuk memanggil nomor dan nama pelanggan.

🛠️ Struktur Data: Queue (Fixed-Sized Array)
Program ini menggunakan prinsip FIFO (First-In, First-Out). Data yang pertama kali masuk akan menjadi yang pertama kali dipanggil.

Catatan Teknis: Implementasi ini menggunakan Linear Queue. Kapasitas maksimal ditetapkan sebesar 100 antrian.

🖥️ Panduan Menjalankan Program
1. Versi Python
Prasyarat: Python 3.x & Library pyttsx3.

Bash
pip install pyttsx3
python antrian_bank.py
2. Versi Java
Prasyarat: JDK 8+ (Fitur suara membutuhkan OS Windows/PowerShell).

Bash
javac AntrianApp.java
java AntrianApp
📂 Struktur Kode
QueueArray: Kelas inti yang menangani logika antrian (Enqueue, Dequeue, Display).

AntrianApp / Main: Menangani antarmuka grafis (GUI) dan integrasi suara.