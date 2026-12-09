package dev.teachers_students;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends Person {

    private final int STUDENT_MAX_NUMBER_OF_GRADES = 3;

    private List<Person> students;

    public Teacher(String dni){
        super(dni);
        this.students = new ArrayList<>();
    }

    public Teacher(String dni, String firstName){
        super(dni,firstName);
        this.students = new ArrayList<>();
    }

    public Teacher(String firstName, String lastName, String dni) {
        super(firstName,lastName,dni);
        this.students = new ArrayList<>();
    }

    public List<Person> getStudents() {
        return students;
    }

    public boolean addStudent(Person student){
        if(this.students.contains(student)) return false;
        this.students.add(student);
        return true;
    }

    public boolean addGrade(Student student, double grade){
        if(!this.students.contains(student)) return false;
        if(student.getGradeCount() >= STUDENT_MAX_NUMBER_OF_GRADES) return false;
        student.getGrades().add(grade);
        return true;
    }

    public boolean addGrade(Student student, double grade1, double grade2){
        if(!this.students.contains(student)) return false;
        if(student.getGradeCount() > 1 ) return false;
        student.getGrades().add(grade1);
        student.getGrades().add(grade2);
        return true;
    }

    public boolean addGrade(Student student, double grade1, double grade2, double grade3){
        if(!this.students.contains(student)) return false;
        if(student.getGradeCount() > 0 ) return false;
        student.getGrades().add(grade1);
        student.getGrades().add(grade2);
        student.getGrades().add(grade3);
        return true;
    }

    public double getMedia(Student student){
        if(!this.students.contains(student)) return 0.0;
        double gradesAddition = 0.0;
        for (double grade: student.getGrades()){
            gradesAddition += grade;
        }
        return gradesAddition / student.getGrades().size();
    }

    public Student getBestStudent(){
        Student best = null;
        double bestGrade = 0.0;
        for(Person person : students){
            Student student = (Student) person;
            if(getMedia(student) > bestGrade){
                best = student;
                bestGrade = getMedia(student);
            }
        }
        return best;
    }

    public void showTeacherInfo(){
        showBasicInfo();
        System.out.println("LISTA DE ALUMNOS: ");
        showStudentsInfo();
    }

    public void showStudentsInfo(){
        for(Person person : students){
            Student student = (Student) person;
            student.showStudentInfo();
        }
    }

}
