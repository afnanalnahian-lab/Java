// Variables

public class Variables {
    public static void main(String[] args) {
        int age = 20;
        double gpa = 3.75;
        float height = 1.72f; // Literal needs 'f' (default decimal is double)
        char grade = 'A';
        boolean passed = true;
        String name = "Rafi"; // Not a primitive type, it's a class

        age = 21; // Variable value can be updated

        // Edge case: local variable must be assigned before reading
        int bonus;
        bonus = 5;

        // Gotcha: final locks the value; reassigning causes a compile error
        final int MAX_MARKS = 100;

        System.out.println(name);
        System.out.println(age);
        System.out.println(gpa);
        System.out.println(height);
        System.out.println(grade);
        System.out.println(passed);
        System.out.println(bonus);
        System.out.println(MAX_MARKS);
    }
}
