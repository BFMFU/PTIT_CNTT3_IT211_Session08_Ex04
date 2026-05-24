package app.product.ex04.repository;

import app.product.ex04.model.entity.Course;
import app.product.ex04.model.entity.LessonVideo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CourseRepository courseRepository;
    private final LessonVideoRepository lessonVideoRepository;

    public DataInitializer(CourseRepository courseRepository,
                          LessonVideoRepository lessonVideoRepository) {
        this.courseRepository = courseRepository;
        this.lessonVideoRepository = lessonVideoRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create sample courses
        Course course1 = new Course(null, "Java Spring Boot Fundamentals");
        Course course2 = new Course(null, "Advanced Spring Boot Patterns");

        Course savedCourse1 = courseRepository.save(course1);
        Course savedCourse2 = courseRepository.save(course2);

        // Create sample lesson videos
        // Free videos
        LessonVideo video1 = new LessonVideo(null, savedCourse1.getId(),
            "https://example.com/videos/intro.mp4", true);
        LessonVideo video2 = new LessonVideo(null, savedCourse1.getId(),
            "https://example.com/videos/basics.mp4", true);

        // Paid videos
        LessonVideo video3 = new LessonVideo(null, savedCourse1.getId(),
            "https://example.com/videos/advanced.mp4", false);
        LessonVideo video4 = new LessonVideo(null, savedCourse2.getId(),
            "https://example.com/videos/patterns.mp4", false);

        lessonVideoRepository.save(video1);
        lessonVideoRepository.save(video2);
        lessonVideoRepository.save(video3);
        lessonVideoRepository.save(video4);
    }
}

