package simao.todolist.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import simao.todolist.dto.TaskRequestDTO;
import simao.todolist.dto.TaskResponseDTO;
import simao.todolist.entity.TaskEntity;
import simao.todolist.mapper.TaskMapper;
import simao.todolist.services.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping()
    public ResponseEntity<List<TaskResponseDTO>> getAllTasks(@RequestParam(name = "status", required = false) String status) {
        List<TaskEntity> tasks = (status != null) ? taskService.findByStatus(status) : taskService.tasksAll();
        return ResponseEntity.status(HttpStatus.OK)
                .body(TaskMapper.convertListEntityToListResponseDTO(tasks));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(TaskMapper.convertToResponseDTO(taskService.findById(id)));
    }


    @PostMapping()
    public ResponseEntity<TaskResponseDTO> createTask(@RequestBody TaskRequestDTO taskRequestDTO) {
        TaskEntity task = taskService.createTask(TaskMapper.convertToTaskEntity(taskRequestDTO));
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(TaskMapper.convertToResponseDTO(task));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@RequestBody TaskRequestDTO taskRequestDTO, @PathVariable Long id) {
        TaskEntity task = taskService.updateTask(taskRequestDTO, id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(TaskMapper.convertToResponseDTO(task));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.removeTask(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}