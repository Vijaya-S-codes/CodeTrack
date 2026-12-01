
package com.codetrack.codetrack.controller;

import com.codetrack.codetrack.entity.Problem;
import com.codetrack.codetrack.entity.User;
import com.codetrack.codetrack.service.ProblemService;
import com.codetrack.codetrack.service.UserService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
@CrossOrigin(origins = "*")
public class ProblemController {

    private final ProblemService problemService;
    private final UserService userService;

    public ProblemController(
            ProblemService problemService,
            UserService userService) {

        this.problemService = problemService;
        this.userService = userService;
    }

    @GetMapping
    public List<Problem> getAllProblems(
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userService.getUserByEmail(userDetails.getUsername());

        return problemService.getAllProblems(user.getUserId());
    }

    @PostMapping
    public Problem addProblem(
            @RequestBody Problem problem,
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userService.getUserByEmail(userDetails.getUsername());

        return problemService.saveProblem(problem, user.getUserId());
    }

    @DeleteMapping("/{id}")
    public void deleteProblem(
            @PathVariable Long id,
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userService.getUserByEmail(userDetails.getUsername());

        problemService.deleteProblem(id, user.getUserId());
    }

@PutMapping("/{id}")
public Problem updateProblem(
        @PathVariable Long id,
        @RequestBody Problem updatedProblem,
        @AuthenticationPrincipal UserDetails userDetails) {

    User user = userService.getUserByEmail(userDetails.getUsername());

    return problemService.updateProblem(
        id, updatedProblem, user.getUserId()
    );
}

}
