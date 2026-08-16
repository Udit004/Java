package Practicse_Question;



public class Student {

    static class student{
        private int studentId;
        private String name;
        private int age;
        private String course;
        private int marks;

        student(int studentId,String name,int age,String course,int marks){
            this.studentId = studentId;
            this.name = name;
            this.age = age;
            this.course = course;
            this.marks =  marks;
        }

        public void displayDetails() {
            System.out.println("studentId: " + studentId);
            System.out.println("student name: " + name);
            System.out.println("student age: " + age);
            System.out.println("student course: " + course);
            System.out.println("student marks:" + marks);
        }
    }

    public static void main(String[] args){
        student s1 = new student(1,"udit",21,"engineering",80);
        s1.displayDetails();
    }
}
