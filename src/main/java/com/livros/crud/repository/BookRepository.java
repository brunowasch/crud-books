package com.livros.crud.repository;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import com.livros.crud.model.BookModel;
import org.apache.coyote.BadRequestException;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.MethodArgumentNotValidException;

@Repository
public class BookRepository {
    private List<BookModel> bookInit = Arrays.asList(new BookModel(1L,"First book", 2024),
            new BookModel(2L,"Second book", 2025),
            new BookModel(3L,"Third book", 2026));

    private List<BookModel> books = new ArrayList<>(bookInit);

    public List<BookModel> findAllBooks() {
        return books;
    }

    public BookModel findById(Long id) {
        try {
            return books.stream().filter(book -> book.getId().equals(id)).findFirst().orElseThrow(() -> new ClassNotFoundException("Book not found"));
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public BookModel create(BookModel bookModel) {
        if (bookModel.getTitle() == null || bookModel.getPublicationYear() == null ||  bookModel.getTitle().isBlank() || bookModel.getPublicationYear() < 0)
            try {
                throw new BadRequestException("Bad request");
            } catch (BadRequestException e) {
                throw new RuntimeException(e);
            }
        bookModel.setId(books.size() + 1l);
        books.add(bookModel);
        return bookModel;
    }

    public BookModel update(BookModel bookModel) {
        BookModel oldBookModel = this.findById(bookModel.getId());
        books.remove(oldBookModel);
        bookModel.setUpdatedAt(LocalDateTime.now());
        books.add(bookModel);
        return bookModel;
    }

    public BookModel patch(Long id, String title, Integer publicationYear) {
        BookModel bookModel = this.findById(id);
        if (title != null)
            bookModel.setTitle(title);

        if (publicationYear != null)
            bookModel.setPublicationYear(publicationYear);

        bookModel.setUpdatedAt(LocalDateTime.now());

        return bookModel;
    }

    public void delete(Long id) {
        BookModel bookModel = this.findById(id);
        books.remove(bookModel);
    }
}
