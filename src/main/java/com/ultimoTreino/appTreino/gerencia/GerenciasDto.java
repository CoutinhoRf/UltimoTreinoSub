package com.ultimoTreino.appTreino.gerencia;

import lombok.*;

import java.time.LocalDate;
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GerenciasDto {
    private String emailGerenciador;
    private LocalDate dataGerenciação;
    private String avliadoEmail;
    private String comentarios;


}
