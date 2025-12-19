import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;

class StudentDashboard extends JFrame {
    public StudentDashboard(Student s) {
        setTitle("Student Dashboard - " + s.name);
        setSize(600,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        DefaultTableModel model =
            new DefaultTableModel(new String[]{"Subject","Date","Present"},0);

        JTable table = new JTable(model);
        add(new JScrollPane(table));

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps =
                con.prepareStatement("SELECT * FROM attendance WHERE student_id=?");
            ps.setString(1,s.id);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("subject"),
                    rs.getString("date"),
                    rs.getInt("present")==1?"Yes":"No"
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        setVisible(true);
    }
}
