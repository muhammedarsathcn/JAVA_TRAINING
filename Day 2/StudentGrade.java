import java.util.*;


/**
 * Class to determine letter grade for the student by their total Marks
 *
 */
class Student {

    String rollNo;
    String name;
    String email;
    private char grade;
    String department;
    String year;
    private int totalMark;
    private static int studentCount = 0;
    private static final TreeMap<Integer, Character> gradeMap = new TreeMap<>();

    Student(String name, String email, String department, String year, int totalMark, List<Student> studentList) {

        this.rollNo = String.valueOf(++studentCount);
        this.name = name;
        this.email = email;
        this.department = department;
        this.year = year;
        this.totalMark = totalMark;
        grade = calculateGrade(totalMark);
    }

    static {
        gradeMap.put(0, 'E');
        gradeMap.put(60, 'D');
        gradeMap.put(70, 'C');
        gradeMap.put(80, 'B');
        gradeMap.put(90, 'A');
        gradeMap.put(100, 'O');
    }

    String getRollNo() {
        return this.rollNo;
    }

    Student() {
    }


    /**
     * To calculate the letter grade from the totalMark
     *
     * @param totalMark to which need to calculate grade
     * @return the letter grade
     */
    char calculateGrade(int totalMark) {
        int percentage = (totalMark / 5);
        return gradeMap.floorEntry(percentage).getValue();

    }


    /**
     * To set the total Mark
     *
     * @param totalMark which need to update
     */
    void setTotalMark(int totalMark) {
        this.totalMark = totalMark;
        this.grade = calculateGrade(totalMark);
    }

    /**
     * function to find the student using rollNo
     *
     * @param students is the list of students
     * @param rollNo   is the roll no of the  student
     *
     */
    static Student findStudent(List<Student> students, String rollNo) {
        for (Student std : students) {
            if (std.getRollNo().equals(rollNo)) {
                return std;
            }
        }
        return null;
    }


    public String toString() {
        return "Report of the Student :" + name + "\n" + "Roll Number: " + rollNo + "\n" + "year: " + year + "\nEmail: " + email + "\nDepartment: " + department + "\nTotal Mark: " + totalMark + "\nGrade: " + grade + "\n";

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public char getGrade() {
        return grade;
    }

    public void setGrade(char grade) {
        this.grade = grade;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public int getTotalMark() {
        return totalMark;
    }
}


class StudentGrade {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        Scanner sc = new Scanner(System.in);
        Student student1 = new Student("std1", "std@gmail.com", "cse", "4", 400, students);
        Student student2 = new Student("std2", "std@gmail.com", "cse", "4", 450, students);
        Student student3 = new Student("std3", "std@gmail.com", "cse", "4", 460, students);

        students.add(student1);
        students.add(student2);
        students.add(student3);


        while (true) {
            System.out.println("Enter 1 for profile, Enter 2 for changing totalMark and Enter 3 for terminate");
            int choice = sc.nextInt();
            sc.nextLine();
            System.out.println("Enter the rollNo");
            String roll = sc.nextLine();

            Student student = Student.findStudent(students, roll);

            if (student != null) {
                switch (choice) {
                    case 1:
                        System.out.println(student);
                        break;
                    case 2:
                        setNewMark(student, sc);
                        break;
                    case 3:
                        System.exit(1);
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } else {
                System.out.println("Student Not found");
            }
        }

    }


    /**
     * this is used to set new total Mark
     *
     * @param student for who need to change the total Mark
     * @param scanner to get input from the teacher
     */
    static void setNewMark(Student student, Scanner scanner) {
        System.out.println("Enter your new Total Mark");
        int newMark = scanner.nextInt();
        student.setTotalMark(newMark);
    }

}