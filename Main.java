import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
//import java.util.ArrayList;
//import java.util.Scanner;
import java.util.*;

class Person{
    private final String name;

    Person(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void display(){
        System.out.println("Name: " + name);
    }
}


class Student extends Person{

    private final int roll;
    private int marks;

    Student(String name,int roll,int marks){
        super(name);
        this.roll= roll;
        this.marks = marks;
    }

    public int getRoll(){
        return roll;
    }

    public int getMarks(){
        return marks;
    }

    void setMarks(int marks){
        this.marks = marks;
    }

    boolean isPassed(){
            return marks >= 40;
    }

    String getGrade(){

        if(marks >= 90) {
            return "A+";
        }
        else if(marks >= 80) {
            return "A";
        }
        else if(marks >= 70) {
            return "B";
        }
        else if(marks >= 60) {
            return "C";
        }
        else if(marks >= 40) {
            return "D";
        }
        else {
            return "F";
        }
    }
    @Override
    public void display(){
        System.out.println("------------------------------");
        System.out.println("Name of Student: "+getName());
        System.out.println("Roll No: "+getRoll());
        System.out.println("Marks Obtained out of 100: "+getMarks());
        System.out.println("Status: "+(isPassed() ? "Passed":"Failed"));
        System.out.println("Grade: "+getGrade());
        System.out.println("------------------------------");
    }
}

public class Main {

    static void saveToFile(ArrayList<Student> students){
        try{
            BufferedWriter writer = new BufferedWriter(new FileWriter("students.txt"));

            for(Student s : students){
                writer.write(s.getName() + "," + s.getRoll() + "," + s.getMarks());
                writer.newLine();
            }

            writer.close();
        }
        catch(IOException e){
            System.out.println("Error saving file!");
        }
    }

    static void loadFromFile(ArrayList<Student> students){
        try{
            BufferedReader reader = new BufferedReader(new FileReader("students.txt"));

            String line;

            while((line = reader.readLine()) != null){
                String[] parts = line.split(",");

                String name = parts[0];
                int roll = Integer.parseInt(parts[1]);
                int marks = Integer.parseInt(parts[2]);

                students.add(new Student(name, roll, marks));
            }

            reader.close();
        }
        catch(IOException e){
            System.out.println("No previous data found.");
        }
    }

    static void addStudent(ArrayList<Student> students,Scanner sc){
        System.out.print("Enter Name: ");
        sc.nextLine();
        String name = sc.nextLine();

        System.out.print("Enter Roll: ");
        int roll = sc.nextInt();

        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        if(marks < 0 || marks > 100){
            System.out.println("Invalid Marks!");
            return;
        }

        boolean exists = false;

        for(Student s: students){
            if(s.getRoll() == roll){
                exists = true;
                break;
            }
        }

        if(exists){
            System.out.println("Roll already exists.");
        }else{
            students.add(new Student(name, roll, marks));
            System.out.println("Student Added!");
        }
    }

    static void viewStudents(ArrayList<Student> students){
        if(students.isEmpty()){
            System.out.println("No Student is added yet!");
        }
        else{
            for(int i = 0; i < students.size() - 1; i++){
                for(int j = i + 1; j < students.size(); j++){
                    if(students.get(i).getMarks() < students.get(j).getMarks()){
                        Student temp = students.get(i);
                        students.set(i, students.get(j));
                        students.set(j, temp);
                    }
                }
            }
            for(Student s: students){
                s.display();
                System.out.println();
            }
        }
    }

    static void deleteStudent(ArrayList<Student> students,Scanner sc){
        System.out.print("Enter Roll No: ");
        int rollToDelete = sc.nextInt();

        Student s = findStudentByRoll(students,rollToDelete);

        if(s!= null){
            students.remove(s);
            System.out.println("Student removed successfully!");
        }else{
            System.out.println("Student not found!");
        }
    }

    static void updateMarks(ArrayList<Student>students,Scanner sc){
        System.out.print("Enter Roll No: ");
        int rollToUpdateMarks = sc.nextInt();

        Student s = findStudentByRoll(students,rollToUpdateMarks);

        if(s!= null){
            System.out.print("Enter new marks: ");
            int newMarks = sc.nextInt();
            if(newMarks<0 || newMarks>100 ){
                System.out.println("Invalid Marks!");
                return;
            }
            s.setMarks(newMarks);
            System.out.println("Marks Updated Successfully!");
        }else{
            System.out.println("Student not found!");
        }
    }

    static void searchStudent(ArrayList<Student>students,Scanner sc){
        System.out.print("Enter Roll Number: ");
        int rollToFind = sc.nextInt();

        Student s = findStudentByRoll(students,rollToFind);

        if(s!= null){
            s.display();
        }else{
            System.out.println("Student not found!");
        }
    }

    static void showAverageMarks(ArrayList<Student>students){
        if(students.isEmpty()) {
            System.out.println("No student is added yet!");
        }
        else{
            int sum = 0;
            for (Student s : students) {
                sum += s.getMarks();
            }
            double avg =(double) sum / students.size();
            System.out.println("Average Marks is: "+avg);
        }
    }

    static void showTotalStudents(ArrayList<Student>students){
        if (students.isEmpty()) {
            System.out.println("No Student is added yet!");
        } else {
            System.out.println("Total Students Enrolled: " + students.size());
        }
    }

    static Student findStudentByRoll(ArrayList<Student>students,int rollToFind){
        for(Student s: students){
            if(s.getRoll() == rollToFind){
                return s;
            }
        }
        return null;
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        ArrayList<Student> students = new ArrayList<>();
        loadFromFile(students);

        while(true){
            System.out.println("\n--- Student Management System ---");
            System.out.println(" ");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Delete Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Search Student");
            System.out.println("6. Show Average Marks");
            System.out.println("7. Show Total Students");
            System.out.println("8. Exit");
            System.out.println(" ");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            System.out.println(" ");

            if(choice == 1){
                addStudent(students, sc);
            }

            else if(choice == 2){
                viewStudents(students);
            }

            else if(choice == 3){
                deleteStudent(students,sc);
            }

            else if(choice == 4){
                updateMarks(students,sc);
            }

            else if(choice == 5){
                searchStudent(students,sc);
            }

            else if(choice == 6) {
                showAverageMarks(students);
            }

            else if(choice == 7) {
                showTotalStudents(students);
            }

            else if(choice == 8){
                saveToFile(students);
                System.out.println("Exiting...");
                break;
            }
            else{
                System.out.println("Invalid choice");
            }
        }
    }
}
