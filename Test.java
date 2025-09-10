public class Test {
    public static void main(String[] args) {
        Student s1 = new Student("Maryam", "maryam@cui.lahore", 3.4);
        s1.display();
        s1.setGpa(3.8);
        System.out.println("Updated GPA: " + s1.getGpa());
    }
}
