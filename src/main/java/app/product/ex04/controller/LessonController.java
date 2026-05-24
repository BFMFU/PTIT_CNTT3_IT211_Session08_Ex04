package app.product.ex04.controller;

import app.product.ex04.model.dto.LessonVideoResponseDto;
import app.product.ex04.service.LessonVideoService;
import jakarta.validation.constraints.Min;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonController {

    @Autowired
    private LessonVideoService lessonVideoService;

    @GetMapping("/watch")
    public ResponseEntity<LessonVideoResponseDto> watchLesson(
        @RequestParam @Min(value = 1, message = "Lesson ID must be greater than 0") Long lessonId,
        @RequestHeader(value = "X-User", defaultValue = "1") Long userId) {

        LessonVideoResponseDto response = lessonVideoService.watchLesson(lessonId, userId);
        return ResponseEntity.ok(response);
    }
}

