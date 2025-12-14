package com.delivery.tracking.repository;

import com.delivery.tracking.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StatusRepository extends JpaRepository<Status, Long> {

    List<Status> findByPackageId(Long packageId);

    List<Status> findByPackageIdOrderByTimestampDesc(Long packageId);

    List<Status> findByStatus(Status.StatusType status);
}
