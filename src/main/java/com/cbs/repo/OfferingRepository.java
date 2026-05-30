package com.cbs.repo;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.cbs.entity.Offering;

public interface OfferingRepository extends JpaRepository<Offering, Long> {

	List<Offering> findByTeacherId(Long teacherId);
}
