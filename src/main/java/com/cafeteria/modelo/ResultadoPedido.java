package com.cafeteria.modelo;

public class ResultadoPedido {

    private double totalOriginal;
    private double descuentoAplicado;
    private double totalFinal;

    public ResultadoPedido( double totalOriginal, double descuentoAplicado){

        if (totalOriginal < 0 || descuentoAplicado<0
        || descuentoAplicado > totalOriginal){
            throw new IllegalArgumentException("Los valores del pedido no son validos.");
        }
        this.totalOriginal = totalOriginal;
        this.descuentoAplicado = descuentoAplicado;
        this.totalFinal = totalOriginal - descuentoAplicado;

    }
public double getTotalOriginal(){
        return totalOriginal;
}
public double getDescuentoAplicado(){
        return descuentoAplicado;
}
public  double getTotalFinal(){
        return totalFinal;
    }

}
