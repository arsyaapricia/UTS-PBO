/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package MainClass;
import Encapsulation.Tiket;
import Polymorphism.TiketBioskop;
import Polymorphism.Pembeli;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author User
 */
public class PenjualanTiket {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("------------------------------------");
        System.out.println("Selamat Datang di Sistem Pembelian Tiket ");
        System.out.println("Silahkan memilih menu pesanan anda ");
        System.out.println("------------------------------------\n");
        
        ArrayList<Tiket> daftarTiket = new ArrayList<>();
        daftarTiket.add(new TiketBioskop("Avengers: Doomsday ", 35000, 50));
        daftarTiket.add(new TiketBioskop("Avengers Infinity War ", 35000, 50));
        daftarTiket.add(new TiketBioskop("Black Panther Wakanda Forever ", 350000, 50));
        daftarTiket.add(new TiketBioskop("Caption Marvel ", 35000, 50));
        daftarTiket.add(new TiketBioskop("Thor Love and Thunder ", 350000, 50));
        daftarTiket.add(new TiketBioskop("Doctor Strange In The Multiverse of Madness ", 35000, 50));
        daftarTiket.add(new TiketBioskop("Guardiands Of The Galaxy Vol.2 ", 35000, 50));
        daftarTiket.add(new TiketBioskop("Spider-Man: No Way Home ", 35000, 50));
        daftarTiket.add(new TiketBioskop("Ant-Man and the Wasp ", 35000, 50));
        daftarTiket.add(new TiketBioskop("Thunderbolts The New Avengers  ", 35000, 50));
     
        System.out.print("Masukkan nama pembeli: ");
        String nama = input.nextLine();

        Pembeli pembeli = new Pembeli(nama);

        System.out.println("\n---Daftar Tiket---");
        int no = 1;
        for (Tiket t : daftarTiket) {
            System.out.print(no++ + " . ");
            t.tampilkanInfo(); 
        }
        System.out.print("\nPilih nomor tiket: ");
        int pilihan = input.nextInt();
        System.out.print("Jumlah tiket: ");
        int jumlah = input.nextInt();

        Tiket tiketDipilih = daftarTiket.get(pilihan - 1);

        if (jumlah <= tiketDipilih.stok()) {
            double total = tiketDipilih.harga() * jumlah;
            tiketDipilih.stok(tiketDipilih.stok() - jumlah);

            System.out.println("\n---Struk Pembelian--- ");
            System.out.println("Nama Pembeli: " + pembeli.nama());
            tiketDipilih.tampilkanInfo();
            System.out.println("Jumlah Beli: " + jumlah);
            System.out.println("Total Bayar: Rp. " + total);
            System.out.println("\nTerima kasih sudah membeli tiket! ");
        } else {
            System.out.println(" Stok tiket tidak mencukupi! ");
        }
    }
}
