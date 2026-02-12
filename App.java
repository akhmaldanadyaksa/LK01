/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Akhmal
 */
public class App {
    public static void main(String[] args) {
        BujurSangkar bujurSangkar = new BujurSangkar("Bujur Sangkar", 5);
        Lingkaran lingkaran = new Lingkaran("Lingkaran", 7);
        
        bujurSangkar.info();
        System.out.println("Luas : " + bujurSangkar.luas());
        System.out.println();
        
        lingkaran.info();
        System.out.println("Luas : " + lingkaran.luas());
    }
    
}
