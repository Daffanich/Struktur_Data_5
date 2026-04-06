import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class QueueArray {
    private int maxSize = 100;
    private String[] nama = new String[maxSize];
    private int[] nomor = new int[maxSize];
    private int front = -1;
    private int rear = -1;
    private int counter = 1;

    public boolean isEmpty() {
        return front == -1;
    }

    public boolean isFull() {
        return rear == maxSize - 1;
    }

    public Integer enqueue(String namaInput) {
        if (isFull()) return null;

        if (isEmpty()) front = 0;

        rear++;
        nama[rear] = namaInput;
        nomor[rear] = counter++;

        return nomor[rear];
    }

    public String dequeue() {
        if (isEmpty()) return null;

        String hasil = nomor[front] + " - " + nama[front];

        if (front == rear) {
            front = rear = -1;
        } else {
            front++;
        }

        return hasil;
    }

    public String display() {
        if (isEmpty()) return "Antrian kosong";

        StringBuilder sb = new StringBuilder();
        for (int i = front; i <= rear; i++) {
            sb.append(nomor[i]).append(" - ").append(nama[i]).append("\n");
        }
        return sb.toString();
    }
}

public class AntrianApp {
    private static QueueArray queue = new QueueArray();

    public static void speak(String text) {
    try {
        String cmd = "Add-Type -AssemblyName System.Speech; " +
                "(New-Object System.Speech.Synthesis.SpeechSynthesizer).Speak('" + text + "');";

        ProcessBuilder builder = new ProcessBuilder(
                "powershell", "-Command", cmd
        );

        builder.start();

    } catch (Exception e) {
        System.out.println("Suara gagal: " + e.getMessage());
    }
}

    public static void main(String[] args) {

        JFrame frame = new JFrame("Simulasi Antrian Bank");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        JLabel label = new JLabel("Masukkan Nama:");
        label.setBounds(20, 20, 150, 25);
        frame.add(label);

        JTextField inputNama = new JTextField();
        inputNama.setBounds(20, 50, 200, 25);
        frame.add(inputNama);

        JButton btnAmbil = new JButton("Ambil Antrian");
        btnAmbil.setBounds(20, 90, 150, 25);
        frame.add(btnAmbil);

        JButton btnPanggil = new JButton("Panggil Antrian");
        btnPanggil.setBounds(200, 90, 150, 25);
        frame.add(btnPanggil);

        JTextArea area = new JTextArea();
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBounds(20, 130, 330, 150);
        frame.add(scroll);

        JLabel labelPanggil = new JLabel("");
        labelPanggil.setBounds(20, 300, 350, 25);
        frame.add(labelPanggil);

        // EVENT AMBIL
        btnAmbil.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nama = inputNama.getText();

                if (nama.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Nama tidak boleh kosong!");
                    return;
                }

                Integer nomor = queue.enqueue(nama);

                if (nomor == null) {
                    JOptionPane.showMessageDialog(frame, "Antrian penuh!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Nomor antrian: " + nomor);
                }

                inputNama.setText("");
                area.setText(queue.display());
            }
        });

        btnPanggil.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String hasil = queue.dequeue();

                if (hasil == null) {
                    JOptionPane.showMessageDialog(frame, "Antrian kosong!");
                    return;
                }

                String teks = "for the number  " + hasil + ", please go to locket";

                labelPanggil.setText(teks);
                area.setText(queue.display());

                speak(teks); // 🔥 suara dipanggil
            }
        });

        frame.setVisible(true);
    }
}