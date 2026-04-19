package com.example.sistema_estudantes.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


//Com a anotação @Data o Lombok cria os Getters e Setters durante a compilação, sem necessidade de declaração
@Data
@AllArgsConstructor //Cria o construtor da classe
@NoArgsConstructor  //Cria o construtor, só que vazio, necessário para algumas bibliotecas do Spring
public class Estudante  {
    private Long id;
    private String nome;
    private String matricula;
    private String curso;
    private double valorMensalidade;
}
