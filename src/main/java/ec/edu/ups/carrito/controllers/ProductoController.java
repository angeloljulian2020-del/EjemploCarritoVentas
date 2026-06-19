/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.carrito.controllers;

import Dao.ProductoDao;
import ec.edu.ups.carrito.models.Producto;
import ec.edu.ups.carrito.views.CrearProductoView;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author ASUS
 */
public class ProductoController {
    private ProductoDao productoDao;
    private CrearProductoView crearProductoView;

    public ProductoController(ProductoDao productoDao, CrearProductoView crearProductoView) {
        this.productoDao = productoDao;
        this.crearProductoView = crearProductoView;
        configurarEventosCrearProducto();
    }
    
    public void crearProducto(){
        int codigo= Integer.parseInt(crearProductoView.getTxtCodigo().getText());
        String nombre = crearProductoView.getTxtNombre().getText();
        double precio = Double.parseDouble(crearProductoView.getTxtPrecio().getText());
        
        Producto producto =  new Producto(codigo, nombre,precio);
        productoDao.crear(producto);
        System.out.println("Producto creado exitosamente");
    }
    public void configurarEventosCrearProducto(){
        crearProductoView.getBtnAceptar().addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e){
                crearProducto();
        
        
        }
        });
    
    }
    
    
    
}
