import java.util.*;

public class CGPAmarks {

    static int getGradePoint(int marks){
        if (marks > 91 && marks <= 100) return 10;
        else if (marks > 81 && marks <= 90) return 9;
        else if (marks > 71 && marks <= 80) return 8;
        else if (marks > 61 && marks <= 70) return 7;
        else if (marks > 51 && marks <= 60) return 6;
        else if (marks > 41 && marks <= 50) return 5;
        else if (marks > 31 && marks <= 40) return 4;
        else return 0;
    }

    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        int marks;
        int cp;
        int tcp=0;
        int totalCredit=12;
        System.out.println("Enter your marks:");
        for(int i=0; i<3; i++){
            marks = sc.nextInt();
            cp = getGradePoint(marks);
            tcp += 4*cp;
        };
        
        float CGPA = (float)tcp/totalCredit;
        System.out.println("CGPA:" + CGPA);

    }
}
