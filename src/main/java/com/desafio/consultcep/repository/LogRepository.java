package com.desafio.consultcep.repository;

import com.desafio.consultcep.model.Log;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogRepository extends JpaRepository<Log, Long> {
}
