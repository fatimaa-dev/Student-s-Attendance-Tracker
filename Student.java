import java.util.*;

public class Student {
    public String id;
    public String name;
    public ArrayList<String> subjects = new ArrayList<>();

    public Student(String name, String id) {
        this.name = name;
        this.id = id;
    }

    public void addSubject(String subject) {
        subjects.add(subject);
    }
}
