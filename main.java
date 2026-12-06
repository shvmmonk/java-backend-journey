import java.util.ArrayList;

public class main {
    public static void main(String[] args) {
        student s1 = new student("Shivam", 1, 100);
        student s2 = new student("Aman", 2, 98);
        student s3 = new student("Naman", 3, 90);
        student s4 = new student("kamal", 4, 85);

        ArrayList<student> students = new ArrayList<>();
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);

        for (student s : students) {
            System.out.println(s);
        }

        System.out.println("class average: " + classAverage(students));
        System.out.println("class highest marks is: " + highestMarks(students));;

    }

    public static int classAverage(ArrayList<student> students) {
        int sum = 0;
        for (student s : students) {
            sum = sum + s.getMarks();
        }

        return (sum / students.size());

    }

    public static int highestMarks(ArrayList<student> students){
        int highestMarks = 0;
        for(student s : students){
            if(s.getMarks() > highestMarks){
                highestMarks = s.getMarks();
            }

        }
        return highestMarks;
    }

}
