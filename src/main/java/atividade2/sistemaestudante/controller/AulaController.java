package atividade2.sistemaestudante.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
public class AulaController {

//    Endpoint 1: Informações do Sistema
//    Rota: /api/sistema/info
//    Método: GET
//    Retorno: Informações sobre o sistema (nome, versão, data/hora, status: "operacional"

    @GetMapping("/api/sistema/info")
    public String info() {

        String javaVersion = System.getProperty("java.version");
        LocalDateTime dataehora = LocalDateTime.now();

        return """
                ================================
                     INFORMAÇÕES DO SISTEMA
                ================================
                Nome              : Breno Antonioli
                Versão do Java    : %s
                Versão do sistema : v1.0
                Data e Hora Atual : %s
                Status            : Operacional
                ================================
                """.formatted(javaVersion, dataehora);
    }

//    Endpoint 2: Listar Cursos Disponíveis
//    Rota: /api/cursos
//    Método: GET
//    Retorno: Lista com pelo menos 5 cursos disponíveis (pode ser texto simples ou formatado)
//    Exemplos: "Engenharia de Software", "Ciência da Computação", "Sistemas de Informação", etc.

    @GetMapping("/api/cursos")
    public String cursos() {
        return """
                ============================================
                         CURSOS FACULDADE DONADUZZI
                ============================================
                Análise e Desenvolvimento de Sistemas
                Ciência de Dados
                Engenharia de Software
                Farmácia
                Engenharia de Bioprocessos e Biotecnologia
                ============================================
                """;
    }

//    Endpoint 3: Buscar Curso por ID
//    Rota: /api/cursos/{id}
//    Método: GET
//    Retorno: Nome do curso correspondente ao ID fornecido
//    Deve ter pelo menos 5 cursos cadastrados (hardcoded)
//    Exemplo: /api/cursos/1 retorna "Engenharia de Software
    @GetMapping("/api/cursos/{id}")
    public String cursos(@PathVariable String id) {
        switch (id) {
            case "1":
                return "Análise e Desenvolvimento de Sistemas";

            case "2":
                return "Ciência de Dados";

            case "3":
                return "Engenharia de Software";

            case "4":
                return "Farmácia";

            case "5":
                return "Engenharia de Bioprocessos e Biotecnologia";

            default:
                return "Opção inválida";
        }
    }

//    Endpoint 4: Informações de Estudante por Matrícula
//    Rota: /api/estudantes/{matricula}
//    Método: GET
//    Retorno: Informações do estudante (pode ser texto formatado contendo: matrícula, nome fictício, curso, semestre)
//    Deve ter pelo menos 3 estudantes cadastrados (hardcoded)
//    Exemplo: /api/estudantes/2024001 retorna informações formatadas do aluno

    @GetMapping("/api/estudantes/{matricula}")
    public String estudantes(@PathVariable String matricula) {

        if (matricula.equals("1")) {
            return """
                ================================
                     INFORMAÇÕES DO ALUNO
                ================================
                Matricula : 20246796
                Nome      : Breno Antonioli
                Curso     : ADS
                Semestre  : 3°
                ================================
                """;
        } else if (matricula.equals("2")) {
            return """
                ================================
                     INFORMAÇÕES DO ALUNO
                ================================
                Matricula : 20210704
                Nome      : Isabela Muller
                Curso     : Arquitetura
                Semestre  : 9°
                ================================
                """;
        } else if (matricula.equals("3")) {
            return """
                ================================
                     INFORMAÇÕES DO ALUNO
                ================================
                Matricula : 20238906
                Nome      : Joraci Antonioli
                Curso     : Téc. em Radiografia
                Semestre  : Finalizado
                ================================
                """;
        } else {
            return "Opção inválida";
        }
    }
}
