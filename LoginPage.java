import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class LoginPage extends JFrame {
    private JTextField idField;
    private JPasswordField passField;

    public LoginPage() {
        setTitle("Attendance Login");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel p = new JPanel(new GridLayout(4,2,10,10));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        idField = new JTextField();
        passField = new JPasswordField();

        JButton login = new JButton("Login");
        JButton register = new JButton("Register");

        p.add(new JLabel("User ID"));
        p.add(idField);
        p.add(new JLabel("Password"));
        p.add(passField);
        p.add(login);
        p.add(register);

        add(p);

        login.addActionListener(e -> login());
        register.addActionListener(e -> new RegistrationPage(this));

        setVisible(true);
    }

    private void login() {
        String id = idField.getText();

        if (id.equalsIgnoreCase("admin")) {
            dispose();
            new AttendanceTrackerGUI();
            return;
        }

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM students WHERE id=?");
            ps.setString(1,id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Student s = new Student(rs.getString("name"), rs.getString("id"));
                dispose();
                new StudentDashboard(s);
            } else {
                JOptionPane.showMessageDialog(this,"Invalid ID");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
