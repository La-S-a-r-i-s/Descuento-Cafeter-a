
package com.cafeteria.servicio;

import com.cafeteria.modelo.Pedido;
import com.cafeteria.modelo.ResultadoPedido;
import com.cafeteria.descuento.ReglaDescuento;

public class ServicioDescuento {

    private final ReglaDescuento reglaDescuento;

    public ServicioDescuento(ReglaDescuento reglaDescuento) {

        if (reglaDescuento == null) {
            throw new IllegalArgumentException(
                    "La regla de descuento no puede ser null.");
        }

        this.reglaDescuento = reglaDescuento;
    }

    public ResultadoPedido procesarPedido(Pedido pedido) {

        if (pedido == null) {
            throw new IllegalArgumentException(
                    "El pedido no puede ser null.");
        }

        double totalOriginal = pedido.calcularTotalPedido();

        return procesarMonto(totalOriginal);
    }

    public ResultadoPedido procesarMonto(double totalOriginal) {

        if (!Double.isFinite(totalOriginal) || totalOriginal < 0) {
            throw new IllegalArgumentException(
                    "El total debe ser un número válido y no negativo.");
        }

        double descuento =
                reglaDescuento.calcularDescuento(totalOriginal);

        if (!Double.isFinite(descuento)
                || descuento < 0
                || descuento > totalOriginal) {

            throw new IllegalArgumentException(
                    "El descuento calculado no es válido.");
        }

        // ESTA LÍNEA ES FUNDAMENTAL:
        return new ResultadoPedido(totalOriginal, descuento);
    }
}
