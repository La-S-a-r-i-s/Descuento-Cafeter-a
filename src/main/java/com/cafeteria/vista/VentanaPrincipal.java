
package com.cafeteria.vista;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

import com.cafeteria.modelo.Producto;
import com.cafeteria.modelo.Pedido;
import com.cafeteria.modelo.Bebida;
import com.cafeteria.modelo.Comida;
import com.cafeteria.modelo.ResultadoPedido;

import com.cafeteria.descuento.ReglaDescuento;
import com.cafeteria.servicio.ServicioDescuento;

public class VentanaPrincipal extends JFrame {

    // 1. Componentes de la interfaz
    private JComboBox<Producto> comboProductos;
    private JButton btnAgregar;
    private JButton btnCalcular;
    private JTextArea areaPedido;
    private JTextArea areaResultado;

    // 2. Catálogo de productos
    private final List<Producto> productos;

    // 3. Gestión del pedido
    private final Pedido pedido;

    // 4. Servicio de descuentos
    private final ServicioDescuento servicio;

    public VentanaPrincipal() {

        // 5. Crear regla de descuento
        ReglaDescuento regla = total ->
                total > 10 ? total * 0.15 : 0.0;

        servicio = new ServicioDescuento(regla);

        // 6. Crear catálogo de productos
        productos = new ArrayList<>();

        productos.add(new Bebida("Café", 5.0));
        productos.add(new Comida("Sándwich", 8.0));

        // 7. Crear pedido vacío
        pedido = new Pedido();

        // 8. Configurar ventana
        setTitle("Sistema de Pedidos - Panadería");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 9. Crear panel principal
        JPanel panelPrincipal = new JPanel(new BorderLayout(10, 10));

        panelPrincipal.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // 10. Crear título
        JLabel lblTitulo = new JLabel(
                "SISTEMA DE PEDIDOS - PANADERÍA",
                SwingConstants.CENTER
        );

        lblTitulo.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        // 11. Crear menú desplegable
        comboProductos = new JComboBox<>(
                productos.toArray(new Producto[0])
        );

        comboProductos.setRenderer((lista, producto, indice,
                                    seleccionado, enfocado) -> {

            JLabel etiqueta = new JLabel();

            if (producto != null) {
                etiqueta.setText(
                        producto.getNombre() + " - $" +
                                producto.getPrecio()
                );
            }

            if (seleccionado) {
                etiqueta.setBackground(lista.getSelectionBackground());
                etiqueta.setForeground(lista.getSelectionForeground());
            } else {
                etiqueta.setBackground(lista.getBackground());
                etiqueta.setForeground(lista.getForeground());
            }

            etiqueta.setOpaque(true);
            etiqueta.setBorder(
                    BorderFactory.createEmptyBorder(5, 5, 5, 5)
            );

            return etiqueta;
        });

        // 12. Crear botón para agregar productos
        btnAgregar = new JButton("Agregar al pedido");

        // 13. Crear panel de selección
        JPanel panelSeleccion = new JPanel(
                new GridLayout(2, 1, 5, 5)
        );

        panelSeleccion.add(comboProductos);
        panelSeleccion.add(btnAgregar);

        // 14. Crear área para mostrar el pedido
        areaPedido = new JTextArea(10, 30);
        areaPedido.setEditable(false);
        areaPedido.setLineWrap(true);

        JScrollPane scrollPedido = new JScrollPane(areaPedido);

        // 15. Crear área de resultados
        areaResultado = new JTextArea(6, 30);
        areaResultado.setEditable(false);
        areaResultado.setLineWrap(true);

        JScrollPane scrollResultado =
                new JScrollPane(areaResultado);

        // 16. Crear panel central
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));

        panelCentral.add(
                panelSeleccion,
                BorderLayout.NORTH
        );

        panelCentral.add(
                new JLabel("PRODUCTOS DEL PEDIDO"),
                BorderLayout.CENTER
        );

        panelCentral.add(
                scrollPedido,
                BorderLayout.SOUTH
        );

        // 17. Crear panel inferior
        JPanel panelInferior = new JPanel(new BorderLayout(5, 5));

        btnCalcular = new JButton("Calcular pedido");

        panelInferior.add(
                btnCalcular,
                BorderLayout.NORTH
        );

        panelInferior.add(
                scrollResultado,
                BorderLayout.CENTER
        );

        // 18. Organizar ventana
        panelPrincipal.add(lblTitulo, BorderLayout.NORTH);
        panelPrincipal.add(panelCentral, BorderLayout.CENTER);
        panelPrincipal.add(panelInferior, BorderLayout.SOUTH);

        add(panelPrincipal);

        // 19. Conectar los botones
        btnAgregar.addActionListener(e -> agregarProducto());

        btnCalcular.addActionListener(e -> calcularPedido());
    }

    // 20. Método para agregar productos
    private void agregarProducto() {

        Producto productoSeleccionado =
                (Producto) comboProductos.getSelectedItem();

        if (productoSeleccionado == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Seleccione un producto.",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        pedido.agregarProducto(productoSeleccionado);

        actualizarListaPedido();
    }

    // 21. Actualizar la lista de productos
    private void actualizarListaPedido() {

        StringBuilder texto = new StringBuilder();

        int numero = 1;

        for (Producto producto : pedido.getProductos()) {

            texto.append(numero++)
                    .append(". ")
                    .append(producto.getNombre())
                    .append(" - $")
                    .append(String.format("%.2f", producto.getPrecio()))
                    .append("\n");
        }

        texto.append("\nTotal de productos: ")
                .append(pedido.getProductos().size());

        areaPedido.setText(texto.toString());
    }

    // 22. Calcular el pedido y el descuento
    private void calcularPedido() {

        if (pedido.getProductos().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Primero debe agregar productos al pedido.",
                    "Pedido vacío",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        ResultadoPedido resultado =
                servicio.procesarPedido(pedido);

        areaResultado.setText(
                "RESUMEN DE LA COMPRA\n" +
                        "-------------------------\n" +
                        "Total original: $" +
                        String.format("%.2f", resultado.getTotalOriginal()) + "\n" +
                        "Descuento aplicado: $" +
                        String.format("%.2f", resultado.getDescuentoAplicado()) + "\n" +
                        "Total a pagar: $" +
                        String.format("%.2f", resultado.getTotalFinal())
        );
    }
}
