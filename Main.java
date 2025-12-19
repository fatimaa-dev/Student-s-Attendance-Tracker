import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        DBSetup.setup();   // DB + tables
        SwingUtilities.invokeLater(LoginPage::new);
    }
}
