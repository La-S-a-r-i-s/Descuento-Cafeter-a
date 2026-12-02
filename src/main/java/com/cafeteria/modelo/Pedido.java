package com.cafeteria.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Pedido {

    private final List<Producto> productos = new ArrayList<>();

    public  void agregarProducto(Producto producto){

        if (producto == null){
            throw new IllegalArgumentException("El producto no piede ser null");
        }
        productos.add(producto);
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }
    public double calcularTotalPedido(){

        return productos.stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
    }
}

