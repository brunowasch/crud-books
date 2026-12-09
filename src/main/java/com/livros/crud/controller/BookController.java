package com.livros.crud.controller;

import java.net.URI;
import java.util.List;

import com.livros.crud.dto.req.BookDTOReq;
import com.livros.crud.dto.req.BookPatchDTOReq;
import com.livros.crud.dto.res.BookDTORes;
import com.livros.crud.model.BookModel;
import com.livros.crud.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/books") // Permite que os métodos  http (GET, POST, PATCH, DELETE) respondam a uma única URI
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookDTORes>> findAllBooks() {
        List<BookDTORes> list = bookService.findAllBooks();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDTORes> findById(@PathVariable("id") Long id) {
        BookDTORes BookDTORes = this.bookService.findById(id);

        return ResponseEntity.ok(BookDTORes);
    }

    @PostMapping
    public ResponseEntity<BookDTORes> create(@RequestBody BookDTOReq bookDTOReq, UriComponentsBuilder uriComponentsBuilder) {
        BookDTORes newBook = this.bookService.create(bookDTOReq);
        URI uri = uriComponentsBuilder.path("/books/{id}").buildAndExpand(newBook.id()).toUri();
        return ResponseEntity.created(uri).body(newBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTORes> update(@PathVariable Long id, @RequestBody BookDTOReq bookDTOReq) {
        BookDTORes bookModel1 = this.bookService.update(id, bookDTOReq);
        return ResponseEntity.ok(bookModel1);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BookDTORes> patch(@PathVariable("id") Long id, @RequestBody BookPatchDTOReq bookPatchDTOReq) {
        BookDTORes bookModel = this.bookService.patch(id, bookPatchDTOReq);

        return ResponseEntity.ok(bookModel);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable("id") Long id) {
            this.bookService.delete(id);
            return ResponseEntity.noContent().build();
    }
}
