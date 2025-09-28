package org.oldjopa.infosec1.repository;

import org.oldjopa.infosec1.model.NumberEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NumberRepository extends JpaRepository<NumberEntity, Long> {
}