package Buoi6.QLSV;

public class Student {
    private String id;
    private String fullname;
    private double gpa;
    // Constructor
    public Student (String id, String fullname, double gpa){
        this.id=id;
        this.fullname=fullname;
        this.gpa=gpa;
    }
    public String getID(){
        return id;
    }
    public void setID(String id){
        this.id=id;
    }
    public String getfullname(){
        return fullname;
    }
    public void serfullname(String fullname){
        this.fullname=fullname;
    }
    public double getGPA(){
        return gpa;
    }
    public void setGPA(double gpa){
        this.gpa=gpa;
    }
    // toString()
    @Override
    public String toString() {
        return String.format("%s - %s - %.2f", id, fullname, gpa);
    }

}