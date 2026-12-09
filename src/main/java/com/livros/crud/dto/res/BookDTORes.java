package com.livros.crud.dto.res;

import com.livros.crud.model.BookModel;

public record BookDTORes(Long id, String title, Integer publicationYear) {
    public static BookDTORes modelToDTO(BookModel bookModel) {
        return new BookDTORes(bookModel.getId(), bookModel.getTitle(), bookModel.getPublicationYear());
    }
}
