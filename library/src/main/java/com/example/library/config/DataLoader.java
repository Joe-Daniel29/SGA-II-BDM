package com.example.library.config;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(AuthorRepository authorRepository, BookRepository bookRepository) {
        return args -> {
            // Populate 10 Authors
            for (int i = 1; i <= 10; i++) {
                Author author = new Author();
                author.setName("Author " + i);
                author.setBio("Bio of Author " + i);
                authorRepository.save(author);
            }

            // Populate 10 Books
            for (int i = 1; i <= 10; i++) {
                Book book = new Book();
                book.setTitle("Book " + i);
                book.setIsbn("ISBN-" + 1000 + i);
                
                // Assign each book to an author (just reusing author 1 to 10)
                Author author = authorRepository.findById((long) i).orElse(null);
                book.setAuthor(author);
                
                bookRepository.save(book);
            }
        };
    }
}
