package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CseMongoController {
@Autowired
CseRepo repo;
@PostMapping("/insert")
public ResponseEntity<CseEntity> insert(@RequestBody CseEntity data)
{
	repo.save(data);
	return ResponseEntity.status(HttpStatus.CREATED).body(data);
}
@GetMapping("/getall")
public List<CseEntity> getall()
{
	List<CseEntity> studentsdata=(List<CseEntity>)repo.findAll();
	return studentsdata;
}
}
