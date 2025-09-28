package TASK__5;

import java.util.*;
import java.io.*;

public class StudentManagementSystem {
 private ArrayList<Student> students;
 private Scanner scanner;
 private static final String FILE_NAME = "students.txt";
 
 public StudentManagementSystem() {
     students = new ArrayList<>();
     scanner = new Scanner(System.in);
     loadStudentsFromFile();
 }
 
 public void addStudent() {
     System.out.print("Enter student name: ");
     String name = scanner.nextLine();
     
     System.out.print("Enter roll number: ");
     String rollNumber = scanner.nextLine();
     
     // Check if roll number already exists
     if (findStudentByRollNumber(rollNumber) != null) {
         System.out.println("❌ Student with this roll number already exists!");
         return;
     }
     
     System.out.print("Enter grade: ");
     String grade = scanner.nextLine();
     
     System.out.print("Enter age: ");
     int age = scanner.nextInt();
     scanner.nextLine(); 
     
     Student student = new Student(name, rollNumber, grade, age);
     students.add(student);
     saveStudentsToFile();
     System.out.println("✅ Student added successfully!");
 }
 
 public void removeStudent() {
     System.out.print("Enter roll number to remove: ");
     String rollNumber = scanner.nextLine();
     
     Student student = findStudentByRollNumber(rollNumber);
     if (student != null) {
         students.remove(student);
         saveStudentsToFile();
         System.out.println("✅ Student removed successfully!");
     } else {
         System.out.println("❌ Student not found!");
     }
 }
 
 public void searchStudent() {
     System.out.print("Enter roll number to search: ");
     String rollNumber = scanner.nextLine();
     
     Student student = findStudentByRollNumber(rollNumber);
     if (student != null) {
         System.out.println("Student found: " + student);
     } else {
         System.out.println("❌ Student not found!");
     }
 }
 
 public void displayAllStudents() {
     if (students.isEmpty()) {
         System.out.println("No students in the system.");
         return;
     }
     
     System.out.println("\n=== All Students ===");
     for (Student student : students) {
         System.out.println(student);
     }
     System.out.println("Total students: " + students.size());
 }
 
 public void editStudent() {
     System.out.print("Enter roll number to edit: ");
     String rollNumber = scanner.nextLine();
     
     Student student = findStudentByRollNumber(rollNumber);
     if (student != null) {
         System.out.println("Current details: " + student);
         
         System.out.print("Enter new name (current: " + student.getName() + "): ");
         String name = scanner.nextLine();
         if (!name.isEmpty()) student.setName(name);
         
         System.out.print("Enter new grade (current: " + student.getGrade() + "): ");
         String grade = scanner.nextLine();
         if (!grade.isEmpty()) student.setGrade(grade);
         
         System.out.print("Enter new age (current: " + student.getAge() + "): ");
         String ageInput = scanner.nextLine();
         if (!ageInput.isEmpty()) {
             try {
                 student.setAge(Integer.parseInt(ageInput));
             } catch (NumberFormatException e) {
                 System.out.println("Invalid age format!");
             }
         }
         
         saveStudentsToFile();
         System.out.println("✅ Student updated successfully!");
     } else {
         System.out.println("❌ Student not found!");
     }
 }
 
 private Student findStudentByRollNumber(String rollNumber) {
     for (Student student : students) {
         if (student.getRollNumber().equals(rollNumber)) {
             return student;
         }
     }
     return null;
 }
 
 private void saveStudentsToFile() {
     try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
         for (Student student : students) {
             writer.println(student.getName() + "," + student.getRollNumber() + 
                           "," + student.getGrade() + "," + student.getAge());
         }
     } catch (IOException e) {
         System.out.println("Error saving students to file: " + e.getMessage());
     }
 }
 
 private void loadStudentsFromFile() {
     File file = new File(FILE_NAME);
     if (!file.exists()) return;
     
     try (Scanner fileScanner = new Scanner(file)) {
         while (fileScanner.hasNextLine()) {
             String[] data = fileScanner.nextLine().split(",");
             if (data.length == 4) {
                 students.add(new Student(data[0], data[1], data[2], Integer.parseInt(data[3])));
             }
         }
     } catch (IOException e) {
         System.out.println("Error loading students from file: " + e.getMessage());
     }
 }
 
 public void showMenu() {
     System.out.println("\n=== Student Management System ===");
     System.out.println("1. Add Student");
     System.out.println("2. Remove Student");
     System.out.println("3. Search Student");
     System.out.println("4. Display All Students");
     System.out.println("5. Edit Student");
     System.out.println("6. Exit");
 }
 
 public void start() {
     System.out.println("Welcome to Student Management System!");
     
     while (true) {
         showMenu();
         System.out.print("Choose an option (1-6): ");
         String choice = scanner.nextLine();
         
         switch (choice) {
             case "1": addStudent(); break;
             case "2": removeStudent(); break;
             case "3": searchStudent(); break;
             case "4": displayAllStudents(); break;
             case "5": editStudent(); break;
             case "6": 
                 System.out.println("Thank you for using Student Management System!");
                 scanner.close();
                 return;
             default: System.out.println("Invalid option! Please try again.");
         }
     }
 }
 
 public static void main(String[] args) {
     StudentManagementSystem system = new StudentManagementSystem();
     system.start();
 }
}