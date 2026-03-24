package com.mx.book.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.mx.book.Entity.Book;

@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();

    public BookService (){
        books.add(new Book(1,"El principito", "Antoine de Saint-Exupéry", 15.5));
        books.add(new Book(2,"Cien años de soledad", "Gabriel García Márquez", 25.0));
    }

    public List<Book> read(){
        return books;  
    }

    public Book findId(Integer idBook){
        for(Book book: books){
            if(book.getIdBook().equals(idBook)){
                return book;
            }
        }
        throw new IllegalArgumentException("Libro no encontrado por el ID: "+idBook);
    }
}
