package com.mycompany.mavenproject1;
public class Mavenproject1 {
 public static void main(String[] args) {


        GPA_System system = new GPA_System();

        system.insert(new Student(1, "Ali", 3.5));
        system.insert(new Student(2, "Sara", 1.8));
        system.insert(new Student(3, "Omar", 2.9));
        system.insert(new Student(4, "Mona", 3.9));
        system.insert(new Student(5, "Khaled", 1.5));
        system.insert(new Student(6, "Hana", 3.2));
        system.insert(new Student(7, "Youssef", 2.1));
        system.insert(new Student(8, "Nour", 3.7));
        system.insert(new Student(9, "Tarek", 2.4));
        system.insert(new Student(10, "Mai", 1.9));
        system.insert(new Student(11, "Ziad", 3.0));

        system.top10();
        system.top5ByID();
        system.lowGPA();
        system.remove(2);
                system.remove(5);   

        system.finalReport();

  System.out.println("Search ID 4: " + system.search(4).name);
  System.out.println("Size: " + system.size());

 }
}
