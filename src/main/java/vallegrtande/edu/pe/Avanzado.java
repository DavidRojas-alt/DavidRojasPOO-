package vallegrtande.edu.pe;

import javax.swing.*;
import java.awt.*;
import java.util.Locale;
import java.util.ResourceBundle;

// Clase principal
 class VentanaAvanzada {
    public static void main(String[] args) {
        // Look and Feel Nimbus
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Crear ventana en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            Interfaz interfaz = new Interfaz();
            interfaz.mostrar();
        });
    }
}

// Clase encargada de la interfaz
class Interfaz {
    private JFrame ventana;
    private JButton botonSaludo, botonSalir;
    private JPanel panel;
    private JLabel etiqueta;

    // Idiomas (internacionalización con Locale)
    private ResourceBundle mensajes;

    public Interfaz() {
        Locale idioma = Locale.getDefault(); // Idioma del sistema
        mensajes = ResourceBundle.getBundle("mensajes", idioma);

        ventana = new JFrame(mensajes.getString("titulo"));
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(450, 300);
        ventana.setLocationRelativeTo(null);

        // Icono personalizado (asegúrate de tener un archivo icono.png en el proyecto)
        Image icon = Toolkit.getDefaultToolkit().getImage("icono.png");
        ventana.setIconImage(icon);

        // Etiqueta de bienvenida
        etiqueta = new JLabel(mensajes.getString("mensajeBienvenida"), JLabel.CENTER);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 18));
        etiqueta.setForeground(new Color(60, 60, 60));

        // Panel de botones
        panel = new JPanel();
        panel.setBackground(Color.WHITE);

        botonSaludo = new JButton(mensajes.getString("boton"));
        botonSaludo.setBackground(new Color(22, 165, 212)); // Azul claro
        botonSaludo.setFocusPainted(false);

        botonSalir = new JButton(mensajes.getString("salir"));
        botonSalir.setBackground(new Color(255, 128, 128)); // Rojo suave
        botonSalir.setFocusPainted(false);

        // Acción del botón de saludo
        botonSaludo.addActionListener(e -> {
            String nombre = JOptionPane.showInputDialog(ventana, mensajes.getString("ingresaNombre"));
            if (nombre != null) {
                nombre = nombre.trim();
                if (!nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(ventana,
                            mensajes.getString("saludo") + " " + nombre + "!");
                } else {
                    JOptionPane.showMessageDialog(ventana,
                            mensajes.getString("nombreInvalido"));
                }
            }
        });

        // Acción del botón salir
        botonSalir.addActionListener(e -> {
            int opcion = JOptionPane.showConfirmDialog(
                    ventana,
                    mensajes.getString("confirmarSalir"),
                    mensajes.getString("titulo"),
                    JOptionPane.YES_NO_OPTION
            );
            if (opcion == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        // Agregar botones al panel
        panel.add(botonSaludo);
        panel.add(botonSalir);

        // Usamos BorderLayout para organizar componentes
        ventana.setLayout(new BorderLayout());
        ventana.add(etiqueta, BorderLayout.NORTH);
        ventana.add(panel, BorderLayout.CENTER);
    }

    public void mostrar() {
        ventana.setVisible(true);
    }
}

