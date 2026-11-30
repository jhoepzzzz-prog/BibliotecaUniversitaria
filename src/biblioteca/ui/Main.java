package biblioteca.ui;
import biblioteca.ui.servicio.*;
import javax.swing.*;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch(Exception ignored) {}
            BibliotecaService servicio;
            try { servicio=java.util.Arrays.asList(args).contains("--demo") ? new DemoBibliotecaService() : new MySqlBibliotecaService(System.getenv().getOrDefault("DB_URL","jdbc:mysql://localhost:3306/biblioteca_universitaria"),System.getenv().getOrDefault("DB_USER","root"),System.getenv().getOrDefault("DB_PASSWORD","")); }
            catch(IllegalArgumentException ex){JOptionPane.showMessageDialog(null,ex.getMessage());return;}
            new VentanaLogin(servicio).setVisible(true);
        });
    }
}
