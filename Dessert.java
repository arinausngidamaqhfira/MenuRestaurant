/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polimorfisme;

/**
 *
 * @author RPL1-16
 */
public class Dessert extends Menu{
    private boolean lessSugar;
    
    public Dessert(String nama, double harga, boolean lessSugar){
        super(nama, harga);
        this.lessSugar = lessSugar;
    }
    
    
    public void tampilData(){
        super.tampilData();
        System.out.println("LESS SUGAR:"+(lessSugar ? "YA":"TIDAK"));
    }
}
