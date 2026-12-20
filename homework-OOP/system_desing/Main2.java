package system_desing;

public class Main2
{
    public static void main(String[] args)
    {
        Student student1 = new Student("Gabriel", 101);
        Student student2 = new Student("David", 102);
        Student student3 = new Student("Aram", 103);

        Student student4 = new Student("Karen", 104);
        Student student5 = new Student("Daniel", 105);
        Student student6 = new Student("Narek", 106);

        Course javaCourse = new Course("Java Programming", 3);
        Course cppCourse = new Course("C++ Programming", 3);

        student1.enroll(javaCourse);
        student2.enroll(javaCourse);
        student3.enroll(javaCourse);

        student4.enroll(cppCourse);
        student5.enroll(cppCourse);
        student6.enroll(cppCourse);

        // Trying to enroll a student with an existing ID

        Student duplicate = new Student("Another Student", 101);

        duplicate.enroll(javaCourse);

        javaCourse.showStudents();
        cppCourse.showStudents();
    }
}
