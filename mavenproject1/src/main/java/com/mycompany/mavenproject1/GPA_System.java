package com.mycompany.mavenproject1;

import java.util.*;

public class GPA_System {

    TreeSet<Student> gpaTree = new TreeSet<>(new GPAComparator());
    HashMap<Integer, Student> map = new HashMap<>();

    void insert(Student s) {
        if (map.containsKey(s.studentID)) return;
        map.put(s.studentID, s);
        gpaTree.add(s);
    }

    Student search(int id) {
        return map.get(id);
    }

    void remove(int id) {
    if (!map.containsKey(id)) {
        System.out.println("Student not found");
        return;
    }

    Student s = map.get(id);
    map.remove(id);
    gpaTree.remove(s);
    System.out.println("Student removed successfully : "+"ID: " + s.studentID + " | Name: " + s.name + " | GPA: " + s.gpa);
}

    int size() {
        return map.size();
    }

    void top10() {
        Iterator<Student> it = gpaTree.descendingIterator();
        int count = 0;

        System.out.println("=========== TOP 10 STUDENTS (BY GPA) ===========");
        System.out.printf("%-10s %-15s %-5s\n", "ID", "Name", "GPA");
        System.out.println("-----------------------------------------------");

        while (it.hasNext() && count < 10) {
            Student s = it.next();
            System.out.printf("%-10d %-15s %-5.2f\n", s.studentID, s.name, s.gpa);
            count++;
        }

        System.out.println("===============================================\n");
    }

    void top5ByID() {
        ArrayList<Student> list = new ArrayList<>();
        Iterator<Student> it = gpaTree.descendingIterator();

        int count = 0;
        while (it.hasNext() && count < 5) {
            list.add(it.next());
            count++;
        }

        list.sort((a, b) -> Integer.compare(b.studentID, a.studentID));

        System.out.println("=========== TOP 5 STUDENTS (BY ID) ===========");
        System.out.printf("%-10s %-15s %-5s\n", "ID", "Name", "GPA");
        System.out.println("---------------------------------------------");

        for (Student s : list) {
            System.out.printf("%-10d %-15s %-5.2f\n", s.studentID, s.name, s.gpa);
        }

        System.out.println("=============================================\n");
    }

    void lowGPA() {
        System.out.println("=========== STUDENTS WITH GPA < 2 ===========");
        System.out.printf("%-10s %-15s %-5s\n", "ID", "Name", "GPA");
        System.out.println("--------------------------------------------");

        for (Student s : gpaTree) {
            if (s.gpa < 2)
                System.out.printf("%-10d %-15s %-5.2f\n", s.studentID, s.name, s.gpa);
            else
                break;
        }

        System.out.println("============================================\n");
    }

    void finalReport() {
        System.out.println("\n================ FINAL RESULT ================");
        System.out.printf("%-10s %-15s %-5s\n", "ID", "Name", "GPA");
        System.out.println("--------------------------------------------");

        for (Student s : gpaTree.descendingSet()) {
            System.out.printf("%-10d %-15s %-5.2f\n",
                    s.studentID, s.name, s.gpa);
        }

        System.out.println("============================================\n");
    }
}