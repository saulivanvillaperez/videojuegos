/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dosideas.videojuegos.service;

import com.dosideas.videojuegos.domain.Videojuego;
import com.dosideas.videojuegos.repository.VideojuegosRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author GoLdE
 */
@Service
public class VideojuegoService {
    
    private final VideojuegosRepository videojuegoRepository;

    public VideojuegoService(VideojuegosRepository videojuegoRepository) {
        this.videojuegoRepository = videojuegoRepository;
    }
    
    public List<Videojuego> buscarDestacados(){
        return videojuegoRepository.buscarTodos();
    }
    
    /**
     * Retorna una lista de videojuegos por id. del distribuidor
     * @param distribuidorId
     * @return 
     */
    public List<Videojuego> buscarPorDistribuidor(int distribuidorId){
        return videojuegoRepository.buscarPorDistribuidor(distribuidorId);
    }

    public List<Videojuego> buscar(String consulta){
        return videojuegoRepository.buscar(consulta);
    }
}
