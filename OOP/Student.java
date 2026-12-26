package OOP;

class Student {
    String name; // field
    double age; // field
    double grade; // field

    void dispalyInfo() {
        System.out.println("Student name" + name);
        System.out.println("Student age" + age);
        System.out.println("Student grade" + grade);

    }

    public class Main {
        public static void main(String[] args) {
            Student st = new Student();
            st.name = "Ahmed";
            st.age = 21;
            st.grade = 100;
            st.dispalyInfo();

        }

    }

}
