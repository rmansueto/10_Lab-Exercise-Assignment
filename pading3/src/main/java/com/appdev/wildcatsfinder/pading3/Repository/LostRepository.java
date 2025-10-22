package com.appdev.wildcatsfinder.pading3.Repository;

import com.appdev.wildcatsfinder.pading3.Entity.LostEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LostRepository extends JpaRepository<LostEntity, Long> {
}
