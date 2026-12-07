package oops;

public class Teacher extends Person{
    private String subject;

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Teacher(String name, int id, String subject) {
        super(name, id);
        this.subject = subject;
    }
    @Override 
    public String getRole(){
        return "Teacher";
    }
}
