package com.springboot.taskify.todo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import jakarta.validation.Valid;

@Service
public class TodoService {
	
	private static int todosCount=0;
	

	private static List<Todo> todos=new ArrayList<>();
	static {
		todos.add(new Todo(++todosCount,"deepak","learn Springboot 1",
				           LocalDate.now().plusYears(1),false));
		todos.add(new Todo(++todosCount,"deepak","learn Java 2",
		           LocalDate.now().plusYears(1),false));
		todos.add(new Todo(++todosCount,"deepak","learn Microservices 3",
		           LocalDate.now().plusYears(1),false));
		todos.add(new Todo(++todosCount,"john","learn Spring 1",
		           LocalDate.now().plusYears(2),false));
		todos.add(new Todo(++todosCount,"siri","learn HTML 1",
		           LocalDate.now().plusYears(3),false));
	}
	
	public List<Todo>findByUsername(String username){
		Predicate<? super Todo> Predicate = 
		    todo -> todo.getUsername().equalsIgnoreCase(username);
		return todos.stream().filter(Predicate).toList();
	}
	
	public Todo addTodo(String username, String description, LocalDate targetDate,boolean done ) {
		Todo todo=new Todo(++todosCount, username, description, targetDate, done);
		todos.add(todo);
		return todo;
	}
	
	public void deleteById(int id) {
		//todo.getId() == id
		// todo -> todo.getId() == id
		Predicate<? super Todo> Predicate = todo -> todo.getId()==id;
		todos.removeIf(Predicate);
	}

	public Todo findById(int id) {
		Predicate<? super Todo> Predicate = todo -> todo.getId()==id;
		Todo todo=todos.stream().filter(Predicate).findFirst().get();
		return todo;
	}

	public void updateTodo(@Valid Todo todo) {
		deleteById(todo.getId());
		todos.add(todo);
		
	}

}
