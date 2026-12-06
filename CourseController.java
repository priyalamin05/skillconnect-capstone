package com.skillconnect.course;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins="http://localhost:5173")
public class CourseController {
 private final CourseRepository repo;
 public CourseController(CourseRepository repo){this.repo=repo;}
 @GetMapping public List<Course> all(){return repo.findAll();}
 @GetMapping("/{id}") public ResponseEntity<?> one(@PathVariable Long id){return repo.findById(id).<ResponseEntity<?>>map(ResponseEntity::ok).orElseGet(()->ResponseEntity.notFound().build());}
 @GetMapping("/search") public List<Course> search(@RequestParam(defaultValue="") String keyword){return repo.search(keyword);}
 @PostMapping public ResponseEntity<?> create(@Valid @RequestBody Course course,@RequestHeader(value="X-User-Role",required=false) String role){
   if(!"ADMIN".equals(role)) return ResponseEntity.status(403).body(Map.of("message","Admin access required"));
   course.setId(null); return ResponseEntity.status(201).body(repo.save(course));
 }
 @PutMapping("/{id}") public ResponseEntity<?> update(@PathVariable Long id,@Valid @RequestBody Course input,@RequestHeader(value="X-User-Role",required=false) String role){
   if(!"ADMIN".equals(role)) return ResponseEntity.status(403).body(Map.of("message","Admin access required"));
   return repo.findById(id).<ResponseEntity<?>>map(c->{c.setTitle(input.getTitle());c.setCategory(input.getCategory());c.setDescription(input.getDescription());c.setDuration(input.getDuration());c.setTrainer(input.getTrainer());c.setFee(input.getFee());return ResponseEntity.ok(repo.save(c));}).orElseGet(()->ResponseEntity.notFound().build());
 }
 @DeleteMapping("/{id}") public ResponseEntity<?> delete(@PathVariable Long id,@RequestHeader(value="X-User-Role",required=false) String role){
   if(!"ADMIN".equals(role)) return ResponseEntity.status(403).body(Map.of("message","Admin access required"));
   if(!repo.existsById(id)) return ResponseEntity.notFound().build(); repo.deleteById(id); return ResponseEntity.noContent().build();
 }
}
