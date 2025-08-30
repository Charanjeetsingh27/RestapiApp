package com.codeit.repo;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codeit.binding.detailes;

public interface DetailesRepository extends JpaRepository<detailes, Serializable> {

}
