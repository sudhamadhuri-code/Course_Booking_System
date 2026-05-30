package com.cbs.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cbs.entity.Session;

public interface SessionRepository extends JpaRepository<Session, Long> {

	List<Session> findByOfferingId(Long offeringId);

}
