/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Polymorphism;

import Encapsulation.Tiket;

/**
 *
 * @author User
 */
public class TiketBioskop extends Tiket {
    public TiketBioskop(String nama, double harga, int stok) {
        super(nama, harga, stok);
    }
    public void TampilkanInfo() {
        System.out.println(" Tiket Bioskop: " + namaFilm() + " - Rp." + harga() + " Stok: " + stok());
    }
    
}
