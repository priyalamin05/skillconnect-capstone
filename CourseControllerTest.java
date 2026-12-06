package com.skillconnect.course;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import java.util.List;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(CourseController.class)
class CourseControllerTest {
 @Autowired MockMvc mvc;
 @MockBean CourseRepository repo;
 @Test void listsCourses() throws Exception {
   when(repo.findAll()).thenReturn(List.of(new Course("React Fundamentals","Frontend","Basics","4 weeks","Trainer",new BigDecimal("100"))));
   mvc.perform(get("/api/courses")).andExpect(status().isOk()).andExpect(jsonPath("$[0].title").value("React Fundamentals"));
 }
 @Test void adminCanCreateCourse() throws Exception {
   when(repo.save(any(Course.class))).thenAnswer(i->i.getArgument(0));
   mvc.perform(post("/api/courses").header("X-User-Role","ADMIN").contentType(MediaType.APPLICATION_JSON)
    .content("{\"title\":\"Java Basics\",\"category\":\"Backend\",\"fee\":1200}"))
    .andExpect(status().isCreated()).andExpect(jsonPath("$.title").value("Java Basics"));
 }
 @Test void rejectsNonAdminCreate() throws Exception {
   mvc.perform(post("/api/courses").contentType(MediaType.APPLICATION_JSON)
    .content("{\"title\":\"Java Basics\",\"category\":\"Backend\",\"fee\":1200}"))
    .andExpect(status().isForbidden());
 }
}
