package com.dao;

import java.util.List;

import com.entities.Book;

public class BookDao {

    private List<Book> books;

    public BookDao(List<Book> books) {
        this.books = books;
    }

    public Book addBook(int bookId, String bookName, String author) {
        Book newBook = new Book(bookId, bookName, author);
        books.add(newBook);
        return newBook;
    }

    public Book getBook(int id) {
        for (Book book : books) {
            if (book.getBookId() == id) {
                return book;
            }
        }
        return null;
    }

    public List<Book> getBooks(){
        return books;
    }

    public Book updateBook(int id, String bookName, String author){
        Book book=getBook(id);
        if(book==null){
            return null;
        }

        book.setBookName(bookName);
        book.setAuthor(author);
        return book;
    }

    public Book removeBook(int id){
        Book book =getBook(id);
        if(book==null){
            return null;
        }
       books.remove(book);
       return book;
    }

    
    

}
