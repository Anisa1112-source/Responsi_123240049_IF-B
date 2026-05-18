import view.LoginView;
import javax.swing.SwingUtilities;
 
public class Main {
    public static void main(String[] args) {
        // Pastikan Swing dijalankan di Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new LoginView();
        });
    }
}
 
