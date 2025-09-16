package service.Impl;

import models.Student;
import service.StudentServise;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static javax.swing.text.html.HTML.Attribute.N;
import static models.Student.comparator;


public class SudentServiceImpl implements StudentServise {
    private List<Student> studentList = new ArrayList<>();


    @Override
    public void addStudent(Student newStudent) {
        studentList.add(newStudent);
        System.out.println(" susses !");
    }

    @Override
    public void sortByName() {
        System.out.println(" ---- Sort ------ ");
        studentList.sort(Student.comparator);

        for (Student student : studentList) {
            System.out.println(student);
        }

    }

    @Override
    public void sortByPoint() {
        studentList.sort(comparatorPoint);
        for (Student student : studentList) {
            System.out.println(student);
        }
    }

    public static Comparator<Student> comparatorPoint = new Comparator<Student>() {
        @Override
        public int compare(Student o1, Student o2) {
            return o1.getPoint().compareTo(o2.getPoint());
        }
    }

    @Override
    public void sortByGroup(String name) {
        System.out.println(" ---- Sort ------ ");
        studentList.sort(comparatorGrop);
        for (Student student : studentList) {
            System.out.println(student);
        }
    }

    public static Comparator<Student> comparatorGrop = new Comparator<Student>() {
        @Override
        public int compare(Student o1, Student o2) {
            return o1.getGroup().compareTo(o2.getGroup());
        }
    };



