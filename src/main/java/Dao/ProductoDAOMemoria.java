/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Dao;

import ec.edu.ups.carrito.models.Producto;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class ProductoDAOMemoria implements ProductoDao{
    private List<Producto> lista ;

    public ProductoDAOMemoria() {
        lista = new ArrayList<>();
    }

    @Override
    public void crear(Producto producto) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Producto buscar(int codigo) {
        for(Producto producto : lista){
            if (producto.getCodigo() == codigo){
                return producto;
            }
        }
        return null;
    }

    @Override
    public void actualizar(int codigo, Producto producto) {
        for(int i = 0; i < lista.size();i++){
            Producto productoEncontrado= lista.get(i);
            if(productoEncontrado.getCodigo()==codigo){
                lista.set(i, producto);
                break;
            }
            
        }
    }

    @Override
    public void eliminar(int codigo) {
        Producto productoEncontrado = buscar(codigo);
        if(productoEncontrado != null){
            lista.remove(productoEncontrado);
            
        }
        
        
    }
    
    
    
    
    
}
