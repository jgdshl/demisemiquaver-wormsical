package com.demisemiquaver.wormsical;

import java.util.HashMap;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.demisemiquaver.wormsical.domain.User;
import com.demisemiquaver.wormsical.repositories.UserRepo;

// @WebMvcTest(UserController.class)
// @EnableJpaRepositories("com.demisemiquaver.wormsical.repositories")
@AutoConfigureMockMvc
@SpringBootTest
public class UserRestApiControllerTests {

    @Autowired private MockMvc mockMvc;
    @Autowired private UserRepo userRepo;

    @Test
    void findByUsernameFindsCorrectUser() throws Exception {
        // create a mock object directly and store using userRepo
        var user = new User();
        user.setUsername("testuser123");
        user.setName("Testuser123");
        user.setEmail("test.user@random.com");
        var savedUser = userRepo.save(user);

       var uri = "/api/v1/users/testuser123";
        mockMvc.perform(get(uri))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.username").value(savedUser.getUsername()));
    }

    @Test
    void userStoredViaAPIIsGood() throws Exception {
        // create a JSON body for the request
        var obj = new HashMap<String, String>();
        obj.put("username", "testuser456");
        obj.put("email", "testuser456@something.com");
        var json = new JSONObject(obj);
        var jsonString = json.toString();

        var uri = "/api/v1/users";
        mockMvc.perform(post(uri).contentType(MediaType.APPLICATION_JSON).content(jsonString))
            .andExpect(status().isCreated());
 
        var foundUser = userRepo.findByUsername("testuser456");
        assertAll(
            () -> assertTrue(foundUser.isPresent()),
            () -> assertEquals(foundUser.get().getUsername(), "testuser456"),
            () -> assertEquals(foundUser.get().getEmail(), "testuser456@something.com")
        );
    }
}
