package com.dao;

import java.util.List;

import com.entities.Book;
import com.entities.Student;

public class StudentDao {
    List<Student> students;

    public StudentDao(List<Student> students) {
        this.students = students;
    }

    public Student addStudent(int id, String name) {
        Student newStudent = new Student(id, name);
        students.add(newStudent);
        return newStudent;
    }

    public Student getStudent(int id) {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                return student;
            }
        }
        return null;
    }

    public List<Student> getStudents(){
        return students;
    }

    public Student updateStudentDetails(int id , String name ){
        Student student=getStudent(id);
        if(student==null){
            return null;
        }
     student.setStudentName(name);      
      return student;        
    }

    public Student removeStudent(int id){
        Student student=getStudent(id);
        if(student==null){
            return null;
        }
        students.remove(student);
        return student;
    }

    public Student addBook(int id , Book book){
        Student student=getStudent(id);
        if(student==null){
            return null;
        }
        student.addBook(book);
        return student;
    }

    public Student removeBook(int id , Book book){
        Student student=getStudent(id);
        if(student==null){
            return null;
        }
        student.removeBook(book);
        return student;
    }

}
