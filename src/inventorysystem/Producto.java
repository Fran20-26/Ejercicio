/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inventorysystem;

/**
 *w
 * @author dam
 */
public class Producto {
    String nombre;
    float precio;
    public int confirmarStock (int stock) {
        int Stock = stock;
        return Stock;
    }
    public int eliminarProducto (int stock) {
        int Stock = stock -1;
        return Stock;
    }
}
