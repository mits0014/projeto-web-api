package com.lucasmartins.projetoweb.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.lucasmartins.projetoweb.controller.dto.AlunoDto;
import com.lucasmartins.projetoweb.controller.dto.TurmaDto;
import com.lucasmartins.projetoweb.service.AlunoService;
import com.lucasmartins.projetoweb.service.TurmaService;

@RestController
@RequestMapping("/turmas")
public class TurmaController {

    private final TurmaService turmaService;
    private final AlunoService alunoService;

    public TurmaController(TurmaService turmaService, AlunoService alunoService) {
        this.turmaService = turmaService;
        this.alunoService = alunoService; 
    }

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public TurmaDto cadastrarTurma(@RequestBody TurmaDto turmaDto) {
    
        return turmaService.cadastrarTurma(turmaDto);
    }

    @GetMapping("/{turmaId}")
    @ResponseStatus(code = HttpStatus.OK)
    public TurmaDto buscarTurmaPorId(@PathVariable int turmaId) {
        return turmaService.findById(turmaId);
    }

    @GetMapping("/nome/{nome}")
    @ResponseStatus(code = HttpStatus.OK)
    public TurmaDto buscarTurmaPorNome(@PathVariable String nome) {
        return turmaService.findByNome(nome);
    }


    @PostMapping("/{idTurma}/alunos")
    @ResponseStatus(code = HttpStatus.OK)
    public TurmaDto adicionarAlunosNaTurma( 
            @PathVariable Integer idTurma,
            @RequestBody List<AlunoDto> novosAlunos) {
        
        alunoService.adicionarAlunos(idTurma, novosAlunos); 
        
        
        return turmaService.findById(idTurma); 
    }

    @PostMapping("/{idTurma}/aluno")
    @ResponseStatus(code = HttpStatus.OK)
    public TurmaDto adicionarUmAlunoNaTurma(
            @PathVariable Integer idTurma,
            @RequestBody AlunoDto novoAluno) {
        
        alunoService.adicionarAluno(idTurma, novoAluno); 

        return turmaService.findById(idTurma);
    }

}
