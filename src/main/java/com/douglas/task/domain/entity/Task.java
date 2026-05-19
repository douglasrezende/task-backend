package com.douglas.task.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

/**
 * 
 *  Se você realmente quiser usar schema no H2, precisa criar antes:
    spring.datasource.url=jdbc:h2:mem:dbdouglas;INIT=CREATE SCHEMA IF NOT EXISTS douglas
    Mas ainda assim o correto seria:
    @Table(name = "tb_task", schema = "douglas")
    sem catalog.
    No H2, normalmente não se usa catalog.
 * 
 */
@Data
@Entity
//@Table(name = "tb_task", schema = "douglas")
@Table(name = "tb_task")
public class Task {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String title;

	private boolean completed;

}