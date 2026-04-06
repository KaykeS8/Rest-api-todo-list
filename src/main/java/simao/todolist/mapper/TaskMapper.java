package simao.todolist.mapper;

import simao.todolist.dto.TaskRequestDTO;
import simao.todolist.dto.TaskResponseDTO;
import simao.todolist.entity.TaskEntity;

import java.util.List;

public class TaskMapper {

    public static TaskResponseDTO convertToResponseDTO(TaskEntity task) {
        return new TaskResponseDTO(
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getStatus().getValue()
        );
    }

    public static TaskEntity convertToTaskEntity(TaskRequestDTO taskRequestDTO) {
        return new TaskEntity(
          taskRequestDTO.name(),
          taskRequestDTO.description()
        );
    }

    public static List<TaskResponseDTO> convertListEntityToListResponseDTO(List<TaskEntity> tasks) {
        return tasks.stream().map(TaskMapper::convertToResponseDTO).toList();
    }
}
