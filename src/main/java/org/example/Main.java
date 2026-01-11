package org.example;

import net.datafaker.Faker;

public class Main {
    public static void main(String[] args) {

        Faker faker = new Faker();

        Student s1 = new Student(faker);
        Student s2 = new Student(faker);

        System.out.println(s1);
        System.out.println(s2);

        System.out.println("s1 equals s2? " + s1.equals(s2));


        Student s3 = s1;
        System.out.println("s1 equals s3? " + s1.equals(s3));
    }
}
