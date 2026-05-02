package com.example.library.service;

import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class LibraryServiceTest {

    @Mock
    private AuthorRepository authorRepository;

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private LibraryService libraryService;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testGetAllBooksWithAuthors() {
        Book book1 = new Book();
        book1.setTitle("Book 1");
        Book book2 = new Book();
        book2.setTitle("Book 2");

        when(bookRepository.findAllBooksWithAuthors()).thenReturn(Arrays.asList(book1, book2));

        List<Book> result = libraryService.getAllBooksWithAuthors();
        assertThat(result).hasSize(2);
        verify(bookRepository, times(1)).findAllBooksWithAuthors();
    }

    @Test
    public void testSaveBook() {
        Author author = new Author();
        author.setId(1L);
        author.setName("Author 1");

        Book book = new Book();
        book.setTitle("New Book");

        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));

        libraryService.saveBook(book, 1L);

        assertThat(book.getAuthor()).isEqualTo(author);
        verify(bookRepository, times(1)).save(book);
    }
}
