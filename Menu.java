/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package polimorfisme;

/**
 *
 * @author RPL1-16
 */
public class Menu {
  protected String nama;
  protected double harga;
  
  public Menu(String nama, double harga){
      this.nama = nama;
      this.harga = harga;
  }

public void tampilData(){
    System.out.println("NAMA MENU :"+nama);
    System.out.println("HARGA     :Rp"+harga);
}
}
