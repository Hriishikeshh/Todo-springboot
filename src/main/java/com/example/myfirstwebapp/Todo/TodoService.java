package com.example.myfirstwebapp.Todo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.springframework.stereotype.Service;

import jakarta.validation.Valid;

@Service
public class TodoService {
	private static List<Todo> todos=new ArrayList<>();
	
	private static int todocnt=0;
	static {
		todos.add(new Todo(++todocnt,"hrishi","nism study",LocalDate.now().plusDays(7),false));
		todos.add(new Todo(++todocnt,"hrishi","SpringBoot dev study",LocalDate.now().plusMonths(1),false));
		todos.add(new Todo(++todocnt,"hrishi","DSA study",LocalDate.now().plusMonths(6),false));	
	}
	
	public List<Todo> findbyusername(String username) {
		return todos;
	}
	
	public void addtodo(String username,String description,LocalDate targetdate,boolean done) {
		Todo todo=new Todo(++todocnt,username,description,targetdate,done);
		todos.add(todo);
	} 
	
	public void deleteTodo(int id) {
		Predicate<? super Todo> predicate=todo -> todo.getId()==id;
		todos.removeIf(predicate);
	}

	public Todo findbyid(int id) {
		// TODO Auto-generated method stub
		Predicate<? super Todo> predicate=todo -> todo.getId()==id;
		Todo todo=todos.stream().filter(predicate).findFirst().get();
		return todo;
	}

	public void updatetodo(@Valid Todo todo) {
		// TODO Auto-generated method stub
		deleteTodo((int) todo.getId());
		todos.add(todo);
	}
}
