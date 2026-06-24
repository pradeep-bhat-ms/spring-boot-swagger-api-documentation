package com.example.SpringBootSwagger.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringBootSwagger.Repository.emplyoeeRepository;
import com.example.SpringBootSwagger.entity.employee;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/emp")
@Tag(name = "Employee", description = "test emp Controller")

public class empController {
	@Autowired
    emplyoeeRepository repo;
    @PostMapping
    public employee save(@RequestBody employee emp) {
	return repo.save(emp);
	
	
	//http://localhost/swagger-ui/index.html for run 
}
    @GetMapping
    public List<employee> getAll() {
        return repo.findAll();
    }
    @GetMapping("/{id}")
    public employee getById(@PathVariable int id) {
        return repo.findById(id).orElse(null);
    }
}
