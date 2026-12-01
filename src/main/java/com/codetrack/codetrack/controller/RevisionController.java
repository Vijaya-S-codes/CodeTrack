
package com.codetrack.codetrack.controller;

import com.codetrack.codetrack.entity.Revision;
import com.codetrack.codetrack.entity.User;
import com.codetrack.codetrack.service.RevisionService;
import com.codetrack.codetrack.service.UserService;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/revisions")
public class RevisionController {

    private final RevisionService revisionService;
    private final UserService userService;

    public RevisionController(
            RevisionService revisionService,
            UserService userService) {

        this.revisionService = revisionService;
        this.userService = userService;
    }

    
    @PostMapping("/{problemId}")
    public Revision addRevision(
            @PathVariable Long problemId,
            @RequestBody Revision revision,
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userService.getUserByEmail(
                userDetails.getUsername());

        return revisionService.addRevision(
                problemId, revision, user.getUserId());
    }

    
    @GetMapping
    public List<Revision> getUserRevisions(
            @AuthenticationPrincipal UserDetails userDetails) {

        User user = userService.getUserByEmail(
                userDetails.getUsername());

        return revisionService.getUserRevisions(
                user.getUserId());
    }

@PutMapping("/{revisionId}/complete")
public Revision completeRevision(
        @PathVariable Long revisionId,
        @AuthenticationPrincipal UserDetails userDetails) {

    User user = userService.getUserByEmail(
            userDetails.getUsername());

    return revisionService.completeRevision(
            revisionId, user.getUserId());
}

}
