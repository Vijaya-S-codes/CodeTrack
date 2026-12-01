
package com.codetrack.codetrack.service;

import com.codetrack.codetrack.entity.Problem;
import com.codetrack.codetrack.repository.ProblemRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProblemService {

    private final ProblemRepository problemRepository;

    public ProblemService(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    public List<Problem> getAllProblems(Long userId) {
        return problemRepository.findByUserId(userId);
    }

    public Problem saveProblem(Problem problem, Long userId) {

    boolean alreadyExists =
            problemRepository.existsByUserIdAndTitleIgnoreCaseAndPlatformIgnoreCase(
                    userId,
                    problem.getTitle().trim(),
                    problem.getPlatform().trim()
            );

    if (alreadyExists) {
        throw new RuntimeException("Problem already exists!");
    }

    problem.setUserId(userId);

    return problemRepository.save(problem);
}

    public void deleteProblem(Long id, Long userId) {

        Problem problem = problemRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Problem not found"));

        if (!problem.getUserId().equals(userId)) {
            throw new RuntimeException("You cannot delete this problem");
        }

        problemRepository.delete(problem);
    }

public Problem updateProblem(Long id, Problem updatedProblem, Long userId) {

    Problem existingProblem = problemRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Problem not found"));

    if (!existingProblem.getUserId().equals(userId)) {
        throw new RuntimeException("You cannot update this problem");
    }

    existingProblem.setTitle(updatedProblem.getTitle());
    existingProblem.setPlatform(updatedProblem.getPlatform());
    existingProblem.setProblemUrl(updatedProblem.getProblemUrl());
    existingProblem.setDifficulty(updatedProblem.getDifficulty());
    existingProblem.setStatus(updatedProblem.getStatus());
    existingProblem.setSolutionNotes(updatedProblem.getSolutionNotes());
    existingProblem.setTimeComplexity(updatedProblem.getTimeComplexity());
    existingProblem.setSpaceComplexity(updatedProblem.getSpaceComplexity());

    return problemRepository.save(existingProblem);
}

}
