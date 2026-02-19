package com.springboot.taskify.todo;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TodoJpaResource {
	
	private TodoService todoService;
	
	private TodoRepository todoRepository;
	
	private EmailService emailService;
	
	public TodoJpaResource(TodoService todoService, TodoRepository todoRepository,EmailService emailService) {
		this.todoService=todoService;
		this.todoRepository=todoRepository;
		this.emailService = emailService;
	}
	
    @GetMapping("/users/{username}/todos")
    public List<Todo> retrieveTodos(@PathVariable String username) {
//    	return todoService.findByUsername(username);
    	return todoRepository.findByUsername(username);
    }
    
    @GetMapping("/users/{username}/todos/{id}")
    public Todo retrieveTodo(@PathVariable String username,@PathVariable int id) {
//    	return todoService.findById(id);
    	return todoRepository.findById(id).get();
    }
    
    @DeleteMapping("/users/{username}/todos/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable String username,@PathVariable int id) {
//    	todoService.deleteById(id);
    	todoRepository.deleteById(id);
    	return ResponseEntity.noContent().build();
    }
    
    @PutMapping("/users/{username}/todos/{id}")
    public Todo updateTodo(@PathVariable String username,@PathVariable int id, @RequestBody Todo todo) {
//    	todoService.updateTodo(todo);
    	todoRepository.save(todo);
    	return todo;
    }
    
    @PostMapping("/users/{username}/todos")
    public Todo createTodo(@PathVariable String username, @RequestBody Todo todo) {
    	todo.setUsername(username);
    	todo.setId(null);
        Todo saved=todoRepository.save(todo);
//    	Todo createdTodo=todoService.addTodo(username,todo.getDescription(),todo.getTargetDate(),todo.isDone());
//    	return createdTodo;
        emailService.sendEmail("deepaktunder@gmail.com", "New Todo Created",
				"User: " + username + "\nTask: " + todo.getDescription() + "\n" + "Target Date: " + todo.getTargetDate()
						+ "\n\n" + "Regards,\nTaskify Team");
        return saved;
    }
    
    @GetMapping("/basicauth")
    public String basicAuthCheck() {
    	return "Success";
    }
    
    
}
