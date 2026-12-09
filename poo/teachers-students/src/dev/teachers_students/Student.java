package dev.teachers_students;

import java.util.ArrayList;
import java.util.List;

public class Student extends Person{

    private List<Double> grades;

    public Student(String dni){
        super(dni);
        this.grades = new ArrayList<>();
    }

    public Student(String dni, String firstName){
        super(dni,firstName);
        this.grades = new ArrayList<>();
    }

    public Student(String firstName, String lastName, String dni) {
        super(firstName, lastName, dni);
        this.grades = new ArrayList<>();
    }

    public List<Double> getGrades() {
        return grades;
    }

    public int getGradeCount() {
        return grades.size();
    }

    public Double getGrade(int index) {
        if (index < 0 || index >= grades.size()) {
            return null;
        }
        return grades.get(index);
    }

    public void showStudentInfo() {
        showBasicInfo();
        for (int i = 0; i < grades.size(); i++){
            System.out.println("NOTA " + (i+1) +": " + grades.get(i));
        }
    }

}
