package com.mx.book.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.book.Entity.Book;
import com.mx.book.Service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping(path = "/Book")
@CrossOrigin
public class BookController {

    private final BookService service;

    public BookController(BookService service){
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        if(service.read().isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No se encontraron libros");
        }
            return ResponseEntity.status(HttpStatus.FOUND).body(service.read());
    }
    
    @GetMapping("/{idBook}")
    public ResponseEntity<?> buscar(@PathVariable Integer idBook) {
        try {
            Book book = service.findId(idBook);
            return ResponseEntity.ok(book);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error de dato: " +e.getMessage());
        }
    }
    
}
