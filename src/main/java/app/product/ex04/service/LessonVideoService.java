package app.product.ex04.service;

import app.product.ex04.exception.AccessDeniedException;
import app.product.ex04.exception.ResourceNotFoundException;
import app.product.ex04.model.dto.LessonVideoResponseDto;
import app.product.ex04.model.entity.LessonVideo;
import app.product.ex04.repository.LessonVideoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LessonVideoService {

    @Autowired
    private LessonVideoRepository lessonVideoRepository;

    public LessonVideoResponseDto watchLesson(Long lessonId, Long userId) {
        // Check if video exists - this will throw ResourceNotFoundException if not found
        LessonVideo video = lessonVideoRepository.findById(lessonId)
            .orElseThrow(() -> new ResourceNotFoundException(
                "Video lesson with id " + lessonId + " not found"));

        // Check if video is free or user has access
        if (!video.getIsFree()) {
            // In a real scenario, you would check if the user has purchased this course
            // For this example, we simulate that only odd user IDs have purchased
            if (userId % 2 == 0) {
                throw new AccessDeniedException(
                    "You have not purchased this course yet.");
            }
        }

        return LessonVideoResponseDto.builder()
            .lessonId(video.getId())
            .videoUrl(video.getVideoUrl())
            .title("Lesson " + video.getId())
            .build();
    }
}

