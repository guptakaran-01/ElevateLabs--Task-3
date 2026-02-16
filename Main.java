package com;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.dao.BookDao;
import com.dao.StudentDao;
import com.entities.Book;
import com.entities.Student;

public class Main {


    public static void main(String[] args) {

        //Hardcoding some students for testing 
        Student s1= new Student(10, "Mohit");
        Student s2= new Student(11, "Perisha");
        

        //Hardcoding some Books for testing 
        Book b1=new Book(101, "Java", "James Gosling");
        Book b2=new Book(102,"Python","Guido Russom");

        List<Student> studentlist=new ArrayList<>();
        studentlist.add(s1);
        studentlist.add(s2);

        List<Book> booklist=new ArrayList<>();
        booklist.add(b1);
        booklist.add(b2);


        StudentDao studentDao=new StudentDao(studentlist);
        BookDao bookDao=new BookDao(booklist);

        Library library=new Library(studentDao, bookDao);

        Scanner sc=new Scanner(System.in);

    
        while(true){
            System.out.println("\n1. Add Book");
            System.out.println("2. Get Books");
            System.out.println("3. Add Student");
            System.out.println("4. get Students");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Show all library data");
            System.out.println("8. Exit");

            int choice =sc.nextInt();

            switch (choice) {
                case 1:
                   System.out.println("Enter Book details ");
                   int bookid=sc.nextInt();
                   String bookName=sc.next();
                   String author=sc.next();
                   Book b=bookDao.addBook(bookid, bookName, author);
                   System.out.println("Added successfully " + b);
                    break;
                    case 2:
                       List<Book>bookl= bookDao.getBooks();
                       for(Book book:bookl){
                        System.out.println(book);
                       }
                    
                    break;
                    case 3:
                        System.out.println("Enter Student details ");
                   int studentid=sc.nextInt();
                   String studentName=sc.next();
                   Student s= studentDao.addStudent(studentid, studentName);
                   System.out.println("Added successfully " +s);                    
                    break;
                    case 4:
                        List<Student> students=studentDao.getStudents();
                        for(Student student : students){
                            System.out.println(student);
                        }

                    
                    break;
                    case 5:

                    System.out.println("Enter student Id and book Id");
                    int studentId=sc.nextInt();
                    int bookId=sc.nextInt();
                    library.IssueBook(studentId, bookId);
                    
                    break;
                    case 6:
                    System.out.println("Enter student Id and book Id");
                    int sid=sc.nextInt();
                    int bid=sc.nextInt();
                    library.ReturnBook(sid, bid);                    
                    break;
                    case 7:
                       library.listAllMapping();
                    
                    break;

                    case 8:
                        System.exit(0);
                    
                    break;
            
                default:
                    System.out.println("Enter Valid Choice");
                    break;
            }
        }
        

        


    }
}
