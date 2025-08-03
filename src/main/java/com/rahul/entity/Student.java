package com.rahul.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="rahul")
public class Student {
	@Id
	private int id;
	private String name;
}
