package simao.todolist.services;

import org.springframework.stereotype.Service;
import simao.todolist.dto.TaskRequestDTO;
import simao.todolist.entity.TaskEntity;
import simao.todolist.entity.enums.StatusTask;
import simao.todolist.exceptions.TaskNotFoundException;
import simao.todolist.repositories.TaskRepository;

import java.util.List;

@Service
public class TaskService {

    private TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<TaskEntity> tasksAll() {
        return taskRepository.findAll();
    }

    public TaskEntity findById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException("Task not found"));
    }

    public List<TaskEntity> findByStatus(String status) {
        return taskRepository.findByStatus(StatusTask.fromString(status));
    }

    public TaskEntity createTask(TaskEntity task) {
        return taskRepository.save(task);
    }

    public TaskEntity updateTask(TaskRequestDTO dto, Long id) {
        return taskRepository.findById(id)
                .map(task -> {
                    if (dto.name() != null) {
                        task.setName(dto.name());
                    }
                    if (dto.description() != null) {
                        task.setDescription(dto.description());
                    }
                    if(dto.status() != null) {
                        task.setStatus(dto.status());
                    }
                    return taskRepository.save(task);
                }).orElseThrow(() -> new TaskNotFoundException("Task not found"));
    }

    public void removeTask(Long id) {
        if(!taskRepository.existsById(id)) {
            throw new TaskNotFoundException("Task not found");
        }
        taskRepository.deleteById(id);
    }
}
