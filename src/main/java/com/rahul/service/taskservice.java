package com.rahul.service;

import java.util.List;

import com.rahul.entity.task;

public interface taskservice {
	
	task save(task t);
	List<task> getalltask();
	task gettaskbyid(Integer id);
	task update(Integer id,task updatedtask);
	void delete(Integer id); 
}
