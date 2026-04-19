# Projeto: sistema_estudantes

Projeto individual desenvolvido em **Spring Boot** para a criação de uma API REST de consulta de estudantes e cursos.

---

# Endpoints Disponíveis

* `GET /api/sistema/info`
* `GET /api/cursos`
* `GET /api/cursos/{id}`
* `GET /api/estudantes/{matricula}`
* `GET /api/estudantes/desconto/{id}/{bonus}` Neste caso bonús é a porcentagem.

---

# Como Executar o Projeto

1. **Configuração Inicial**: Certifique-se de ter o JDK 21 instalado. O projeto utiliza Maven Wrapper, dispensando instalação manual do Maven.
2. **Execução**: Abra o projeto no IntelliJ IDEA e execute a classe `SistemaEstudantesApplication.java` (localizada em `src/main/java/com/example/sistema_estudantes/`).
3. **Acesso**: Por padrão, a aplicação inicia na porta **8080**.
4. **Particularidades**: Os dados estão configurados como *hardcoded* (em memória), portanto, nenhuma configuração de banco de dados externo é necessária para esta etapa.

---

# Exemplos de Uso (URLs)

* **Info do Sistema**: `http://localhost:8080/api/sistema/info`
* **Listar Cursos**: `http://localhost:8080/api/cursos`
* **Curso por ID**: `http://localhost:8080/api/cursos/1`
* **Consultar Estudante**: `http://localhost:8080/api/estudantes/20233838`
* **Calcular Desconto**: `http://localhost:8080/api/estudantes/desconto/{id}/{bonus}`

---

# Autor

Projeto desenvolvido por **Igor Daniel Wappler de Farias** (Matrícula: **20233838**) como atividade acadêmica para a disciplina de Desenvolvimento de Software como Serviço.