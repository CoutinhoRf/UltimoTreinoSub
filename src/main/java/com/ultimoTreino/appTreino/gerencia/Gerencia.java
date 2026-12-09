package com.ultimoTreino.appTreino.gerencia;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
public class Gerencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String titulo;
    private String prioridade;
    private String avliadoEmail;
    private String descricao;
    private LocalDate dataGerenciação;

    public static Gerencia fromDto(GerenciasDto dto) {
        Gerencia jogo = new Gerencia();
        jogo.setTitulo(dto.getTitulo());
        jogo.setAvliadoEmail(dto.getAvliadoEmail());
        jogo.setDescricao(dto.getDescricao());
        jogo.setDataGerenciação(dto.getDataGerenciação());
        jogo.setPrioridade(dto.getPrioridade());
        return jogo;
    }
}
