import tkinter as tk
from tkinter import messagebox
import pyttsx3


class QueueArray:
    def __init__(self, max_size=100):
        self.max_size = max_size
        self.nama = [None] * max_size
        self.nomor = [None] * max_size
        self.front = -1
        self.rear = -1
        self.counter = 1

    def is_empty(self):
        return self.front == -1

    def is_full(self):
        return self.rear == self.max_size - 1

    def enqueue(self, nama_input):
        if self.is_full():
            return None

        if self.is_empty():
            self.front = 0

        self.rear += 1
        self.nama[self.rear] = nama_input
        self.nomor[self.rear] = self.counter
        self.counter += 1

        return self.nomor[self.rear]

    def dequeue(self):
        if self.is_empty():
            return None, None

        nomor = self.nomor[self.front]
        nama = self.nama[self.front]

        if self.front == self.rear:
            self.front = self.rear = -1
        else:
            self.front += 1

        return nomor, nama

    def display(self):
        if self.is_empty():
            return []

        return [
            f"{self.nomor[i]} - {self.nama[i]}"
            for i in range(self.front, self.rear + 1)
        ]



queue = QueueArray()

def speak(teks):
    try:
        engine = pyttsx3.init()
        engine.say(teks)
        engine.runAndWait()
    except:
        print("Suara gagal, fallback ke text saja")


def ambil_antrian():
    nama = entry_nama.get().strip()

    if nama == "":
        messagebox.showwarning("Error", "Nama tidak boleh kosong!")
        return

    nomor = queue.enqueue(nama)

    if nomor is None:
        messagebox.showerror("Error", "Antrian penuh!")
    else:
        messagebox.showinfo("Sukses", f"Nomor antrian kamu: {nomor}")

    entry_nama.delete(0, tk.END)
    tampilkan_antrian()


def panggil_antrian():
    nomor, nama = queue.dequeue()

    if nomor is None:
        messagebox.showwarning("Info", "Antrian kosong!")
        return

    teks = f"for the number {nomor}, the name {nama}, please go to locket"

    label_panggil.config(text=teks)

    speak(teks)  

    tampilkan_antrian()


def tampilkan_antrian():
    listbox.delete(0, tk.END)
    for item in queue.display():
        listbox.insert(tk.END, item)



root = tk.Tk()
root.title("Simulasi Antrian Bank")

tk.Label(root, text="Masukkan Nama:").pack()

entry_nama = tk.Entry(root)
entry_nama.pack()

tk.Button(root, text="Ambil Antrian", command=ambil_antrian).pack(pady=5)
tk.Button(root, text="Panggil Antrian", command=panggil_antrian).pack(pady=5)

listbox = tk.Listbox(root, width=40)
listbox.pack(pady=10)

label_panggil = tk.Label(root, text="", fg="blue")
label_panggil.pack()

root.mainloop()