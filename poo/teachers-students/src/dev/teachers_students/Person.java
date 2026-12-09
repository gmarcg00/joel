package dev.teachers_students;

import java.util.Objects;

import static java.util.Objects.isNull;

public class Person {

    private String firstName;
    private String lastName;
    private String dni;

    public Person(String dni){
        this.dni = dni;
    }

    public Person(String dni, String firstName){
        this.dni = dni;
        this.firstName = firstName;
    }

    public Person(String dni, String firstName, String lastName){
        this.dni = dni;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName(){
        return this.firstName;
    }

    public String getLastName(){
        return this.lastName;
    }

    public String getDni(){
        return this.dni;
    }

    public void showBasicInfo(){
        System.out.println("DNI: " + getDni());
        System.out.println("NAME: " + getFirstName());
        System.out.println("LAST NAME: " + getLastName());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (isNull(obj)|| getClass() != obj.getClass()) {
            return false;
        }

        Student other = (Student) obj;
        return Objects.equals(this.getDni(), other.getDni());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getDni());
    }

}
