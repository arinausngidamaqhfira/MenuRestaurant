/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polimorfisme;

/**
 *
 * @author RPL1-16
 */
public class Makanan extends Menu {
    private boolean pedas;
    
    public Makanan(String nama, double harga, boolean pedas){
        super(nama, harga);
        this.pedas = pedas;
    }
    
    
    public void tampilData(){
        super.tampilData();
        System.out.println("PEDAS     :"+(pedas ? "YA":"TIDAK"));
    }
}
