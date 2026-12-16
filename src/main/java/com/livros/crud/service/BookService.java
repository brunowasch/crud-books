package com.livros.crud.service;

import java.awt.print.Book;
import java.util.List;

import com.livros.crud.dto.req.BookDTOReq;
import com.livros.crud.dto.req.BookPatchDTOReq;
import com.livros.crud.dto.res.BookDTORes;
import com.livros.crud.model.BookModel;
import com.livros.crud.repository.BookRepository;
import com.livros.crud.repository.BookRepositoryLocal;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    // private BookRepositoryLocal bookRepositoryLocal;

    @Autowired
    private BookRepository bookRepository;

    public List<BookDTORes> findAllBooks() {
        List<BookModel> list = this.bookRepository.findAll();
        list.forEach(System.out::println);
        return list.stream().map(BookDTORes::modelToDTO).toList();
    }

    public BookDTORes findById(Long id) {
        BookModel bookModel = findByIdEntity(id);
        System.out.println(bookModel);
        return BookDTORes.modelToDTO(bookModel);
    }

    public BookDTORes create(BookDTOReq bookDTOReq) {
        // BookModel bookModelRes = this.bookRepositoryLocal.create(bookDTOReq.dtoToModel());
        BookModel bookModelRes = this.bookRepository.save(bookDTOReq.dtoToModel());
        System.out.println(bookModelRes);
        return BookDTORes.modelToDTO(bookModelRes);
    }

    public BookDTORes update(Long id, BookDTOReq bookDTOReq) {
        BookModel bookModelRes = this.bookRepository.save(bookDTOReq.dtoToModel(id));
        System.out.println(bookModelRes);
        return BookDTORes.modelToDTO(bookModelRes);
    }

    public BookDTORes patch(Long id, BookPatchDTOReq bookPatchDTOReq) {
        BookModel bookmodel = findByIdEntity(id);

        if (bookPatchDTOReq.title() != null)
            bookmodel.setTitle(bookPatchDTOReq.title());

        if (bookPatchDTOReq.publicationYear() != null)
            bookmodel.setPublicationYear(bookPatchDTOReq.publicationYear());

        BookModel bookModelRes = this.bookRepository.save(bookmodel);

        return BookDTORes.modelToDTO(bookModelRes);
    }

    public void delete(Long id) {
        BookModel bookModel = findByIdEntity(id);
        this.bookRepository.delete(bookModel);
    }

    private BookModel findByIdEntity(Long id) {
        return this.bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found"));
    }
}
