package module2;

public class Main {

    public static void main(String[] args) {

      
        Person.personType();

      
        Student s = new Student();
        s.showPerson();     
        s.showStudent();
        Student.studentInfo();

        System.out.println();

        
        Teacher t = new Teacher();
        t.showPerson();    
        t.showTeacher();
        Teacher.teacherInfo();

        System.out.println();

        MathsTeacher mt = new MathsTeacher();
        mt.showPerson();      
        mt.showTeacher();     
        mt.showMathsTeacher();
        MathsTeacher.mathTeacherInfo();
    }
}