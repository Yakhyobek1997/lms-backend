package com.example.lms.dto;
import jakarta.validation.constraints.*;
public class LessonDtos {
    public static class CreateLesson {
        @NotBlank public String title;
        @NotNull public Integer sortOrder;
        public String contentUrl;
        public Integer durationSec;
    }
}
