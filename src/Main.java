import java.util.LinkedList;
import models.Student;
import service.StudentServise;
import service.Impl.StudentServiceImpl;

import java.time.LocalDate;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList1 = new LinkedList<>();
        linkedList1.add(1);
        linkedList1.add(2);
        linkedList1.add(3);
        linkedList1.add(4);
        linkedList1.add(5);
        linkedList1.add(6);
        linkedList1.add(7);
        linkedList1.add(8);
        linkedList1.add(9);
        System.out.println("first element: " + linkedList1.getFirst());
        System.out.println( "last element: " + linkedList1.getLast());
        System.out.println(linkedList1.contains(13));
        linkedList list2 = new LinkedList();
        System.out.println("arrays :" + list2.addAll(list2));
        System.out.println(list.contains(13));
//        // 4
//        LinkedList list2 = new LinkedList();
////        list2.add(11);
//        System.out.println("arrays : " + list2.addAll(list));
//
//        System.out.println(Arrays.toString(list2.toArray()));
//        // 5
//        System.out.println(list.equals(list2));
//        // 6
//        System.out.println(list.isEmpty());
//        // 7
//        list.add(2,55);
//        System.out.println(list);


        StudentService studentService = new StudentServiceImpl();
        studentService.addStudent(new Student(1L,"Aiana","a@gmail.com",
                LocalDate.of(2008,9,5),
                12.4,"java19"));
        studentService.addStudent(new Student(1L,"Urmat","a@gmail.com",
                LocalDate.of(2004,9,5),
                9.4,"java18"));
        studentService.addStudent(new Student(1L,"Saikal","a@gmail.com",
                LocalDate.of(2008,9,5),
                4.4,"java19"));
        studentService.addStudent(new Student(1L,"Aibike","a@gmail.com",
                LocalDate.of(2008,9,5),
                2.4,"java19"));
        studentService.addStudent(new Student(1L,"Ernis","a@gmail.com",
                LocalDate.of(2008,9,5),
                9.4,"java19"));
        studentService.addStudent(new Student(1L,"Anara","a@gmail.com",
                LocalDate.of(2008,9,5),
                111.4,"java19"));
        studentService.addStudent(new Student(1L,"Bektursun","a@gmail.com",
                LocalDate.of(2008,9,5),
                19.5,"java19"));

        System.out.println("---- sort by name -------");
        studentService.sortByName();
        System.out.println("------sort point --");
        studentService.sortByPoint();
        System.out.println("---------sort by group--------");
        studentService.sortByGroup();




    }
}





