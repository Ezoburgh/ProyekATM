package tugas1;
import java.util.Scanner;

/**
 * Merepresentasikan data dan tindakan dari seorang Nasabah
 * Kelas ini mengelola informasi profil nasabah dan interaksi
 * perbankan dasar seperti isi saldo dan tarik saldo
 */
public class Nasabah {
    
    //Deklarasi Atribut dan Tipe Data
    private String noRekening;
    private String namaNasabah;
    private String alamat;
    
    /**
     * Konstruktor untuk kelas Nasabah
     * Menginisialisasi data nasabah dengan nilai default
     */
    public Nasabah(){
        //Inisialisasi nilai awal untuk Data Nasabah
        this.noRekening = "4592216690";
        this.namaNasabah = "Selamet Riyadi";
        this.alamat = "Antapani";
              
    }
    
    // --- Getter dan Setter ---

    /**
     * Mendapatkan nomor rekening nasabah
     * @return String nomor rekening
     */
    public String getNoRekening() {
        return noRekening;
    }

    /**
     * Mengatur nomor rekening nasabah
     * @param noRekening Nomor rekening baru
     */
    public void setNoRekening(String noRekening) {
        this.noRekening = noRekening;
    }

    /**
     * Mendapatkan nama lengkap nasabah
     * @return String nama nasabah
     */
    public String getNamaNasabah() {
        return namaNasabah;
    }

    /**
     * Mengatur nama nasabah
     * @param namaNasabah Nama baru nasabah
     */
    public void setNamaNasabah(String namaNasabah) {
        this.namaNasabah = namaNasabah;
    }

    /**
     * Mendapatkan alamat nasabah
     * @return String alamat nasabah
     */
    public String getAlamat() {
        return alamat;
    }

    /**
     * Mengatur alamat nasabah
     * @param alamat Alamat baru nasabah
     */
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
     
    // --- Method Fungsional ---

    /**
     * Menampilkan data lengkap nasabah beserta saldo tabungan terakhir
     *
     * @param tabungan Objek Tabungan yang berisi data saldo untuk ditampilkan
     */
    public void tampilDataTabungan(Tabungan tabungan){
        System.out.println("DATA TABUNGAN BANK MAJU MUNDUR");
        System.out.println("===============================");
        System.out.println("Nama Nasabah    : " +this.namaNasabah);
        System.out.println("No Rekening     : " +this.noRekening);
        System.out.println("Alamat          : " +this.alamat);
        System.out.println("Saldo Tabungan  : " +tabungan.getSaldo());
        System.out.println("");
    }
    
    /**
     * Memproses pengisian saldo ke objek Tabungan
     * Metode ini akan meminta input nominal dari pengguna
     * dan memperbarui saldo di objek Tabungan
     *
     * @param tabungan Objek Tabungan yang saldonya akan ditambah
     */
    public void pengisianSaldo(Tabungan tabungan){
        Scanner inputNominal = new Scanner(System.in);
        int nominal;
        
        System.out.println("MENU PENGISIAN TABUNGAN");
        System.out.println("==================================================");
        System.out.println("Masukan Jumlah Nominal Uang yang Akan di transfer ");
        System.out.print("Jumlah Nominal  = "); nominal = inputNominal.nextInt();
        tabungan.setSaldo(tabungan.tambahSaldo(nominal)); //Update data saldo dengan hasil penambahan
        System.out.println("");
    }
    
    /**
     * Memproses penarikan saldo dari objek Tabungan
     * Metode ini akan meminta input nominal dari pengguna
     * dan memperbarui saldo di objek Tabungan
     *
     * @param tabungan Objek Tabungan yang saldonya akan ditarik
     */
    public void penarikanSaldo(Tabungan tabungan){
        Scanner inputNominal = new Scanner(System.in);
        int nominal;
        
        System.out.println("MENU PENARIKAN TABUNGAN");
        System.out.println("==================================================");
        System.out.println("Masukan Jumlah Nominal Uang yang Akan di Tarik ");
        System.out.print("Jumlah Nominal  = "); nominal = inputNominal.nextInt();
        tabungan.setSaldo(tabungan.tarikSaldo(nominal)); //Update data saldo dengan hasil pengurangan
        System.out.println("");
    }
}