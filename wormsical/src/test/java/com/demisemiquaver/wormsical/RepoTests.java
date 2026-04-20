package com.demisemiquaver.wormsical;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.demisemiquaver.wormsical.domain.Author;
import com.demisemiquaver.wormsical.domain.Book;
import com.demisemiquaver.wormsical.domain.Role;
import com.demisemiquaver.wormsical.domain.User;
import com.demisemiquaver.wormsical.repositories.AuthorRepo;
import com.demisemiquaver.wormsical.repositories.BookRepo;
import com.demisemiquaver.wormsical.repositories.UserRepo;

@SpringBootTest
public class RepoTests {

    @Autowired private AuthorRepo authRepo;
    @Autowired private BookRepo bookRepo;
    @Autowired private UserRepo userRepo;
    
    @Test
    void loadedAuthorIsStoredinDBTest() {
        var judithB = new Author();
        judithB.setName("Judith Butler");
        judithB.setBio("Nonbinary Ninja");
        var returnedAuth = authRepo.save(judithB);

        var uJudithB = new User();
        uJudithB.setUsername("judithb");
        uJudithB.setBio("Nonbinary Ninja");
        uJudithB.setEmail("nonbinaryninja@someething.com");
        var returnedUser = userRepo.save(uJudithB);

        returnedAuth.setUser(uJudithB);
        var authUser = authRepo.save(returnedAuth);

        assertAll(
          () -> assertEquals(judithB, returnedAuth)
          , () -> assertEquals(returnedAuth.getId(), authUser.getId())
          , () -> assertNotEquals(returnedAuth, authUser)
          , () -> assertEquals(returnedUser, uJudithB)
        );

        authRepo.delete(returnedAuth);
    }

    @Test
    void loadedBookIsStoredinDBTest() {
        var book = new Book();
        book.setName("Gender Trouble");
        var auth = new Author();
        auth.setName("Judith Butler");
        book.addAuthor(auth);
        var user = new User();
        user.addRole(Role.AUTHOR);
        user.setUsername("judithb2");
        user.setEmail("judithb2@something.com");
        var savedUser = userRepo.save(user);

        auth.setUser(savedUser);
        // auth.setUsername("judithb2");

        var savedAuth = authRepo.save(auth);
        var savedBook = bookRepo.save(book);

        assertEquals(book, savedBook);
        assertEquals(auth, savedAuth);

        bookRepo.delete(savedBook);
        authRepo.delete(savedAuth);
    }

    @Test
    void authorAndBooksOneToManyTest() {
        var auth = new Author();
        auth.setName("William Shakespeare");
        var shakespeare = authRepo.save(auth);

        var juliusCaeser = new Book();
        juliusCaeser.setName("Julius Caesar");
        juliusCaeser.addAuthor(shakespeare);
        bookRepo.save(juliusCaeser);

        var hamlet = new Book();
        hamlet.setName("Hamlet");
        hamlet.addAuthor(shakespeare);
        bookRepo.save(hamlet);

        var merchOfVenice = new Book();
        merchOfVenice.setName("Merchant of Venice");
        merchOfVenice.addAuthor(shakespeare);
        bookRepo.save(merchOfVenice);

        var booksByAuth = 
            authRepo
                .findById(shakespeare.getId())
                .get()
                .getAuthoredBooks() ;

        var bookNames = booksByAuth.stream()
            .map(book -> book.getName())
            .collect(Collectors.toList());

        assertAll(
            () -> assertEquals(booksByAuth.size(), 3),
            () -> assertTrue(bookNames.contains("Hamlet")),
            () -> assertTrue(bookNames.contains("Julius Caesar")),
            () -> assertTrue(bookNames.contains("Merchant of Venice"))
        );

        bookRepo.delete(merchOfVenice);
        bookRepo.delete(juliusCaeser);
        bookRepo.delete(hamlet);
        authRepo.delete(shakespeare);
    }

    @Test
    void bookAndAuthorsOneToManyTest() {
        var robertJ = new Author();
        robertJ.setName("Robert Jordan");
        var branS = new Author();
        branS.setName("Brandon Sanderson");

        authRepo.save(robertJ);
        authRepo.save(branS);

        var book = new Book();
        book.setName("Wheel of Time");
        book.addAuthor(branS);
        book.addAuthor(robertJ);

        var savedBook = bookRepo.save(book);

        var authorNames = bookRepo.findById(savedBook.getId()).get()
            .getAuthors().stream()
            .map(author -> author.getName())
            .collect(Collectors.toList());

        assertAll(
            () -> assertEquals(authorNames.size(), 2)
            , () -> assertTrue(authorNames.contains("Brandon Sanderson"))
            , () -> assertTrue(authorNames.contains("Robert Jordan"))
        );

        bookRepo.delete(savedBook);
        authRepo.delete(branS);
        authRepo.delete(robertJ);
    }

    void getsCorrectUserByUsernameTest() {
        var user = new User();
        user.setName("Alexis Rose");
        user.setUsername("alexisrose");
        user.setEmail("littlebitalexis@something.com");
        var alexis = userRepo.save(user);

        var foundUser = userRepo.findByUsername("alexisrose").get();

        assertAll(
            () -> assertEquals(alexis.getId(), foundUser.getId())
            , () -> assertEquals(alexis.getName(), foundUser.getName())
        );

    }

}
