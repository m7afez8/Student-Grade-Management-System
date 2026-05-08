package com.mycompany.mavenproject1;
import java.util.Comparator;
 class GPAComparator implements Comparator<Student> {
    public int compare(Student a, Student b) {
        if (a.gpa != b.gpa)
            return Double.compare(a.gpa, b.gpa);
        return Integer.compare(a.studentID, b.studentID);
    }

}


