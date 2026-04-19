package com.example.sistema_estudantes.controller;

import com.example.sistema_estudantes.model.Estudante;
import com.example.sistema_estudantes.service.EstudanteService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class SistemaController {

    //importando a classe Service
    private EstudanteService estudanteService = new EstudanteService();
                                    /* isso pode ser substituido por:
    @Autowired
    private EstudanteService estudanteService;    */


    //declaração dos endpoints
    @GetMapping
    public String paginaInicial() {
        return "Bem-vindo à API Sistema de Estudantes. Use os endpoints /api/cursos ou /api/sistema/info para navegar.";
    }

    @GetMapping("/sistema/info")
    public Map<String, Object> getInfo(){
        return Map.of(
                "nome", "Sistema de Estudantes",
                "versao", "1.0.0",
                "data_hora", LocalDateTime.now(),
                "status", "operacional"
        );
    }

    @GetMapping("/cursos")
    public Collection<String> listarCursos() {
        return estudanteService.listarCursos();
    }

    @GetMapping("/cursos/{id}")
    public String buscarCurso(@PathVariable Integer id) {
        return estudanteService.buscarCursoPorId(id);
    }

    @GetMapping("/estudantes/{matricula}")
    public Estudante buscarEstudante(@PathVariable String matricula) {
        return estudanteService.buscarPorMatricula(matricula);
    }

    @GetMapping("/estudantes/desconto/{id}/{bonus}")
    public String calcularDesconto(@PathVariable Long id, @PathVariable double bonus) {
        return estudanteService.calcularDesconto(id, bonus);
    }

}

