package com.example.assignmenttracker.repository;
import com.example.assignmenttracker.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AssignmentRepository extends JpaRepository<Assignment, Long> {}
