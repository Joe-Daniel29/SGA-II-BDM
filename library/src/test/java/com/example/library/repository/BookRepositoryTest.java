package com.example.library.repository;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    public void testFindAllBooksWithAuthors() {
        Author author = new Author();
        author.setName("Test Author");
        authorRepository.save(author);

        Book book = new Book();
        book.setTitle("Test Book");
        book.setIsbn("12345");
        book.setAuthor(author);
        bookRepository.save(book);

        List<Book> books = bookRepository.findAllBooksWithAuthors();
        
        assertThat(books).isNotEmpty();
        boolean foundTestAuthor = books.stream().anyMatch(b -> "Test Author".equals(b.getAuthor().getName()));
        assertThat(foundTestAuthor).isTrue();
    }
}
