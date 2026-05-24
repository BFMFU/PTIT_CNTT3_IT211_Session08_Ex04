package app.product.ex04.repository;

import app.product.ex04.model.entity.LessonVideo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LessonVideoRepository extends JpaRepository<LessonVideo, Long> {
    Optional<LessonVideo> findById(Long id);
}

