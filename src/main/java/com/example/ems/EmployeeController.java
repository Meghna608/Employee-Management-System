package com.example.ems;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins="*")
public class EmployeeController {
 private final EmployeeRepository repository;
 public EmployeeController(EmployeeRepository repository){this.repository=repository;}
 @GetMapping public List<Employee> all(){return repository.findAll();}
 @GetMapping("/{id}") public ResponseEntity<Employee> one(@PathVariable Long id){return repository.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());}
 @PostMapping public Employee create(@RequestBody Employee employee){employee.setId(null);return repository.save(employee);}
 @PutMapping("/{id}") public ResponseEntity<Employee> update(@PathVariable Long id,@RequestBody Employee input){
  return repository.findById(id).map(e->{e.setName(input.getName());e.setEmail(input.getEmail());e.setDepartment(input.getDepartment());e.setDesignation(input.getDesignation());e.setSalary(input.getSalary());e.setJoiningDate(input.getJoiningDate());return ResponseEntity.ok(repository.save(e));}).orElse(ResponseEntity.notFound().build());
 }
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repository.existsById(id))return ResponseEntity.notFound().build();repository.deleteById(id);return ResponseEntity.noContent().build();}
}
