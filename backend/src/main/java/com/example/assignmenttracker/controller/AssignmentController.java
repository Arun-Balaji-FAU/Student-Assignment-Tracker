package com.example.assignmenttracker.controller;
import com.example.assignmenttracker.model.Assignment;
import com.example.assignmenttracker.repository.AssignmentRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@RestController
@RequestMapping("/api/assignments")
public class AssignmentController {
 private final AssignmentRepository repository;
 public AssignmentController(AssignmentRepository repository) { this.repository = repository; }
 @GetMapping public List<Assignment> all(@RequestParam(required=false) Assignment.Status status) {
  return repository.findAll().stream().filter(a->status==null || a.getStatus()==status).toList();
 }
 @GetMapping("/{id}") public Assignment get(@PathVariable Long id) { return existing(id); }
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Assignment create(@Valid @RequestBody Assignment value) {
  value.setId(null); return repository.save(value);
 }
 @PutMapping("/{id}") public Assignment update(@PathVariable Long id,@Valid @RequestBody Assignment value) {
  Assignment a=existing(id); a.setTitle(value.getTitle()); a.setCourse(value.getCourse());
  a.setDescription(value.getDescription()); a.setDueDate(value.getDueDate()); a.setStatus(value.getStatus());
  return repository.save(a);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id) {
  if(!repository.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Assignment not found");
  repository.deleteById(id);
 }
 private Assignment existing(Long id) { return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Assignment not found")); }
}
