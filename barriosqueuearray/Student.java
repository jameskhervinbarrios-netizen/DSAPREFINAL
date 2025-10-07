/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package barriosqueuearray;

/**
 *
 * @author User
 */
public class Student {
    String id;
    String name;
    String program;

        public Student(String id, String name, String program) {
        this.id = id;
        this.name = name;
        this.program = program;
    }
    
    public void displayInfo() {
        System.out.println("Student ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Program: " + program);
        System.out.println("---------------------------");
  }
     
    public static void main(String[] args) {
      
        Student student1 = new Student("S001", "Alice", "Computer Science");
        Student student2 = new Student("S002", "Bob", "Mechanical Engineering");

       
        student1.displayInfo();
        student2.displayInfo();
    }    
}
