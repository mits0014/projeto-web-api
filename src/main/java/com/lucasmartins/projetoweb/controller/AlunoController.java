package com.lucasmartins.projetoweb.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.lucasmartins.projetoweb.controller.dto.AlunoDto;
import com.lucasmartins.projetoweb.service.AlunoService;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping("/{idAluno}")
    @ResponseStatus(code = HttpStatus.OK)
    public AlunoDto buscarAlunoPorId(@PathVariable Integer idAluno) {
        return alunoService.buscarPorId(idAluno);
    }

    @GetMapping
    @ResponseStatus(code = HttpStatus.OK)
    public List<AlunoDto> listarAlunos(
            @RequestParam(required = false) Integer turmaId) {
        
        if (turmaId != null) {
            return alunoService.buscarAlunosPorTurmaId(turmaId);
        } else {
            return alunoService.listarTodos();
        }
    }
    @GetMapping("/nome/{nome}")
    @ResponseStatus(code = HttpStatus.OK)
    public AlunoDto buscarAlunoPorNome(@PathVariable String nome) {
        return alunoService.buscarPorNome(nome);
    }
}