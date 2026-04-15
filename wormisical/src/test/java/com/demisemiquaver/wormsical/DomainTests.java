package com.demisemiquaver.wormsical;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import com.demisemiquaver.wormsical.domain.Author;
import com.demisemiquaver.wormsical.domain.Book;
import com.demisemiquaver.wormsical.domain.Pile;
import com.demisemiquaver.wormsical.domain.Role;
import com.demisemiquaver.wormsical.domain.User;

public class DomainTests {
    
    @Test
    void simpleUserTest() {
        var user = new User();
        user.setUsername("avacato");
        user.setBio("Veraciiously a voracious reader");
        user.setName("Ava B");
        user.addRole(Role.READER);
    
        assertAll(
          () -> assertEquals(user.getCollections().isEmpty(), true)
        , () -> assertEquals(user.getRoles().size(), 1)
            
        );
    }
    
    @Test
    void simplePileTest() {
        var genderTrouble = new Book();
        genderTrouble.setName("Gender Trouble");
        var judithB = new Author();
        judithB.setName("Judith Butler");
        genderTrouble.addAuthor(judithB);
        judithB.setBio("Nonbinary Ninja");
        var tbr = new Pile();
        tbr.addToCollection(genderTrouble);

        var deuxiemeSexe = new Book();
        deuxiemeSexe.setName("Le Deuxieme Sexe");
        var simoneDB = new Author();
        simoneDB.setName("Simone deBeauvoir");
        simoneDB.setBio("Sartre c'est mon beau <3");
        deuxiemeSexe.addAuthor(simoneDB);
        tbr.addToCollection(deuxiemeSexe);

        var readingCurrently = new Pile();
        var onePiece = new Book();
        onePiece.setName("One Piece");
        var eiichiroO = new Author();
        eiichiroO.setName("Oda Eiichiro");
        eiichiroO.setBio("Kaizoku Oo ni naru otoka da!");
        readingCurrently.addToCollection(onePiece);

        assertAll(
          () -> assertEquals(tbr.getCollection().size(), 2)
        , () -> assertEquals(readingCurrently.getCollection().size(), 1)
        );
        
    }
}
