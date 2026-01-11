package org.example;

import net.datafaker.Faker;
import java.util.Objects;

public class Student {
    private String studentId;

    public Student(Faker faker) {
        this.studentId = faker.idNumber().valid();
    }
    public String getStudentId() {
        return studentId;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }


    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public String toString() {
        return "Student{studentId='" + studentId + "'}";
    }
}

