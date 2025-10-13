package atu.ie;

public class Student {
    public String name ;
    public String email;
    public String student;

    public Student () {
        System.out.print("");
        this.name="";
        this.email="";
        this.student="";

    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStudentId() {
        return student;
    }

    public void setStudentId(String student) {
        this.student = student;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
