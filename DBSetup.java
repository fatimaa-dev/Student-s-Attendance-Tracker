import java.sql.*;

public class DBSetup {
    public static void setup() {
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            st.execute("CREATE TABLE IF NOT EXISTS students(id TEXT PRIMARY KEY, name TEXT)");
            st.execute("CREATE TABLE IF NOT EXISTS subjects(student_id TEXT, subject TEXT)");
            st.execute("""
                CREATE TABLE IF NOT EXISTS attendance(
                    student_id TEXT,
                    subject TEXT,
                    date TEXT,
                    present INTEGER
                )
            """);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
