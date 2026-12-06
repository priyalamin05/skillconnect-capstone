package com.skillconnect.auth;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(AuthController.class)
class AuthControllerTest {
 @Autowired MockMvc mvc;
 @MockBean UserRepository repo;
 @Test void successfulLoginReturnsStudentRole() throws Exception {
   User u=new User();u.setId(1L);u.setName("Demo Student");u.setEmail("student@skillconnect.com");u.setPassword("student123");u.setRole("STUDENT");
   when(repo.findByEmail("student@skillconnect.com")).thenReturn(Optional.of(u));
   mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content("{\"email\":\"student@skillconnect.com\",\"password\":\"student123\"}"))
    .andExpect(status().isOk()).andExpect(jsonPath("$.role").value("STUDENT"));
 }
 @Test void unsuccessfulLoginReturns401() throws Exception {
   when(repo.findByEmail("wrong@example.com")).thenReturn(Optional.empty());
   mvc.perform(post("/api/auth/login").contentType(MediaType.APPLICATION_JSON).content("{\"email\":\"wrong@example.com\",\"password\":\"badpass\"}"))
    .andExpect(status().isUnauthorized());
 }
}
