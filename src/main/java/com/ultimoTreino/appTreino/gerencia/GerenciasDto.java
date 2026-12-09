package com.ultimoTreino.appTreino.gerencia;

import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GerenciasDto {
    private String titulo;
    private LocalDate dataGerenciação;
    private String avliadoEmail;
    private String descricao;
    private String prioridade;


}
