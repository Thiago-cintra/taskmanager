package br.com.thiago.taskmanager.controller;

import br.com.thiago.taskmanager.dto.request.CreateTaskRequest;
import br.com.thiago.taskmanager.dto.request.UpdateTaskRequest;
import br.com.thiago.taskmanager.dto.response.TaskResponse;
import br.com.thiago.taskmanager.mapper.TaskMapper;
import br.com.thiago.taskmanager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    @PostMapping
    public TaskResponse criar(@RequestBody CreateTaskRequest request){
        return TaskMapper.toResponse(
                service.criar(request.getTitle()));
    }

    @GetMapping
    public List<TaskResponse> listarTodos(){
        return service.listarTodos().stream().map(TaskMapper::toResponse).toList();
    }

    @GetMapping
    public TaskResponse buscarPorId(@PathVariable UUID id){
        return TaskMapper.toResponse(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public TaskResponse atualizar(@PathVariable UUID id, @RequestBody UpdateTaskRequest request){
        return TaskMapper.toResponse(service.atualizar(id, request.getTitle()));
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable UUID id){
        service.deletar(id);
    }
}
