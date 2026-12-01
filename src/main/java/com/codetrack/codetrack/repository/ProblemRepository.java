
package com.codetrack.codetrack.repository;

import com.codetrack.codetrack.entity.Problem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProblemRepository extends JpaRepository<Problem, Long> {

    List<Problem> findByUserId(Long userId);
    boolean existsByUserIdAndTitleIgnoreCaseAndPlatformIgnoreCase(
        Long userId, String title, String platform);
}
