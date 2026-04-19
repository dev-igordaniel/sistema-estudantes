package com.example.sistema_estudantes.service;


import com.example.sistema_estudantes.model.Estudante;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

@Service
public class EstudanteService {

    //Lista fixa de cursos
    private final List<String> cursos = Arrays.asList(
            "Engenharia de Software",
            "Ciência da Computação",
            "Sistemas de Informação",
            "Análise e Desenvolvimento de Sistemas",
            "Medicina"
    );

    //Lista de estudantes padrão (para teste)
    private final List<Estudante> estudantes = new ArrayList<>(Arrays.asList(
            new Estudante(1L, "Igor Daniel", "2023001", "Engenharia de Software", 1200.0),
            new Estudante(2L, "Ana Silva", "2023002", "Ciência da Computação", 1100.0),
            new Estudante(3L, "Carlos Oliveira", "2023003", "Sistemas de Informação", 1000.0)
    ));


    // endpoints


    // /cursos
    public List<String> listarCursos() {
        return cursos;
    }


    // /cursos/{id}
    public String buscarCursoPorId(Integer id) {
        // Como é lista, acessamos pelo índice (0, 1, 2...)
        if (id >= 0 && id < cursos.size()) {
            return cursos.get(id);
        }
        return "Curso não encontrado para o ID: " + id;
    }


    // /estudantes/{matricula}
    public Estudante buscarPorMatricula(String matricula) {
        // Percorre a lista de estudantes procurando a matrícula
        for (Estudante e : estudantes) {
            if (e.getMatricula().equals(matricula)) {
                return e;
            }
        }
        // Se não achar, retorna um estudante "vazio" ou nulo
        return null;
    }



    // /estudantes/desconto/{id}
    public String calcularDesconto(Long id, double bonus) {
        for (Estudante e : estudantes) {
            if (e.getId().equals(id)) {
                double valorOriginal = e.getValorMensalidade();
                // A conta: Valor - (Valor * (Porcentagem / 100))
                double valorFinal = valorOriginal - (valorOriginal * (bonus / 100));

                return "O aluno " + e.getNome() +
                        " com a mensalidade de R$ " + valorOriginal +
                        " com um desconto de " + bonus + "% " +
                        "ficará com o valor mensal de: R$ " + valorFinal;
            }
        }
        return "Estudante com ID " + id + " não encontrado.";
    }






}
