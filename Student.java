public class Student {
    private String name;
    private String email;
    private double gpa;


    public Student(String name, String email, double gpa) {
        this.name = name;
        this.email = email;
        this.gpa = gpa;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public double getGpa() {
        return gpa;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Display method
    public void display() {
        System.out.println("Student Name: " + name);
        System.out.println("Student Email: " + email);
        System.out.println("Student GPA: " + gpa);
    }
}
