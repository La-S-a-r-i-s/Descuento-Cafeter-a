
package com.cafeteria;

import com.cafeteria.vista.VentanaPrincipal;
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        // Iniciar la aplicación gráfica
        SwingUtilities.invokeLater(() -> {

            VentanaPrincipal ventana =
                    new VentanaPrincipal();

            ventana.setVisible(true);

        });
    }
}
