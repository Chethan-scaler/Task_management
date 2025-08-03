
package com.rahul.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.rahul.entity.task;
import com.rahul.repo.taskrepository;
import com.rahul.service.taskservice;
@Service
public class tskservice implements taskservice{
	
	@Autowired
	private taskrepository trepo;
	
	@Override
	public task save(task t) {
		// TODO Auto-generated method stub
		if(t.getTitle()==null || t.getTitle().isEmpty()) {
			throw new IllegalArgumentException("task cannot be empty");
		}
		return trepo.save(t);
	}

	@Override
	public List<task> getalltask() {
		// TODO Auto-generated method stub
		return trepo.findAll();
	}

	@Override
	public task gettaskbyid(Integer id) {
		// TODO Auto-generated method stub
		return trepo.findById(id).orElseThrow(()-> new RuntimeException("task id not found" +id));
	}

		@Override
		public task update(Integer id,task updatedtask) {
			// TODO Auto-generated method stub
			return trepo.findById(id).map(task->{
				task.setTitle(updatedtask.getTitle());
				task.setDescription(updatedtask.getDescription());
				task.setStatus(updatedtask.isStatus());
				return trepo.save(task);
			}).orElseThrow(()->new RuntimeException("task not found with id"+id));
		}
		
	@Override
	public void delete(Integer id) {
		// TODO Auto-generated method stub
		if(!trepo.existsById(id)) {
			throw new RuntimeException("task not found with id" +id);
		}
		trepo.deleteById(id);
	}

}
