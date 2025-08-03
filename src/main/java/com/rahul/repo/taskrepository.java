package com.rahul.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rahul.entity.task;

public interface taskrepository extends JpaRepository<task,Integer> {

}
