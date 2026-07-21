package club.ui;

import javax.swing.SwingUtilities;
import club.dominio.Videoclub;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Videoclub core = new Videoclub();
                VentanaPrincipal app = new VentanaPrincipal(core);
                app.setVisible(true);
            }
        });
    }
}