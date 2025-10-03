package com.example.demo.records;

import jakarta.validation.constraints.NotBlank;

public record TodoRequest(
    @NotBlank
    String title,
    boolean completed
) {}
