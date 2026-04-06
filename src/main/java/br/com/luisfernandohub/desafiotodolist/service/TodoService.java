package br.com.luisfernandohub.desafiotodolist.service;

import br.com.luisfernandohub.desafiotodolist.entity.Todo;
import br.com.luisfernandohub.desafiotodolist.repository.TodoRepository;
import org.hibernate.annotations.NotFound;
import org.hibernate.query.sqm.UnknownEntityException;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TodoService {
    private TodoRepository todoRepository;

    public TodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    public List<Todo> create(Todo todo) {

        if (todo.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("The name is required");
        }

        if (todo.getPriority() < 1) {
            throw new IllegalArgumentException("The priority is required");
        }

        todoRepository.save(todo);
        return list();
    }

    public List<Todo> list() {
        Sort sort = Sort.by("priority").descending().and(
            Sort.by("name").ascending()
        );

        return todoRepository.findAll(sort);
    }

    public List<Todo> update(Todo todo) {
        Todo todoEntity = this.getById(todo.getId());

        if (todoEntity.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("The name is required");
        }

        if (todoEntity.getPriority() < 1) {
            throw new IllegalArgumentException("The priority is required");
        }


        todoRepository.save(todoEntity);
        return list();
    }

    public List<Todo> delete(Long id) {
        Todo todo = this.getById(id);

        todoRepository.deleteById(todo.getId());
        return list();
    }

    public Todo getById(Long id) {
        Optional<Todo> optionalTodo = todoRepository.findById(id);

        if (optionalTodo.isEmpty()) {
            throw new UnknownEntityException("Todo not found");
        }

        return optionalTodo.get();
    }

}
