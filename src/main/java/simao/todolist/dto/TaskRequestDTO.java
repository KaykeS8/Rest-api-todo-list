package simao.todolist.dto;

import simao.todolist.entity.enums.StatusTask;

public record TaskRequestDTO(String name, String description, StatusTask status) {
}
