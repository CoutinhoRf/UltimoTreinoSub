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
    private String emailGerenciador;
    private String avliadoEmail;
    private String comentarios;
    private LocalDate dataGerenciação;

    public static Gerencia fromDto(GerenciasDto dto) {
        Gerencia jogo = new Gerencia();
        jogo.setEmailGerenciador(dto.getEmailGerenciador());
        jogo.setAvliadoEmail(dto.getAvliadoEmail());
        jogo.setComentarios(dto.getComentarios());
        jogo.setDataGerenciação(dto.getDataGerenciação());
        return jogo;
    }
}
