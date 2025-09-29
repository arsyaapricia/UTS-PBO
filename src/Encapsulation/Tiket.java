/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Encapsulation;

/**
 *
 * @author User
 */
public class Tiket {
    private String namaFilm;
    private double harga;
    private int stok;

    public Tiket(String namaFilm, double harga, int stok) {
        this.namaFilm = namaFilm;
        this.harga = harga;
        this.stok = stok;
    }
    public String namaFilm() {
        return namaFilm;
    }
    public double harga() {
        return harga;
    }
    public int stok() {
        return stok;
    }
    public void tampilkanInfo() {
        System.out.println(namaFilm + " - Rp" + harga + " (Stok: " + stok + ")");
    }

    public void stok(int i) {
        System.out.println(stok + " Jumlah Stok");
    }
    

}

