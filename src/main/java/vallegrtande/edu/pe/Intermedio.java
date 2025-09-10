package vallegrtande.edu.pe;

import javax.swing.*;
import java.awt.*;

class VentanaIntermedia {
    public static void main(String[] args) {
        // Crear ventana
        JFrame ventana = new JFrame("Bienvenid@");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(350, 200);
        ventana.setLocationRelativeTo(null); // Centrar en la pantalla

        // Crear panel con fondo
        JPanel panel = new JPanel();
        panel.setBackground(Color.LIGHT_GRAY);

        // Crear botón
        JButton boton = new JButton("Mostrar saludo");
        boton.setBackground(Color.CYAN);

        // Acción del botón
        boton.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(ventana, "Ingresa tu nombre:");
            if (nombre != null && !nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(ventana,
                        "¡Hola, " + nombre + "! ¡Buen trabajo!");
            } else {
                JOptionPane.showMessageDialog(ventana,
                        "No ingresaste un nombre válido.");
            }
        });

        // Agregar botón al panel y panel a la ventana
        panel.add(boton);
        ventana.add(panel);

        // Mostrar ventana
        ventana.setVisible(true);
    }
}

