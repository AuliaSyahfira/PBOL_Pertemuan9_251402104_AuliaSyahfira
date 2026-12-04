// Mengimpor library yang diperlukan untuk membuat GUI dengan Swing dan menangani event
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;

// Mendefinisikan class utama GaleriHewan yang mewarisi JFrame
public class GaleriHewan extends JFrame {

    // Method utama untuk menjalankan aplikasi
    public static void main(String[] args) {
        // Menggunakan SwingUtilities untuk memastikan pembuatan GUI berjalan di Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            // Mencoba mengatur Look and Feel sesuai dengan sistem operasi yang digunakan
            try {
                // Mengambil Look and Feel bawaan dari sistem operasi
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Menangkap exception jika Look and Feel gagal dimuat
                e.printStackTrace();
            }
            // Membuat instance dari class GaleriHewan dan menampilkannya
            new GaleriHewan().setVisible(true);
        });
    }

    // Konstruktor untuk menginisialisasi komponen dan properti frame
    public GaleriHewan() {
        // Mengatur judul jendela aplikasi menjadi "Galeri Hewan"
        setTitle("Galeri Hewan");
        // Mengatur ukuran lebar 750 piksel dan tinggi 480 piksel
        setSize(750, 480);
        // Mengatur agar jendela muncul tepat di tengah layar monitor
        setLocationRelativeTo(null);
        // Mengatur operasi default saat tombol X diklik agar tidak langsung keluar (ditangani oleh WindowListener)
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        // Mengatur layout utama frame menggunakan BorderLayout dengan jarak antar komponen
        setLayout(new BorderLayout(10, 10));

        // Memanggil method untuk membuat dan memasang menu bar
        buatMenuBar();

        // Membuat panel utama di bagian tengah dengan latar belakang putih dan padding
        JPanel panelTengah = new JPanel(new GridLayout(1, 3, 15, 15));
        // Mengatur warna latar belakang panel tengah menjadi putih
        panelTengah.setBackground(Color.WHITE);
        // Mengatur margin/padding di sekeliling panel tengah
        panelTengah.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Menambahkan kartu hewan Anjing ke dalam panel tengah menggunakan method reusable
        panelTengah.add(buatKartuHewan("Anjing", "dog.jpg", "Guk Guk", "Guk Guk!"));
        // Menambahkan kartu hewan Kucing ke dalam panel tengah menggunakan method reusable
        panelTengah.add(buatKartuHewan("Kucing", "cat.jpg", "Meow Meow", "Meow Meow!"));
        // Menambahkan kartu hewan Hamster ke dalam panel tengah menggunakan method reusable
        panelTengah.add(buatKartuHewan("Hamster", "hamster.jpg", "Ciittt Cittt", "Ciittt Cittt!"));

        // Menambahkan panel tengah ke bagian CENTER dari BorderLayout frame
        add(panelTengah, BorderLayout.CENTER);

        // Membuat tombol "Sapa Mereka!" yang membentang di bagian bawah
        JButton tombolSapa = new JButton("Sapa Mereka!");
        // Mengatur font pada tombol menjadi tebal (bold)
        tombolSapa.setFont(new Font(tombolSapa.getFont().getName(), Font.BOLD, tombolSapa.getFont().getSize()));
        // Mengubah kursor menjadi bentuk tangan saat berada di atas tombol
        tombolSapa.setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Menambahkan ActionListener untuk menangani aksi ketika tombol diklik
        tombolSapa.addActionListener(e -> {
            // Menampilkan dialog pesan berisi empat baris sapaan saat tombol ditekan
            JOptionPane.showMessageDialog(this,
                    "Halo teman-teman kecil!\nAnjing: Guk Guk!\nKucing: Meow Meow!\nHamster: Ciittt Cittt!",
                    "Sapaan Terkirim",
                    JOptionPane.INFORMATION_MESSAGE);
        });
        // Menambahkan tombol ke bagian SOUTH dari BorderLayout frame
        add(tombolSapa, BorderLayout.SOUTH);

        // Menambahkan WindowListener untuk menangani konfirmasi saat tombol X jendela diklik
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                // Memanggil method konfirmasi keluar yang sama dengan menu item Keluar
                prosesKeluar();
            }
        });
    }

    // Method untuk membuat dan menyusun komponen Menu Bar
    private void buatMenuBar() {
        // Membuat objek JMenuBar baru
        JMenuBar menuBar = new JMenuBar();

        // Membuat menu "File"
        JMenu menuFile = new JMenu("File");
        // Membuat menu item "Sapa Semua Hewan"
        JMenuItem itemSapaSemua = new JMenuItem("Sapa Semua Hewan");
        // Menambahkan ActionListener untuk menampilkan dialog sapaan semua hewan
        itemSapaSemua.addActionListener(e -> {
            // Menampilkan dialog informasi bahwa semua hewan senang disapa
            JOptionPane.showMessageDialog(this,
                    "Semua hewan senang disapa olehmu!",
                    "Message",
                    JOptionPane.INFORMATION_MESSAGE);
        });

        // Membuat menu item "Keluar"
        JMenuItem itemKeluar = new JMenuItem("Keluar");
        // Menambahkan ActionListener untuk memanggil method konfirmasi keluar
        itemKeluar.addActionListener(e -> prosesKeluar());

        // Menambahkan menu item "Sapa Semua Hewan" ke dalam menu File
        menuFile.add(itemSapaSemua);
        // Menambahkan garis pemisah (separator) di dalam menu File
        menuFile.addSeparator();
        // Menambahkan menu item "Keluar" ke dalam menu File
        menuFile.add(itemKeluar);

        // Membuat menu "Bantuan"
        JMenu menuBantuan = new JMenu("Bantuan");
        // Membuat menu item "Cara Interaksi"
        JMenuItem itemCaraInteraksi = new JMenuItem("Cara Interaksi");
        // Menambahkan ActionListener untuk menampilkan petunjuk penggunaan aplikasi
        itemCaraInteraksi.addActionListener(e -> {
            // Menampilkan dialog berisi tiga poin cara menggunakan aplikasi
            JOptionPane.showMessageDialog(this,
                    "• Arahkan kursor (hover) ke gambar hewan untuk efek sorotan.\n" +
                            "• Klik gambar hewan untuk menyapa masing-masing hewan.\n" +
                            "• Klik tombol 'Sapa Mereka!' di bagian bawah untuk menyapa semuanya.",
                    "Petunjuk",
                    JOptionPane.INFORMATION_MESSAGE);
        });
        // Menambahkan menu item "Cara Interaksi" ke dalam menu Bantuan
        menuBantuan.add(itemCaraInteraksi);

        // Menambahkan menu File ke dalam JMenuBar
        menuBar.add(menuFile);
        // Menambahkan menu Bantuan ke dalam JMenuBar
        menuBar.add(menuBantuan);

        // Memasang JMenuBar ke frame utama
        setJMenuBar(menuBar);
    }

    // Method reusable untuk membuat kartu hewan (gambar dan label suara)
    private JPanel buatKartuHewan(String namaHewan, String namaFileGambar, String teksSuaraNormal, String teksSuaraHover) {
        // Membuat panel untuk menampung satu kartu hewan dengan layout vertikal (BoxLayout)
        JPanel panelKartu = new JPanel();
        // Mengatur layout panel kartu menjadi BoxLayout secara vertikal (Y_AXIS)
        panelKartu.setLayout(new BoxLayout(panelKartu, BoxLayout.Y_AXIS));
        // Mengatur warna latar belakang kartu menjadi putih
        panelKartu.setBackground(Color.WHITE);

        // Membuat JLabel untuk menampung gambar hewan
        JLabel labelGambar = new JLabel();
        // Mengatur perataan horizontal gambar agar berada di tengah
        labelGambar.setAlignmentX(Component.CENTER_ALIGNMENT);
        // Mengubah kursor menjadi bentuk tangan saat berada di atas gambar hewan
        labelGambar.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Memeriksa apakah file gambar tersedia di dalam folder project
        File fileGambar = new File(namaFileGambar);
        if (fileGambar.exists()) {
            // Memuat gambar dari file jika file tersebut ditemukan
            ImageIcon iconAsli = new ImageIcon(namaFileGambar);
            // Mengubah ukuran gambar menjadi tepat 190 x 190 piksel menggunakan SCALE_SMOOTH agar kualitas terjaga
            Image gambarSkala = iconAsli.getImage().getScaledInstance(190, 190, Image.SCALE_SMOOTH);
            // Memasang ImageIcon yang sudah diubah ukurannya ke JLabel
            labelGambar.setIcon(new ImageIcon(gambarSkala));
        } else {
            // Menampilkan teks pengganti dengan latar belakang abu-abu jika file gambar tidak ditemukan
            labelGambar.setText("[nama file tidak ditemukan]");
            // Mengatur ukuran JLabel teks pengganti agar konsisten 190 x 190 piksel
            labelGambar.setPreferredSize(new Dimension(190, 190));
            // Mengatur batasan ukuran maksimum agar layout tetap rapi
            labelGambar.setMaximumSize(new Dimension(190, 190));
            // Mengatur agar teks pengganti berada di tengah label
            labelGambar.setHorizontalAlignment(SwingConstants.CENTER);
            // Mengaktifkan properti opaque agar warna latar belakang abu-abu dapat terlihat
            labelGambar.setOpaque(true);
            // Mengatur warna latar belakang label menjadi abu-abu
            labelGambar.setBackground(Color.LIGHT_GRAY);
        }

        // Membuat JLabel untuk menampilkan teks suara hewan di bawah gambar
        JLabel labelTeksSuara = new JLabel(teksSuaraNormal);
        // Mengatur font label suara menjadi tebal (BOLD) dengan ukuran 12
        labelTeksSuara.setFont(new Font(labelTeksSuara.getFont().getName(), Font.BOLD, 12));
        // Mengatur perataan horizontal teks suara agar berada di tengah
        labelTeksSuara.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Menambahkan MouseListener menggunakan MouseAdapter untuk menangani interaksi mouse pada gambar
        labelGambar.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                // Memberikan border biru pada gambar saat kursor masuk ke area gambar
                labelGambar.setBorder(BorderFactory.createLineBorder(Color.BLUE, 3));
                // Mengubah warna teks suara menjadi biru saat kursor berada di atas gambar
                labelTeksSuara.setForeground(Color.BLUE);
                // Mengubah isi teks suara dengan menambahkan tanda seru
                labelTeksSuara.setText(teksSuaraHover);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                // Menghapus border pada gambar saat kursor keluar dari area gambar
                labelGambar.setBorder(null);
                // Mengembalikan warna teks suara ke warna semula (hitam/default)
                labelTeksSuara.setForeground(null);
                // Mengembalikan isi teks suara ke bentuk normal tanpa tanda seru
                labelTeksSuara.setText(teksSuaraNormal);
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                // Menampilkan dialog sapaan spesifik untuk hewan yang diklik
                JOptionPane.showMessageDialog(GaleriHewan.this,
                        namaHewan + " berkata: \"" + teksSuaraNormal + "\"",
                        "Sapa " + namaHewan,
                        JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // Menambahkan jarak vertikal di atas gambar agar ada ruang kosong
        panelKartu.add(Box.createVerticalGlue());
        // Menambahkan label gambar ke dalam panel kartu
        panelKartu.add(labelGambar);
        // Menambahkan jarak vertikal antara gambar dan label teks suara
        panelKartu.add(Box.createRigidArea(new Dimension(0, 15)));
        // Menambahkan label teks suara ke dalam panel kartu
        panelKartu.add(labelTeksSuara);
        // Menambahkan jarak vertikal di bawah label teks suara
        panelKartu.add(Box.createVerticalGlue());

        // Mengembalikan panel kartu yang sudah lengkap disusun
        return panelKartu;
    }

    // Method tunggal untuk menangani logika konfirmasi keluar (digunakan oleh tombol X dan menu Keluar)
    private void prosesKeluar() {
        // Menampilkan dialog konfirmasi dengan pilihan Ya/Tidak
        int pilihan = JOptionPane.showConfirmDialog(
                this,
                "Kamu yakin gamau sapa mereka :(",
                "Konfirmasi Keluar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        // Memeriksa apakah pengguna memilih opsi "Ya" (YES_OPTION)
        if (pilihan == JOptionPane.YES_OPTION) {
            // Menghentikan dan menutup program secara keseluruhan
            System.exit(0);
        }
        // Jika pengguna memilih "Tidak", jendela dibiarkan tetap terbuka tanpa melakukan apa pun
    }
}