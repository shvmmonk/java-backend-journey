package oops;

public class Student extends Person{
    private int marks;

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public Student(String name, int id, int marks) {
        super(name, id);
        this.marks = marks;
    }

    @Override 
    public String getRole(){
        return "Student";
    }
}
