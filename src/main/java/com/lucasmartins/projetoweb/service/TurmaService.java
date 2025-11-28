package com.lucasmartins.projetoweb.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lucasmartins.projetoweb.controller.dto.AlunoDto;
import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.model.repository.TurmaRepository;
import com.lucasmartins.projetoweb.model.repository.entity.AlunoEntity;
import com.lucasmartins.projetoweb.model.repository.entity.TurmaEntity;

@Service
public class TurmaService {

    private final TurmaRepository turmaRepository;

    public TurmaService(TurmaRepository turmaRepository) {
        this.turmaRepository = turmaRepository;
    }

    @Transactional 
    public TurmaDto cadastrarTurma(TurmaDto turmaDto) {
      
        TurmaEntity turmaEntity = new TurmaEntity();
        turmaEntity.setNome(turmaDto.getNome());
        turmaEntity.setCurso(turmaDto.getCurso());
        turmaEntity.setPeriodo(turmaDto.getPeriodo());

        if (turmaDto.getAlunos() != null) {
            List<AlunoEntity> alunosEntities = turmaDto.getAlunos().stream()
                    .map(alunoDto -> {
                        AlunoEntity alunoEntity = new AlunoEntity();
                        alunoEntity.setNome(alunoDto.getNome());
                    
                        alunoEntity.setTurma(turmaEntity);
                        return alunoEntity;
                    }).collect(Collectors.toList());
            
   
            turmaEntity.setAlunos(alunosEntities);
        }

        
        TurmaEntity turmaCadastrada = turmaRepository.save(turmaEntity);

      
        return converterParaDto(turmaCadastrada);
    }
    
 
    private TurmaDto converterParaDto(TurmaEntity entity) {
        TurmaDto dto = new TurmaDto();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        dto.setCurso(entity.getCurso());
        dto.setPeriodo(entity.getPeriodo());

        if (entity.getAlunos() != null) {
            List<AlunoDto> alunosDto = entity.getAlunos().stream()
                    .map(alunoEntity -> {
                        AlunoDto alunoDto = new AlunoDto();
                        alunoDto.setId(alunoEntity.getId());
                        alunoDto.setNome(alunoEntity.getNome());
                        return alunoDto;
                    }).collect(Collectors.toList());
            dto.setAlunos(alunosDto);
        }
        return dto;
    }

    public TurmaDto findById(int turmaId) {
        final Optional<TurmaEntity> turmaEntity = turmaRepository.findById(turmaId);
        if (turmaEntity.isEmpty()) {
            throw new RuntimeException("Turma nao encontrada");
        }
        final TurmaDto turmaDto = new TurmaDto();
        turmaDto.setId(turmaEntity.get().getId());
        turmaDto.setNome(turmaEntity.get().getNome());
        turmaDto.setCurso(turmaEntity.get().getCurso());
        turmaDto.setPeriodo(turmaEntity.get().getPeriodo());

        return turmaDto;
    }


    public TurmaDto findByNome(String nome) {
        final TurmaEntity turma = turmaRepository.findByNome(nome);
        if (turma == null) {
            throw new RuntimeException("Turma nao encontrada");
        }
        final TurmaDto turmaDto = new TurmaDto();
        turmaDto.setId(turma.getId());
        turmaDto.setNome(turma.getNome());
        turmaDto.setCurso(turma.getCurso());
        turmaDto.setPeriodo(turma.getPeriodo());

        return turmaDto;
    }
   

}