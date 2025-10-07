package org.example.Domain;

public class Student {
    private int idEstudiante;
    private String name;
    private String lastName;
    private String email;
    private String cellphone;

    public Student() {}

    public Student (int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public Student(String name, String lastName, String email, String cellphone) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.cellphone = cellphone;
    }

    public Student(int idEstudiante, String name, String lastName, String email, String cellphone) {
        this.idEstudiante = idEstudiante;
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.cellphone = cellphone;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(int idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCellphone() {
        return cellphone;
    }

    public void setCellphone(String cellphone) {
        this.cellphone = cellphone;
    }

    @Override
    public String toString() {
        return "Student{" +
                "idEstudiante=" + idEstudiante +
                ", name='" + name + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", cellphone='" + cellphone + '\'' +
                '}';
    }
}
