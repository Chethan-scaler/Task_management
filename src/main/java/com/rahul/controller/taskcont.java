package com.rahul.controller;

import org.springframework.web.bind.annotation.RestController;

import com.rahul.entity.task;
import com.rahul.service.taskservice;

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
import org.springframework.web.bind.annotation.RequestMapping;
@RestController
@RequestMapping("/api/tasks")
public class taskcont {

	@Autowired
	private taskservice tservice;
	
	@PostMapping
	public ResponseEntity<task> create(@RequestBody task t){
		task createdtask=tservice.save(t);
		return new ResponseEntity<>(createdtask,HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<task>> getalltask(){
		List<task> gettask=tservice.getalltask();
		return new ResponseEntity<>(gettask,HttpStatus.OK);	
	}
	 
	@GetMapping("/{id}")
	public ResponseEntity<task> gettaskbyid(@PathVariable Integer id){
		task tsk1=tservice.gettaskbyid(id);
		return new ResponseEntity<>(tsk1,HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<task> update(@PathVariable Integer id,@RequestBody task updatedtask){
		task tsk=tservice.update(id, updatedtask);
		return new ResponseEntity<>(tsk,HttpStatus.OK);	
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<task> delete(@PathVariable Integer id){
		tservice.delete(id);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
}
