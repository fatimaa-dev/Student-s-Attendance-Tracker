import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import com.toedter.calendar.JDateChooser;

public class AttendanceTrackerGUI extends JFrame {

    DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID","Subject","Present","Date"},0);

    public AttendanceTrackerGUI() {
        setTitle("Admin Attendance");
        setSize(700,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTable table = new JTable(model);
        JButton mark = new JButton("Mark Attendance");

        add(new JScrollPane(table),BorderLayout.CENTER);
        add(mark,BorderLayout.SOUTH);

        mark.addActionListener(e -> markAttendance());
        setVisible(true);
    }

    private void markAttendance() {
        JTextField id = new JTextField();
        JTextField sub = new JTextField();
        JDateChooser dc = new JDateChooser();

        Object[] fields = {"ID",id,"Subject",sub,"Date",dc};

        if (JOptionPane.showConfirmDialog(this,fields,"Attendance",
                JOptionPane.OK_CANCEL_OPTION)!=0) return;

        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps =
                con.prepareStatement("INSERT INTO attendance VALUES (?,?,?,?)");
            ps.setString(1,id.getText());
            ps.setString(2,sub.getText());
            ps.setString(3,new SimpleDateFormat("dd-MM-yyyy").format(dc.getDate()));
            ps.setInt(4,1);
            ps.executeUpdate();
            model.addRow(new Object[]{id.getText(),sub.getText(),"Yes",dc.getDate()});
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
