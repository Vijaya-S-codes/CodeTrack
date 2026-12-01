
package com.codetrack.codetrack.service;

import com.codetrack.codetrack.entity.Problem;
import com.codetrack.codetrack.entity.Revision;
import com.codetrack.codetrack.repository.ProblemRepository;
import com.codetrack.codetrack.repository.RevisionRepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RevisionService {

    private final RevisionRepository revisionRepository;
    private final ProblemRepository problemRepository;

    public RevisionService(
            RevisionRepository revisionRepository,
            ProblemRepository problemRepository) {

        this.revisionRepository = revisionRepository;
        this.problemRepository = problemRepository;
    }

   
    public Revision addRevision(
            Long problemId, Revision revision, Long userId) {

        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() ->
                        new RuntimeException("Problem not found!"));

        if (!problem.getUserId().equals(userId)) {
            throw new RuntimeException("Access denied!");
        }

        revision.setProblem(problem);
        revision.setCompleted(false);

        return revisionRepository.save(revision);
    }

    
    public List<Revision> getUserRevisions(Long userId) {
        return revisionRepository.findByProblemUserId(userId);
    }

// Mark a revision as completed
public Revision completeRevision(Long revisionId, Long userId) {

    Revision revision = revisionRepository.findById(revisionId)
            .orElseThrow(() ->
                    new RuntimeException("Revision not found!"));

    if (!revision.getProblem().getUserId().equals(userId)) {
        throw new RuntimeException("Access denied!");
    }

    revision.setCompleted(true);

    return revisionRepository.save(revision);
}

}
