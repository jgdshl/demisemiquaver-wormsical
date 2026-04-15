package com.demisemiquaver.wormsical;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.demisemiquaver.wormsical.domain.Author;
import com.demisemiquaver.wormsical.repositories.AuthorRepo;

@SpringBootTest
public class RepoTests {

    @Autowired
    private AuthorRepo authRepo;
    
    @Test
    void loadedAuthorIsStoredinDBTest() {
        var judithB = new Author();
        judithB.setName("Judith Butler");
        judithB.setBio("Nonbinary Ninja");
        judithB.setUsername("judithb");
        var returnedAuth = authRepo.save(judithB);

        assertAll(
          () -> assertEquals(judithB, returnedAuth)
        );

    }
}
