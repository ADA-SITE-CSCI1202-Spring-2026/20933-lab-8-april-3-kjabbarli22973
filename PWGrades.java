import java.util.*;

public class PWGrades {
    public static void main(String[] args) {
        // a. Create map (student name -> GPA)
        Map<String, Double> students = new HashMap<>();

        // b. Add students
        students.put("Abdurrahman", 3.8);
        students.put("Babek", 3.2);
        students.put("|| Kir", 3.9);
        students.put("Nadir Sah", 2.9);
        students.put("Tomris", 3.9);

        // c. Find student(s) with highest GPA
        double maxGpa = Collections.max(students.values());
        System.out.println("Highest GPA: " + maxGpa);

        System.out.println("Student(s) with highest GPA:");
        for (Map.Entry<String, Double> entry : students.entrySet()) {
            if (entry.getValue() == maxGpa) {
                System.out.println(entry.getKey());
            }
        }

        // d. Find average GPA
        double sum = 0;
        for (double gpa : students.values()) {
            sum += gpa;
        }
        double average = sum / students.size();
        System.out.println("Average GPA: " + average);

        // e. Count students below average
        int count = 0;
        for (double gpa : students.values()) {
            if (gpa < average) {
                count++;
            }
        }
        System.out.println("Number of students below average GPA: " + count);
    }
}
