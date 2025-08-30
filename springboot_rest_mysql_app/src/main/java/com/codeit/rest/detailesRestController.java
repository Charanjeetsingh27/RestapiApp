package com.codeit.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.codeit.binding.detailes;
import com.codeit.service.detailesService;

@RestController
public class detailesRestController {
	
@Autowired	
private detailesService detailesService;

@PostMapping("/detailes")
public ResponseEntity<String> createdetailes(@RequestBody detailes detailes) {
	String status = detailesService.upsert(detailes);
	return new ResponseEntity<>(status, HttpStatus.CREATED);
}

@GetMapping("/detailes/{id}")
 public ResponseEntity<detailes> getdetailes(@PathVariable Integer id){
	 detailes detailes = detailesService.getById(id);
	 return new ResponseEntity<>(detailes, HttpStatus.OK);
 }
 @GetMapping("/detailes")
 public ResponseEntity<List<detailes>> getAlldetailes(){
	 List<detailes> alldetailes = detailesService.getAlldetailes();
	 return new ResponseEntity<>(alldetailes, HttpStatus.OK);
 }
 @PutMapping("/detailes")
 public ResponseEntity<String> updatedetailes(@RequestBody detailes detailes) {
 	String status = detailesService.upsert(detailes);
 	return new ResponseEntity<>(status, HttpStatus.OK);
 }
 
 @DeleteMapping("/detailes/{id}")
 public ResponseEntity<String> deletedetailes(@PathVariable Integer id) {
 	String status = detailesService.deleteById(id);
 	return new ResponseEntity<>(status, HttpStatus.OK);
 }

 

}
        
