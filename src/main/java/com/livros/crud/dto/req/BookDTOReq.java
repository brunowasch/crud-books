package com.livros.crud.dto.req;

import com.livros.crud.model.BookModel;

public record BookDTOReq(String title, Integer publicationYear) {
    public BookModel dtoToModel() {
        return new BookModel(this.title, this.publicationYear);
    }

    public BookModel dtoToModel(Long id) {
        return new BookModel(id, this.title, this.publicationYear);
    }
}
