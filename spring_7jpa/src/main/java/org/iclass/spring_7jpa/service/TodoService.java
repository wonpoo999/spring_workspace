package org.iclass.spring_7jpa.service;

import java.time.LocalDate;
import java.util.List;

import org.iclass.spring_7jpa.controller.APITodoController.ResourceNotFoundException;
import org.iclass.spring_7jpa.dto.TodoDto;
import org.iclass.spring_7jpa.entity.TodoEntity;
import org.iclass.spring_7jpa.repository.TodoRepository;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@AllArgsConstructor
@Service
public class TodoService {

  private final TodoRepository todoRepository;

  public TodoDto write(TodoDto dto) {
    TodoEntity entity = TodoDto.toEntity(dto);
    entity = todoRepository.save(entity);
    return TodoDto.of(entity);
  }

  public List<TodoDto> userList(String username) {
    if(!todoRepository.existsByUsername(username)) {
        throw new IllegalArgumentException("존재하지 않는 username 입니다: " + username);
    }
    return todoRepository.findByUsernameOrderByCreatedAtDesc(username)
        .stream().map(TodoDto::of).toList();
  }

  public TodoDto update(Long id, String title, LocalDate todoDate, Boolean checked) {
    TodoEntity entity = todoRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Todo not found: " + id));
    entity.setTitle(title);
    entity.setTodo_date(todoDate);
    entity.setChecked(checked);
    return TodoDto.of(todoRepository.save(entity));
  }

  public TodoDto toggleChecked(Long id) {
    TodoEntity entity = todoRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Todo not found: " + id));
    entity.setChecked(entity.getChecked() == null ? Boolean.TRUE : !entity.getChecked());
    return TodoDto.of(todoRepository.save(entity));
  }

  public void delete(Long id) {
    if (!todoRepository.existsById(id)) {
      throw new ResourceNotFoundException("Todo not found: " + id);
    }
    todoRepository.deleteById(id);
  }
}
