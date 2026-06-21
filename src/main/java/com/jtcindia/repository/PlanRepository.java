package com.jtcindia.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jtcindia.entity.PlanEntity;

public interface PlanRepository extends JpaRepository<PlanEntity, Integer> {

}
