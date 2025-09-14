package com.sust_prompt_storm.member.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Incoming request body for creating a member.
 */
public record MemberRequest(
        @NotNull(message = "member_id is required")
        Long member_id,
        @NotBlank(message = "name is required")
        String name,
        @Min(value = 0, message = "age must be non-negative")
        int age
) {}
