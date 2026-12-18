package com.example.todoapp.entity;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.misc.NotNull;

@Getter
@Setter
@Entity
@Table(name = "tasks")
@JsonPropertyOrder({
        "id",
        "title",
        "description",
        "completed"
})
public class Task {

    @Getter
    @Setter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @NotBlank(message = "title cannot be empty")
    @Size(min=3, max=100, message = "title must be between 3 to 100 character")
    private String title;

    @Getter
    @Setter
    @NotBlank(message = "Description cannot be empty")
    @Size(max=500, message = "Description cannot exceeded 500 character")
    private String description;

    @Getter
    @Setter
    private boolean completed;

    public Task(){}


}
