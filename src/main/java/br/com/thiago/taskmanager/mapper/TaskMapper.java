package br.com.thiago.taskmanager.mapper;

import br.com.thiago.taskmanager.dto.response.TaskResponse;
import br.com.thiago.taskmanager.entity.Task;

public class TaskMapper {

    public static TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.isCompleted()
        );
    }
}
