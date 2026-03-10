package com.neo.escola2.controllers;

import com.neo.escola2.models.EstudanteModel;
import com.neo.escola2.services.EstudanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController // Quer dizer q essa classe é a nossa CONTROLADORA
@RequestMapping("/estudantes") //aqui é o caminho q ele vai fazer

public class EstudanteController {
    @Autowired
    private EstudanteService estudanteService;

    @GetMapping //Busca lista de pessoas
    public ResponseEntity< List<EstudanteModel> > findAll(){
        List<EstudanteModel> requeste = estudanteService.findAll();

        return ResponseEntity.ok().body(requeste);
    }
    //Criar Pessoas
    @PostMapping //Metodo de criaçao
    public ResponseEntity <EstudanteModel> criarEstudante(@RequestBody EstudanteModel estudante){
        EstudanteModel requeste = estudanteService.criarEstudante(estudante);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(requeste.getId()).toUri();

        return ResponseEntity.created(uri).body(requeste);
    }

    //Deletar pessoa
    @DeleteMapping("/{id}") // Metodo para deletar
    public ResponseEntity<?> deletarEstudante(@PathVariable int id){
        estudanteService.deletarEstudante(id);
        return ResponseEntity.noContent().build();
    }

    //Busca por ID
    @GetMapping("/{id}")
    public EstudanteModel buscarEstudante(@PathVariable int id){
     return estudanteService.findAll().get(id);
    }




}
