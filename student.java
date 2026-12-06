import java.util.ArrayList;

 class student{
    private String name;
    private int rollNo;
    private int marks;

    student(String name , int rollNo , int marks){
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public String getName(){
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public int getRollNo(){
        return rollNo;
    }

    public int getMarks(){
        return  marks;
    }

    @Override 
    public String toString(){
        return name +" (Roll No." + rollNo + " ): " + marks;
    }   

}

