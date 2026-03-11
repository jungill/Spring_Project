package com.jiraws.library.book.controllers;

import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jiraws.library.book.dto.BookDTO;
import com.jiraws.library.book.dto.BookDTO.PostOutput;
import com.jiraws.library.book.model.BookEntity;
import com.jiraws.library.book.model.exception.BookCreationException;
import com.jiraws.library.book.service.BookService;

import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/book")
public class BookRestController {

    private final BookService bookService;

    public BookRestController(BookService bookService) {
        this.bookService = bookService;
    }
    
    @GetMapping
    public String get(@RequestParam String bookName, @RequestParam Integer bookPages) {

        // String response = bookService.createBook(bookName, bookPages);

        return "ok GET";
        
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookDTO.PostOutput post(@Valid @RequestBody BookDTO.PostInput input) throws BookCreationException {

        BookEntity newBook = bookService.createBook(input.getBookIsbn(), input.getBookName(), input.getBookPages(), input.getBookYear(), input.getBookDescription());

        return BookDTO.PostOutput.builder()
                                    .bookId(newBook.getId())
                                    .bookIsbn(newBook.getIsbn())
                                    .bookDescription(newBook.getDescription())
                                    .bookYear(newBook.getYear())
                                    .bookName(newBook.getName())
                                    .bookPages(newBook.getPages())
                                    .build();

    }

}
