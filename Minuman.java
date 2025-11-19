/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polimorfisme;

/**
 *
 * @author RPL1-16
 */
public class Minuman extends Menu {
    private boolean dingin;
    
    public Minuman(String nama, double harga, boolean dingin){
        super(nama, harga);
        this.dingin = dingin;
    }
    
    public void tampilData(){
        super.tampilData();
        System.out.println("DINGIN    :"+(dingin ? "YA" : "TIDAK"));
    }
}
