package br.com.thiago.taskmanager.service;

import br.com.thiago.taskmanager.entity.Task;
import br.com.thiago.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;

    public Task criar(String title) {
        Task task = new Task(title);
        return repository.save(task);
    }

    public List<Task> listarTodos() {
        return repository.findAll();
    }

    public Task buscarPorId(UUID id) {
        return repository.findById(id).orElseThrow();
    }

    public Task atualizar(UUID id, String title) {
        Task task = buscarPorId(id);
        task.updateTitle(title);
        return repository.save(task);
    }

    public void deletar(UUID id) {
        repository.deleteById(id);
    }
}
