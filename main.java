/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polimorfisme;

/**
 *
 * @author RPL1-16
 */
public class main {
    public static void main (String args []){
        Menu p1 = new Menu("MENU UMUM", 15000);
        Menu p2 = new Makanan("NASI GORENG", 20000, true);
        Menu p3 = new Minuman ("TEH", 8000, true);
        Menu p4 = new Dessert ("CHESE CAKE", 15000, false);
        
        System.out.println("----------MENU----------");
        p1.tampilData();
        System.out.println("------MENU MAKANAN-------");
        p2.tampilData();
        System.out.println("------MENU MINUMAN-------");
        p3.tampilData();
        System.out.println("------MENU DESSERT-------");
        p4.tampilData();
        System.out.println("-------TOTAL HARGA-------");
        hitungHargaTotal(p2);
        hitungHargaTotal(p3);
        hitungHargaTotal(p4);
        
    }
    public static void hitungHargaTotal(Menu p){
    if (p instanceof Makanan){
        Makanan makanan = (Makanan) p;
        System.out.println("TOTAL HARGA MAKANAN & PAJAK : Rp"+ (makanan.harga*1.1));
  
        
    } else if (p instanceof Minuman){
         Minuman minuman = (Minuman) p;
        System.out.println("TOTAL HARGA MINUMAN & PAJAK : Rp"+ (minuman.harga*1.05));
    } else if(p instanceof Dessert){
        Dessert dessert = (Dessert) p;
        System.out.println("TOTAL HARGA DESSERT & PAJAK : Rp"+ (dessert.harga*1.05));
    }
    
    else{
        System.out.println("TOTAL HARGA MENU = Rp"+p.harga);
    }
}
}