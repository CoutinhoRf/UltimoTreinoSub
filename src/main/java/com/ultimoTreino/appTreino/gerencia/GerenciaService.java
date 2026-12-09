package com.ultimoTreino.appTreino.gerencia;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class GerenciaService {

    @Autowired
    private GerenciaRepository emprestaRepository;

    public List<Gerencia> listarTodas() {
        return emprestaRepository.findAll();
    }

    public Gerencia criar(GerenciasDto dto) {
        return emprestaRepository.save(Gerencia.fromDto(dto));
    }


    public Gerencia buscarPorId(Integer id) {
        return emprestaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException());
    }
}
