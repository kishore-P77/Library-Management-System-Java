package model;

public class Student {

    private int studentId;
    private String name;
    private String department;
    private int year;
    private String phone;

    public Student() {
    }

    public Student(int studentId, String name, String department, int year, String phone) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.year = year;
        this.phone = phone;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}