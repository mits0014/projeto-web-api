package com.lucasmartins.projetoweb.model.repository;




import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lucasmartins.projetoweb.model.repository.entity.AlunoEntity;

@Repository
public interface AlunoRepository extends JpaRepository<AlunoEntity, Integer> {

    AlunoEntity findByNome(String nome);
    List<AlunoEntity> findAllByTurmaId(Integer turmaId);
}