package com.cafeteria.descuento;

@FunctionalInterface
public interface ReglaDescuento {
    double calcularDescuento(double totalPedido);
}
