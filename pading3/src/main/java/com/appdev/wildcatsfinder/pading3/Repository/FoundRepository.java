package com.appdev.wildcatsfinder.pading3.Repository;

import com.appdev.wildcatsfinder.pading3.Entity.FoundEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FoundRepository extends JpaRepository<FoundEntity, Long> {
    
}

    