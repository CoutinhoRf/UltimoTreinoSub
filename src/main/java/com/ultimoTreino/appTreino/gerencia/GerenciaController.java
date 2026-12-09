package com.ultimoTreino.appTreino.gerencia;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/gerencias")
public class GerenciaController {

    @Autowired
    private GerenciaService gerenciaService;

    @GetMapping
    public List<Gerencia> listarTodas() {
        return gerenciaService.listarTodas();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Gerencia criar(@RequestBody GerenciasDto gerencia,
                          @AuthenticationPrincipal Jwt jwt) {
        System.out.println(jwt.getClaimAsStringList("https://social-insper.com/roles"));
        return gerenciaService.criar(gerencia);
    }

    @GetMapping("/{id}")
    public Gerencia buscarPorId(@PathVariable Integer id) {
        return gerenciaService.buscarPorId(id);
    }
}
