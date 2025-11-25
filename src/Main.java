import com.bootcamp.sistema.dominio.*;
import com.bootcamp.sistema.enums.NivelDificuldade;
import com.bootcamp.sistema.util.RankingUtil;

import java.time.LocalDate;

/**
 * Classe principal que demonstra o sistema de Bootcamp.
 * 
 * Este projeto demonstra os 4 pilares da Programação Orientada a Objetos:
 * 
 * 1. ABSTRAÇÃO: Classe abstrata Conteudo define comportamento comum
 * 2. ENCAPSULAMENTO: Atributos privados com getters/setters
 * 3. HERANÇA: Curso e Mentoria herdam de Conteudo
 * 4. POLIMORFISMO: Método calcularXp() implementado de forma diferente em cada
 * classe
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("════════════════════════════════════════════════════════════");
        System.out.println("        SISTEMA DE GERENCIAMENTO DE BOOTCAMP - POO         ");
        System.out.println("════════════════════════════════════════════════════════════\n");

        // ========== CRIANDO CURSOS COM DIFERENTES NÍVEIS ==========
        System.out.println("📚 Criando cursos...\n");

        Curso cursoJavaBasico = new Curso(
                "Java Fundamentos",
                "Aprenda os conceitos básicos de Java",
                8,
                NivelDificuldade.INICIANTE);

        Curso cursoJavaAvancado = new Curso(
                "Java Avançado - Spring Boot",
                "Desenvolvimento de APIs REST com Spring Boot",
                12,
                NivelDificuldade.AVANCADO);

        Curso cursoJavaScript = new Curso(
                "JavaScript Moderno",
                "ES6+, Promises, Async/Await e mais",
                10,
                NivelDificuldade.INTERMEDIARIO);

        Curso cursoArquitetura = new Curso(
                "Arquitetura de Software",
                "Design Patterns e Clean Architecture",
                15,
                NivelDificuldade.EXPERT);

        // ========== CRIANDO MENTORIAS ==========
        Mentoria mentoriaCarreira = new Mentoria(
                "Mentoria: Carreira em Tecnologia",
                "Como se destacar no mercado de desenvolvimento",
                LocalDate.now().plusDays(7));

        Mentoria mentoriaCodigo = new Mentoria(
                "Mentoria: Boas Práticas de Código",
                "Clean Code e refatoração",
                LocalDate.now().plusDays(14));

        // ========== CRIANDO BOOTCAMP ==========
        System.out.println("🎓 Criando bootcamp...\n");

        Bootcamp bootcamp = new Bootcamp(
                "Bootcamp Java Full Stack Developer",
                "Bootcamp completo para formação de desenvolvedores Java Full Stack");

        // Adicionando conteúdos ao bootcamp
        bootcamp.adicionarConteudo(cursoJavaBasico);
        bootcamp.adicionarConteudo(cursoJavaAvancado);
        bootcamp.adicionarConteudo(cursoJavaScript);
        bootcamp.adicionarConteudo(cursoArquitetura);
        bootcamp.adicionarConteudo(mentoriaCarreira);
        bootcamp.adicionarConteudo(mentoriaCodigo);

        System.out.println("✓ Bootcamp criado: " + bootcamp.getNome());
        System.out.println("  Total de conteúdos: " + bootcamp.getConteudos().size());
        System.out.println("  XP total disponível: " + String.format("%.0f XP", bootcamp.calcularXpTotal()));
        System.out.println();

        // ========== CRIANDO DESENVOLVEDORES ==========
        System.out.println("👨‍💻 Criando desenvolvedores...\n");

        Dev devAna = new Dev("Ana Silva");
        Dev devCarlos = new Dev("Carlos Santos");
        Dev devBeatriz = new Dev("Beatriz Oliveira");

        // ========== INSCREVENDO NO BOOTCAMP ==========
        System.out.println("📝 Inscrevendo desenvolvedores no bootcamp...\n");

        devAna.inscreverBootcamp(bootcamp);
        devCarlos.inscreverBootcamp(bootcamp);
        devBeatriz.inscreverBootcamp(bootcamp);

        // ========== PROGRESSO DE ANA (COMPLETA TUDO) ==========
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📊 Progresso de " + devAna.getNome());
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        // Ana completa todos os conteúdos
        for (int i = 0; i < 6; i++) {
            devAna.progredir();
        }

        System.out.println("\n📈 Status de " + devAna.getNome() + ":");
        System.out.println("  Conteúdos concluídos: " + devAna.getConteudosConcluidos().size());
        System.out.println("  XP Total: " + String.format("%.0f", devAna.calcularTotalXp()));
        System.out.println("  Nível: " + devAna.getNivel().getDescricao());

        // Ana conclui o bootcamp e recebe certificado
        Certificado certAna = devAna.concluirBootcamp(bootcamp);
        if (certAna != null) {
            System.out.println(certAna);
        }

        // ========== PROGRESSO DE CARLOS (PARCIAL) ==========
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📊 Progresso de " + devCarlos.getNome());
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        // Carlos completa apenas 4 conteúdos
        for (int i = 0; i < 4; i++) {
            devCarlos.progredir();
        }

        System.out.println("\n📈 Status de " + devCarlos.getNome() + ":");
        System.out.println("  Conteúdos concluídos: " + devCarlos.getConteudosConcluidos().size());
        System.out.println("  Conteúdos restantes: " + devCarlos.getConteudosInscritos().size());
        System.out.println("  XP Total: " + String.format("%.0f", devCarlos.calcularTotalXp()));
        System.out.println("  Nível: " + devCarlos.getNivel().getDescricao());

        // Carlos tenta concluir bootcamp (não vai conseguir)
        devCarlos.concluirBootcamp(bootcamp);

        // ========== PROGRESSO DE BEATRIZ (MÍNIMO) ==========
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("📊 Progresso de " + devBeatriz.getNome());
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n");

        // Beatriz completa apenas 2 conteúdos
        devBeatriz.progredir();
        devBeatriz.progredir();

        System.out.println("\n📈 Status de " + devBeatriz.getNome() + ":");
        System.out.println("  Conteúdos concluídos: " + devBeatriz.getConteudosConcluidos().size());
        System.out.println("  XP Total: " + String.format("%.0f", devBeatriz.calcularTotalXp()));
        System.out.println("  Nível: " + devBeatriz.getNivel().getDescricao());

        // ========== EXIBINDO RANKING ==========
        System.out.println("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        System.out.println("🏆 RANKING FINAL");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");

        RankingUtil.exibirRanking(bootcamp.getDevsInscritos());

        // ========== DEMONSTRAÇÃO DOS CONCEITOS POO ==========
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║              CONCEITOS POO DEMONSTRADOS                    ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║ ✓ ABSTRAÇÃO: Classe Conteudo abstrai comportamento comum  ║");
        System.out.println("║ ✓ ENCAPSULAMENTO: Atributos privados com validações       ║");
        System.out.println("║ ✓ HERANÇA: Curso e Mentoria herdam de Conteudo            ║");
        System.out.println("║ ✓ POLIMORFISMO: calcularXp() implementado diferentemente  ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
