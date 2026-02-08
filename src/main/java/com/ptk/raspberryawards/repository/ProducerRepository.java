package com.ptk.raspberryawards.repository;

import com.ptk.raspberryawards.domain.Producer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProducerRepository extends JpaRepository<Producer, UUID> {

    Optional<Producer> findByNameNormalized(String nameNormalized);
}