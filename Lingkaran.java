/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Akhmal
 */
public class Lingkaran extends BidangDuaDimensi {
    private double jariJari;
    public Lingkaran(String nama, double jariJari) {
        super(nama);
        this.jariJari = jariJari;
    }
    public double luas() {
        return 3.14 * jariJari * jariJari;
    }
}
