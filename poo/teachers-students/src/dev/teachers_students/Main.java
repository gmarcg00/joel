package dev.teachers_students;


public class Main {
    public static void main(String[] args) {
       Teacher teacher = new Teacher("Vicente","Sanchez","61611020W");
       Student student1 = new Student("Alejandro","Perez","12345678Z");
       teacher.addStudent(student1);
       teacher.addGrade(student1,6.0,7.5,5.7);
    }
}