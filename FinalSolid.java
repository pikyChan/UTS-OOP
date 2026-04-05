import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// === 1. INTERFACE (SOLID - Dependency Inversion) ===
interface PembuatMateri {
    String getUsername();
}

// === 2. SUPERCLASS ===
class User {
    private String username;
    private String password;

    // Constructor untuk memasukkan data sekaligus
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void login() {
        System.out.println(username + " berhasil login ke sistem.");
    }
}

// === 3. SUBCLASS ADMIN ===
class Admin extends User {
    private String idAdmin;

    public Admin(String username, String password, String idAdmin) {
        super(username, password); 
        this.idAdmin = idAdmin;
    }

    public void validasiMateri(Materi materi) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        materi.setValidasi("Telah divalidasi oleh " + getUsername());
        materi.setWaktuValidasi(LocalDateTime.now().format(dtf));
        System.out.println("Sistem: Materi '" + materi.getJudulMateri() + "' berhasil divalidasi.");
    }

    public void tampilkanProfil() {
        System.out.println("=== Profil Admin ===");
        System.out.println("ID Admin  : " + idAdmin);
        System.out.println("Username  : " + getUsername());
        System.out.println("Status    : Administrator");
        System.out.println("--------------------");
    }
}

// === 4. SUBCLASS INSTRUKTUR ===
class Instruktur extends User implements PembuatMateri {
    private String idInstruktur;

    public Instruktur(String username, String password, String idInstruktur) {
        super(username, password);
        this.idInstruktur = idInstruktur;
    }

    public void tampilkanProfil() {
        System.out.println("=== Profil Instruktur ===");
        System.out.println("ID Instruktur : " + idInstruktur);
        System.out.println("Username      : " + getUsername());
        System.out.println("Status        : Aktif sebagai Instruktur");
        System.out.println("--------------------");
    }
}

// === 5. CLASS MATERI ===
class Materi {
    private int idMateri;
    private String judulMateri;
    private String categoryKls;
    private String isiMateri;
    private String statusValidasi = "Belum divalidasi";
    private String waktuValidasi = "-";
    
    // SOLID: Mengikat ke Interface PembuatMateri
    private PembuatMateri pembuat; 

    public Materi(int idMateri, String judulMateri, String categoryKls, String isiMateri, PembuatMateri pembuat) {
        this.idMateri = idMateri;
        this.judulMateri = judulMateri;
        this.categoryKls = categoryKls;
        this.isiMateri = isiMateri;
        this.pembuat = pembuat;
    }

    public String getJudulMateri() { return judulMateri; }
    public void setValidasi(String validasi) { this.statusValidasi = validasi; }
    public void setWaktuValidasi(String waktu) { this.waktuValidasi = waktu; }

    public void tampilkanInfo() {
        System.out.println("--- Detail Materi ---");
        System.out.println("ID Materi      : " + idMateri);
        System.out.println("Judul          : " + judulMateri);
        System.out.println("Kategori       : " + categoryKls);
        System.out.println("Isi            : " + isiMateri);
        System.out.println("Status Validasi: " + statusValidasi);
        System.out.println("Waktu Validasi : " + waktuValidasi); 
        if (pembuat != null) {
            System.out.println("Dibuat Oleh    : " + pembuat.getUsername());
        }
        System.out.println("---------------------");
    }
}

// === 6. MAIN CLASS (Ganti Nama Jadi FinalSolid) ===
public class FinalSolid {
    public static void main(String[] args) {
        
        Instruktur ins1 = new Instruktur("pak_bayu", "pass123", "INS-001");
        Admin admin1 = new Admin("admin1", "admin123", "ADM-01");

        Materi m1 = new Materi(
            101, 
            "Object-Oriented Analysis", 
            "Software Design", 
            "Mempelajari Transformasi ERD ke Class Diagram", 
            ins1
        );

        System.out.println("\n[ PROSES LOGIN ]");
        admin1.login();

        System.out.println("\n[ STATUS AWAL ]");
        m1.tampilkanInfo();

        System.out.println("\n[ PROSES VALIDASI OLEH ADMIN ]");
        admin1.validasiMateri(m1);

        System.out.println("\n[ STATUS AKHIR ]");
        m1.tampilkanInfo();

        System.out.println("\n[ DATA PROFIL ]");
        ins1.tampilkanProfil();
        admin1.tampilkanProfil();
    }
}