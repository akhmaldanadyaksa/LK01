/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Akhmal
 */
public class BujurSangkar extends BidangDuaDimensi {
    private double sisi;
    
    public BujurSangkar(String nama, double sisi) {
        super(nama);
        this.sisi = sisi;
    }
    public double luas() {
        return sisi * sisi;
    }
}
