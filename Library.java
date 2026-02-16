package com;

import java.util.HashMap;

import com.dao.BookDao;
import com.dao.StudentDao;
import com.entities.Book;
import com.entities.Student;

public class Library {
   private StudentDao studentDao;
   private BookDao bookDao;
   private HashMap<Student,Book> maping;

    public Library(StudentDao studentDao, BookDao bookDao) {
    this.studentDao = studentDao;
    this.bookDao = bookDao;
    this.maping=new HashMap<>();
}

    public void IssueBook(int studentId , int bookId){
        Student student=studentDao.getStudent(studentId);
        Book book=bookDao.getBook(bookId);
        if(student==null || book==null){
            System.out.println("Invalid Student or Book Id");
        }else{
            studentDao.addBook(studentId, book);
            maping.put(student, book);
            System.out.println(student);

        }

    }

    public void ReturnBook(int studentId , int bookId){
         Student student=studentDao.getStudent(studentId);
        Book book=bookDao.getBook(bookId);
        if(student==null || book==null){
            System.out.println("Invalid Student or Book Id");
        }else{
            studentDao.removeBook(studentId, book);
            System.out.println(student);
        }
    }
    
    
    public void listAllMapping(){
           maping.forEach((key, value) ->
        System.out.println(key + " " + value)
    );
    }
   

   


}
