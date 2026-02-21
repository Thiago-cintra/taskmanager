package br.com.thiago.taskmanager.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

import java.util.UUID;

@Entity
@Getter
@NoArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String title;

    private boolean completed;

    public Task(String title) {
        this.title = title;
        this.completed = false;
    }

    public void markAsCompleted() {
        this.completed = true;
    }

    public void updateTitle(String title) {
        this.title = title;
    }
}
