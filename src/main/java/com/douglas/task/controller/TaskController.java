package com.douglas.task.controller;

import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.douglas.task.domain.entity.Task;
import com.douglas.task.repository.TaskRepository;
import lombok.RequiredArgsConstructor;

/**
 * 
 * Depois de subir a aplicação, o console do H2 ficará disponível em:
 * http://localhost:8080/douglas/h2-console
 * 
 * Use:
   JDBC URL:
   jdbc:h2:mem:dbdouglas
   User:
   sa
   Password:
  (deixe vazio)
  
  Observação importante:
  
  jdbc:h2:mem: cria um banco em memória (os dados somem ao reiniciar).
  Se quiser persistir os dados em arquivo, use:
  spring.datasource.url=jdbc:h2:file:./data/dbdouglas

  Assim os dados permanecem após reiniciar a aplicação.
 * 
 * 
 * 
 */
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequiredArgsConstructor
@RequestMapping("/tasks")
public class TaskController {

	private final TaskRepository taskRepository; 

	@PostMapping
	public Task create(@RequestBody Task task) {
		return taskRepository.save(task);
	}
	
	@GetMapping()
	public List<Task> list() {
		return taskRepository.findAll();
	}
	
	@PutMapping("/{id}")
	public Task update(@PathVariable Long id, @RequestBody Task task) {
		task.setId(id);
		return taskRepository.save(task);
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {
		taskRepository.deleteById(id);
	}

}
