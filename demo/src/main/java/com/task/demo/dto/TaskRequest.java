package com.task.demo.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TaskRequest {

    private Long id;

    @NotBlank(message = "cant be null")
    private String title;

    private String description;

    private String status;

}