package com.skillconnect.course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface CourseRepository extends JpaRepository<Course,Long> {
 @Query("select c from Course c where lower(c.title) like lower(concat('%',:keyword,'%')) or lower(c.category) like lower(concat('%',:keyword,'%'))")
 List<Course> search(@Param("keyword") String keyword);
}
