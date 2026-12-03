package com.example.assignmenttracker.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
@Entity
@Table(name="assignments")
public class Assignment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank @Size(max=160) private String title;
 @NotBlank @Size(max=100) private String course;
 @Column(length=1500) private String description;
 private LocalDate dueDate;
 @NotNull @Enumerated(EnumType.STRING) private Status status = Status.PENDING;
 public enum Status { PENDING, IN_PROGRESS, COMPLETED }
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
 public String getCourse(){return course;} public void setCourse(String course){this.course=course;}
 public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
 public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate dueDate){this.dueDate=dueDate;}
 public Status getStatus(){return status;} public void setStatus(Status status){this.status=status;}
}
