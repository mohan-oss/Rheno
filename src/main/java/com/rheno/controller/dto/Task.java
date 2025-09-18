package com.rheno.controller.dto;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
public class Task {
    @NonNull
    private String name;
    @NonNull
    private String description;
}
