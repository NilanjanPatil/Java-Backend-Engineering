package OOP;

class Student {

    int rollno;
    String name;
    int marks;
}

public class OOP_6 {
    public static void main(String[] args) {

        Student s1 = new Student();
        s1.rollno = 1;
        s1.name = "kiran";
        s1.marks = 95;

        Student s2 = new Student();
        s2.rollno = 2;
        s2.name = "Sahil";
        s2.marks = 90;

        Student s3 = new Student();
        s3.rollno = 3;
        s3.name = "Vijay";
        s3.marks = 85;

        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for (int i=0; i< students.length; i++)
        {
            System.out.println("Name:- " + students[i].name + " | " + "Roll No:- " + students[i].rollno + " | " + "Marks:- " + students[i].marks);
            System.out.println("-----------------------------------------");

        }
        System.out.println();
        System.out.println("----------||----------||----------||----------");
        System.out.println();


        // Enhanced For-Loop

        for(Student stud : students)
        {
            System.out.println("Name:- " + stud.name + " | " + "Roll No:- " + stud.rollno + " | " + "Marks:- " + stud.marks);
            System.out.println("-----------------------------------------");
        }

    }
}
