package tugas1;

/**
 * Merepresentasikan rekening tabungan nasabah
 * Kelas ini mengelola data saldo serta operasi dasar
 * seperti tambah saldo dan tarik saldo
 */
public class Tabungan {
    //Deklarasi Atribut & Tipe Data
    private int saldo;
    
    /**
     * Konstruktor untuk kelas Tabungan
     * Menginisialisasi saldo awal nasabah sebesar 2.000.000
     */
    public Tabungan(){
        //Inisialisasi nilai Saldo dengan 2 jt
        this.saldo = 2000000;
    }

    /**
     * Mendapatkan nilai saldo saat ini
     * @return int Jumlah saldo saat ini
     */
    public int getSaldo() {
        return saldo;
    }

    /**
     * Mengatur atau memperbarui nilai saldo
     * Terdapat validasi sederhana untuk memastikan saldo tidak negatif
     *
     * @param saldo Nilai saldo baru yang ingin diatur
     */
    public void setSaldo(int saldo) {
        if(saldo >= 0){
            this.saldo = saldo;
        }
    }
    
    /**
     * Menghitung total saldo setelah penambahan (transfer masuk)
     * Metode ini tidak mengubah saldo secara langsung
     * hanya mengembalikan hasil perhitungannya
     *
     * @param transfer Jumlah uang yang akan ditambahkan
     * @return int Saldo baru setelah ditambah
     */
    public int tambahSaldo(int transfer){
        int updateSaldo;
        updateSaldo = this.saldo + transfer; 
        
        return updateSaldo;
    }
    
    /**
     * Menghitung sisa saldo setelah penarikan (debit)
     * Metode ini tidak mengubah saldo secara langsung
     * hanya mengembalikan hasil perhitungannya
     *
     * @param debit Jumlah uang yang akan ditarik
     * @return int Saldo baru setelah ditarik
     */
    public int tarikSaldo(int debit){
        int updateSaldo;
        updateSaldo = this.saldo - debit;
        
        return updateSaldo;
    }
    
}