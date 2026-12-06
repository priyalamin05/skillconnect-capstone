package com.skillconnect.course;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity
@Table(name="courses")
public class Course {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @NotBlank private String title;
  @NotBlank private String category;
  @Column(length=2000) private String description;
  private String duration;
  private String trainer;
  @NotNull @DecimalMin("0.0") private BigDecimal fee = BigDecimal.ZERO;
  public Course() {}
  public Course(String title,String category,String description,String duration,String trainer,BigDecimal fee) {
    this.title=title; this.category=category; this.description=description; this.duration=duration; this.trainer=trainer; this.fee=fee;
  }
  public Long getId(){return id;} public void setId(Long id){this.id=id;}
  public String getTitle(){return title;} public void setTitle(String v){title=v;}
  public String getCategory(){return category;} public void setCategory(String v){category=v;}
  public String getDescription(){return description;} public void setDescription(String v){description=v;}
  public String getDuration(){return duration;} public void setDuration(String v){duration=v;}
  public String getTrainer(){return trainer;} public void setTrainer(String v){trainer=v;}
  public BigDecimal getFee(){return fee;} public void setFee(BigDecimal v){fee=v;}
}
