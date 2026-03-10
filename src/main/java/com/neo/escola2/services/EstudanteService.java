package com.neo.escola2.services;

import com.neo.escola2.models.EstudanteModel;
import com.neo.escola2.repositories.EstudanteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Em service sempre colocar essa TAG
public class EstudanteService{

    @Autowired
    private EstudanteRepository estudanteRepository;

    public List<EstudanteModel> findAll(){
        return estudanteRepository.findAll();
    }

    public EstudanteModel criarEstudante(EstudanteModel estudante){
        return estudanteRepository.save(estudante);
    }

    public void deletarEstudante(long id){
        estudanteRepository.deleteById(id);
    }



}
