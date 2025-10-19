package todo_list.TODO.service;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import todo_list.TODO.model.Todo;

public interface ToDoRepository extends JpaRepository<Todo, Integer>{
	List<Todo> findByUser(String user);
}
