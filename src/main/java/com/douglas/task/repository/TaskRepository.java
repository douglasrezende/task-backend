package com.douglas.task.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.douglas.task.domain.entity.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

}