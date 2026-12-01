
package com.belleza.productividad;

import javax.swing.SwingUtilities;

public class ProductividadBelleza {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            VentanaProductividad ventana =
                    new VentanaProductividad();

            ventana.setVisible(true);
        });
    }
}
