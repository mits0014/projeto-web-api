package com.lucasmartins.projetoweb.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lucasmartins.projetoweb.controller.dto.AlunoDto;
import com.lucasmartins.projetoweb.model.repository.AlunoRepository;
import com.lucasmartins.projetoweb.model.repository.TurmaRepository;
import com.lucasmartins.projetoweb.model.repository.entity.AlunoEntity;
import com.lucasmartins.projetoweb.model.repository.entity.TurmaEntity;

@Service
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final TurmaRepository turmaRepository;

    public AlunoService(AlunoRepository alunoRepository, TurmaRepository turmaRepository) {
        this.alunoRepository = alunoRepository;
        this.turmaRepository = turmaRepository;
    }

    public AlunoDto buscarPorId(Integer idAluno) {
        AlunoEntity alunoEntity = alunoRepository.findById(idAluno)
                .orElseThrow(() -> new RuntimeException("Aluno não encontrado com o ID: " + idAluno));
        return converterParaDto(alunoEntity);
    }


    public List<AlunoDto> listarTodos() {
        return alunoRepository.findAll()
                .stream()
                .map(this::converterParaDto)
                .collect(Collectors.toList());
    }


    @Transactional
    public AlunoDto adicionarAluno(Integer idTurma, AlunoDto novoAlunoDto) {

        TurmaEntity turmaEntity = turmaRepository.findById(idTurma)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada com o ID: " + idTurma));

        AlunoEntity novoAlunoEntity = new AlunoEntity();
        novoAlunoEntity.setNome(novoAlunoDto.getNome());
        novoAlunoEntity.setTurma(turmaEntity); 


        AlunoEntity alunoSalvo = alunoRepository.save(novoAlunoEntity);

        return converterParaDto(alunoSalvo);
    }

 
    @Transactional
    public List<AlunoDto> adicionarAlunos(Integer idTurma, List<AlunoDto> novosAlunosDto) {
    
        TurmaEntity turmaEntity = turmaRepository.findById(idTurma)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada com o ID: " + idTurma));

        List<AlunoEntity> novosAlunosEntities = novosAlunosDto.stream()
                .map(dto -> {
                    AlunoEntity alunoEntity = new AlunoEntity();
                    alunoEntity.setNome(dto.getNome());
                    alunoEntity.setTurma(turmaEntity); 
                    return alunoEntity;
                }).collect(Collectors.toList());

    
        List<AlunoEntity> alunosSalvos = alunoRepository.saveAll(novosAlunosEntities);

  
        return alunosSalvos.stream()
                .map(this::converterParaDto)
                .collect(Collectors.toList());
    }

    public List<AlunoDto> buscarAlunosPorTurmaId(Integer idTurma) {
    
        if (!turmaRepository.existsById(idTurma)) {
            throw new RuntimeException("Turma não encontrada com o ID: " + idTurma);
        }

        List<AlunoEntity> alunosDaTurma = alunoRepository.findAllByTurmaId(idTurma);

    
        return alunosDaTurma.stream()
                .map(this::converterParaDto)
                .collect(Collectors.toList());
    }

    public AlunoDto buscarPorNome(String nome) {
        AlunoEntity alunoEntity = alunoRepository.findByNome(nome);
        if (alunoEntity == null) {
            throw new RuntimeException("Aluno não encontrado com o nome: " + nome);
        }
        return converterParaDto(alunoEntity);
    }

    private AlunoDto converterParaDto(AlunoEntity entity) {
        AlunoDto dto = new AlunoDto();
        dto.setId(entity.getId());
        dto.setNome(entity.getNome());
        return dto;
    }
}