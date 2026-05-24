package app.product.ex04.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LessonVideoResponseDto {

    private Long lessonId;
    private String videoUrl;
    private String title;
}

