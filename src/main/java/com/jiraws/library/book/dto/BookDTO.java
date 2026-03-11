package com.jiraws.library.book.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

public class BookDTO {

    @Data
    @AllArgsConstructor
    @Builder
    public static class PostInput { // permet de mettre les arguments dans le Body et non dans le Header de la requête

        @NotNull @NotBlank
        String bookIsbn;

        @NotNull @NotBlank
        String bookName;

        @NotNull
        Integer bookPages;

        @NotNull
        Integer bookYear;

        String bookDescription;

    }

    @Data
    @AllArgsConstructor
    @Builder
    public static class PostOutput {

        String bookIsbn;
        Long bookId;
        String bookName;
        Integer bookPages;
        Integer bookYear;
        String bookDescription;
        
    }

}
