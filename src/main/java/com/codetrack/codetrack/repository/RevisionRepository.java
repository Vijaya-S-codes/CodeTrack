
package com.codetrack.codetrack.repository;

import com.codetrack.codetrack.entity.Revision;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RevisionRepository extends JpaRepository<Revision, Long> {

    List<Revision> findByProblemUserId(Long userId);

}
