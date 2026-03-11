package com.jiraws.library.book.service;
import java.time.Year;

import org.springframework.stereotype.Service;

import com.jiraws.library.book.model.BookEntity;
import com.jiraws.library.book.model.exception.BookCreationException;
import com.jiraws.library.book.persistence.BookRepository;

import io.micrometer.common.util.StringUtils;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    
    public BookEntity createBook(String isbn, String bookName, Integer bookPages, Integer year, String description) throws BookCreationException {

        if(isbn == null || StringUtils.isBlank(isbn)) {
            //return "Le bookName ne peut pas être nulle ou vide";
            throw new BookCreationException("L'ISBN du livre ne peut pas être null (ou vide)");
        }

        if(!BookService.isValidIsbn13(isbn)) {
            throw new BookCreationException("L'ISBN du livre doit être valide'"); 
        }

        if(bookName == null || bookPages <= 0){
            throw new BookCreationException("Le nombre de pages ne peut pas être <= 0");
        }

        if(bookPages == null || bookPages <= 0){
            throw new BookCreationException("Le nombre de pages de peut pas être <= 0");
        }

        if(year == null || year > Year.now().getValue()){
            throw new BookCreationException("L'année de parution ne peut pas être postérieure à l'année actuelle");
        }

        BookEntity existingBook = bookRepository.findByIsbn(isbn);
        //BookEntity existingBook = bookRepository.findByNameAndPages(bookName, bookPages);

        if (existingBook != null) {
            throw new BookCreationException("Le livre existe déjà !");
        }

        BookEntity newBook = BookEntity.builder()
                                        .isbn(isbn)
                                        .name(bookName)
                                        .pages(bookPages)
                                        .year(year)
                                        .description(description)
                                        .build();

        bookRepository.save(newBook);

        return newBook;

    }

    // ISBN-13 : 979-8340050069

    public static void main(String[] args) {
        System.out.println(isValidIsbn13("979-8340050069"));
    }

    public static boolean isValidIsbn13(String rawIsbn) {

        if(rawIsbn == null) {
            return false;
        }

        // 1. Nettoyage : on enlève esapces et tirets
        String isbn = rawIsbn.replaceAll("[\\s-]+", "");

        // 2. Vérifier la longueur et que tout est bien numérique
        if (!isbn.matches("\\d{13}")) {
            return false;
        }

        return true;

        // TODO : Uncomment this mandatory part of verification

        // // 3. Calcul du check digit
        // int sum = 0;
        // for (int i = 0; i < 12; i++) {
        //     int digit = isbn.charAt(i) - '0';

        //     // positions paires/impaires en base 0
        //     if (i % 2 == 0) {
        //         // poids 1 pour d1, d3, d5 ... => i = 0,2,4...
        //         sum += digit;
        //     } else {
        //         // poids 3 pour d2, d4, d6 ... => i = 1,3,5...
        //         sum += 3 * digit;
        //     }
        // }

        // int modulo = sum % 10;
        // int expectedCheckDigit = (10 - modulo) % 10;

        // int actualCheckDigit = isbn.charAt(12) - '0';

        // return expectedCheckDigit == actualCheckDigit;

    }

}
