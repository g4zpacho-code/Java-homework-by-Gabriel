package system_desing;

public class Course
{
    private String courseName;
    private int capacity;

    private Student[] students;
    private int studentCount;

    public Course(String courseName, int capacity)
    {
        this.courseName = courseName;
        this.capacity = capacity;

        students = new Student[capacity];
        studentCount = 0;
    }

    public boolean addStudent(Student student)
    {
        // Check duplicate student ID

        for (int i = 0; i < studentCount; i++)
        {
            if (students[i].getId() == student.getId())
            {
                System.out.println("Student ID already exists!");
                return false;
            }
        }

        // Check course capacity

        if (studentCount >= capacity)
        {
            System.out.println("Course is full!");
            return false;
        }

        students[studentCount] = student;
        studentCount++;

        System.out.println(student.getName() + " enrolled in " + courseName);

        return true;
    }

    public void showStudents()
    {
        System.out.println("\nCourse: " + courseName);

        for (int i = 0; i < studentCount; i++)
        {
            System.out.println(
                    students[i].getName() + " | ID: " + students[i].getId()
            );
        }
    }
}
