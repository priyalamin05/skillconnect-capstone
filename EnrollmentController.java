package com.skillconnect.enrollment;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.*;
import org.springframework.web.client.RestClient;
import java.util.*;
@RestController
@RequestMapping("/api/enrollments")
@CrossOrigin(origins="http://localhost:5173")
public class EnrollmentController {
 private final EnrollmentRepository repo; private final RestClient restClient;
 public EnrollmentController(EnrollmentRepository repo,@Value("${course.service.url}") String courseUrl){
   this.repo=repo; this.restClient=RestClient.builder().baseUrl(courseUrl).build();
 }
 @PostMapping public ResponseEntity<?> enroll(@RequestBody Map<String,Long> body){
   Long studentId=body.get("studentId"), courseId=body.get("courseId");
   if(studentId==null||courseId==null) return ResponseEntity.badRequest().body(Map.of("message","studentId and courseId are required"));
   if(repo.existsByStudentIdAndCourseId(studentId,courseId)) return ResponseEntity.status(409).body(Map.of("message","Already enrolled in this course"));
   try { restClient.get().uri("/{id}",courseId).retrieve().toBodilessEntity(); }
   catch(HttpClientErrorException.NotFound ex){return ResponseEntity.status(404).body(Map.of("message","Course does not exist"));}
   catch(RestClientException ex){return ResponseEntity.status(503).body(Map.of("message","Course Service is unavailable"));}
   Enrollment saved=repo.save(new Enrollment(studentId,courseId));
   return ResponseEntity.status(201).body(saved);
 }
 @GetMapping("/student/{studentId}") public List<Enrollment> byStudent(@PathVariable Long studentId){return repo.findByStudentId(studentId);}
}
