package com.entities;
import java.util.ArrayList;
import java.util.List;

public class Student {

    private int studentId ;
    private String studentName;
    private List<Book> booklist;

    public int getStudentId() {
        return studentId;
    }
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public List<Book> getBooklist() {
        return booklist;
    }
    public void setBooklist(List<Book> booklist) {
        this.booklist = booklist;
    }
    public Student(int studentId, String studentName, List<Book> booklist) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.booklist =  booklist;
    }
    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.booklist = new ArrayList<>();
    }

    public void addBook(Book book){
        booklist.add(book);
    }

    public void removeBook(Book book){
        booklist.remove(book);
    }
    @Override
    public String toString() {
        return "Student [studentId=" + studentId + ", studentName=" + studentName + ", booklist=" + booklist + "]";
    }  
    
    
    

}
