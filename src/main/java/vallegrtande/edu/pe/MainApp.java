
package vallegrtande.edu.pe;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class MainApp {
    public static void main(String[] args) {
        // Aplicar Look & Feel del sistema (o Nimbus si prefieres)
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ex) {
            // Si falla, simplemente seguimos con el Look & Feel por defecto
            ex.printStackTrace();
        }

        // Crear la ventana en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            WelcomeFrame frame = new WelcomeFrame();
            frame.setAppIcon("https://www.flaticon.es/icono-gratis"); // Asegúrate de que icon.png esté en src/main/resources o en el classpath
            frame.setVisible(true);
        });
    }
}
