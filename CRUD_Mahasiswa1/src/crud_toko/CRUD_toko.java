/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package crud_toko;

/**
 *
 * @author ACER
 */
public class CRUD_toko {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Koneksi.getKoneksi();
        LoginForm login = new LoginForm();
        login.setVisible(true);

    }
    
}
