import javax.swing.*;
import java.awt.*;
import java.sql.*;

class RegistrationPage extends JFrame {
    public RegistrationPage(JFrame parent) {
        setTitle("Register Student");
        setSize(300,200);
        setLocationRelativeTo(parent);
        setLayout(new GridLayout(3,2,10,10));

        JTextField name = new JTextField();
        JTextField id = new JTextField();
        JButton reg = new JButton("Register");

        add(new JLabel("Name"));
        add(name);
        add(new JLabel("ID"));
        add(id);
        add(new JLabel());
        add(reg);

        reg.addActionListener(e -> {
            try (Connection con = DBConnection.getConnection()) {
                PreparedStatement ps =
                    con.prepareStatement("INSERT INTO students VALUES (?,?)");
                ps.setString(1,id.getText());
                ps.setString(2,name.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this,"Registered");
                dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,"ID already exists");
            }
        });

        setVisible(true);
    }
}
