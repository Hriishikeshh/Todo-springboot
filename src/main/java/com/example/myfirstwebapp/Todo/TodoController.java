package com.example.myfirstwebapp.Todo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import jakarta.validation.Valid;

@Controller
@SessionAttributes("name")
public class TodoController {
	private TodoService todoservice;
	
	
	public TodoController(TodoService todoservice) {
		super();
		this.todoservice = todoservice;
	}


	@RequestMapping("list-todos")
	public String listAllTodos(ModelMap model) {
		List<Todo> todos=todoservice.findbyusername("hrishi");
		model.addAttribute("todos", todos);
		return "listtodo";
	}
	
	@RequestMapping(value="add-todo",method = RequestMethod.GET)
	public String addtodo(ModelMap model) {
		String username=(String)model.get("name");
		Todo todo=new Todo(0,username,"",LocalDate.now().plusWeeks(5),false);
		model.put("todo",todo);
		return "addtodo";
	}
	
	@RequestMapping(value="add-todo",method = RequestMethod.POST)
	public String updatedtodo(ModelMap model,@Valid Todo todo,BindingResult result) {
		if(result.hasErrors()) {
			return "addtodo";
		}
		String username=(String)model.get("name");
		todoservice.addtodo(username,todo.getDescription(),LocalDate.now().plusWeeks(5),false);
		return "redirect:list-todos";
	}
	
	@RequestMapping("delete-todo")
	public String deleteTodo(@RequestParam int id) {
		todoservice.deleteTodo(id);
		return "redirect:list-todos";
	}
	
	@RequestMapping(value="update-todo",method=RequestMethod.GET)
	public String showtodopage(@RequestParam int id,ModelMap model) {
		Todo todo=todoservice.findbyid(id);
		model.addAttribute("todo",todo);
		return "redirect:add-todo";
	}
	
	@RequestMapping(value="update-todo",method=RequestMethod.POST)
	public String updatetodo(ModelMap model,@Valid Todo todo, BindingResult result) {
		if(result.hasErrors()) {
			return "todo";
		}
		todoservice.updatetodo(todo);
		return "redirect:list-todos";
	}
	
}
