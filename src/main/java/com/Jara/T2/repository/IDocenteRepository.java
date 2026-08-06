package com.Jara.T2.repository;


import com.Jara.T2.entities.DocenteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDocenteRepository  extends JpaRepository<DocenteEntity, Long> {
}
