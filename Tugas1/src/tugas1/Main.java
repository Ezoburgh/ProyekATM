package tugas1;

import java.util.Scanner;

/**
 * Kelas utama yang berfungsi sebagai tahap awal aplikasi ATM
 * Kelas ini mengelola loop menu utama dan interaksi pengguna
 */
public class Main {

    /**
     * Tahap awal eksekusi program ATM
     * Metode ini menjalankan loop menu utama aplikasi
     * menerima input pengguna, dan mengarahkan ke fungsi yang sesuai.
     *
     * @param args Argumen command line (tidak digunakan dalam aplikasi ini).
     */
    public static void main(String[] args) {
        int menu = 0;
        Nasabah nasabah = new Nasabah();
        Tabungan tabungan = new Tabungan();
        
        while(menu != 4){
            Scanner inputMenu = new Scanner(System.in);
            System.out.println("Aplikasi ATM Bank Maju Mundur");
            System.out.println("==================================");
            System.out.println("1) Lihat Data Tabungan");
            System.out.println("2) Pengisian Saldo Tabungan");
            System.out.println("3) Penarikan Saldo Tabungan");
            System.out.println("4) Keluar Aplikasi");
            System.out.println("");
            System.out.print("Pilih Menu  : ");
            menu = inputMenu.nextInt();
            
            switch(menu){
                case 1 : 
                    nasabah.tampilDataTabungan(tabungan);
                break;
                case 2 : 
                    nasabah.pengisianSaldo(tabungan);
                break;
                case 3 : 
                    nasabah.penarikanSaldo(tabungan);
                break;
                case 4 : 
                    System.out.println("Terimakasih Telah Menggunakan Aplikasi");
                break;
                default : System.out.println("Maaf Data Yang Anda Inputkan SALAH");
            }
        }
        
    }
    
}