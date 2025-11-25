package com.bootcamp.sistema.dominio;

import com.bootcamp.sistema.enums.NivelDev;

import java.util.*;

/**
 * Classe que representa um desenvolvedor.
 * Demonstra ENCAPSULAMENTO através de atributos privados e métodos públicos.
 */
public class Dev {
    private String nome;
    private Set<Conteudo> conteudosInscritos = new LinkedHashSet<>();
    private Set<Conteudo> conteudosConcluidos = new LinkedHashSet<>();
    private Set<Certificado> certificados = new LinkedHashSet<>();

    public Dev() {
    }

    public Dev(String nome) {
        setNome(nome);
    }

    /**
     * Inscreve o desenvolvedor em um bootcamp.
     * 
     * @param bootcamp Bootcamp para inscrição
     */
    public void inscreverBootcamp(Bootcamp bootcamp) {
        this.conteudosInscritos.addAll(bootcamp.getConteudos());
        bootcamp.getDevsInscritos().add(this);
    }

    /**
     * Progride para o próximo conteúdo, movendo-o de inscritos para concluídos.
     */
    public void progredir() {
        Optional<Conteudo> conteudo = this.conteudosInscritos.stream().findFirst();
        if (conteudo.isPresent()) {
            this.conteudosConcluidos.add(conteudo.get());
            this.conteudosInscritos.remove(conteudo.get());
            System.out.println("✓ " + nome + " concluiu: " + conteudo.get().getTitulo());
        } else {
            System.err.println("✗ " + nome + " não está matriculado em nenhum conteúdo!");
        }
    }

    /**
     * Calcula o XP total acumulado pelo desenvolvedor.
     * Utiliza Stream API para demonstrar programação funcional.
     * 
     * @return XP total
     */
    public double calcularTotalXp() {
        return this.conteudosConcluidos
                .stream()
                .mapToDouble(Conteudo::calcularXp)
                .sum();
    }

    /**
     * Retorna o nível atual do desenvolvedor baseado no XP total.
     * 
     * @return NivelDev atual
     */
    public NivelDev getNivel() {
        return NivelDev.calcularNivel(calcularTotalXp());
    }

    /**
     * Conclui um bootcamp e gera certificado se todos os conteúdos foram
     * concluídos.
     * 
     * @param bootcamp Bootcamp a ser concluído
     * @return Certificado gerado ou null se não concluiu todos os conteúdos
     */
    public Certificado concluirBootcamp(Bootcamp bootcamp) {
        // Verifica se todos os conteúdos do bootcamp foram concluídos
        boolean todosConteudosConcluidos = bootcamp.getConteudos().stream()
                .allMatch(conteudo -> this.conteudosConcluidos.contains(conteudo));

        if (todosConteudosConcluidos) {
            Certificado certificado = new Certificado(this, bootcamp);
            this.certificados.add(certificado);
            System.out.println("🎓 Parabéns " + nome + "! Você concluiu o bootcamp: " + bootcamp.getNome());
            return certificado;
        } else {
            System.out.println("⚠ " + nome + " ainda não concluiu todos os conteúdos do bootcamp.");
            return null;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome não pode ser vazio");
        }
        this.nome = nome;
    }

    public Set<Conteudo> getConteudosInscritos() {
        return conteudosInscritos;
    }

    public void setConteudosInscritos(Set<Conteudo> conteudosInscritos) {
        this.conteudosInscritos = conteudosInscritos;
    }

    public Set<Conteudo> getConteudosConcluidos() {
        return conteudosConcluidos;
    }

    public void setConteudosConcluidos(Set<Conteudo> conteudosConcluidos) {
        this.conteudosConcluidos = conteudosConcluidos;
    }

    public Set<Certificado> getCertificados() {
        return certificados;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Dev dev = (Dev) o;
        return Objects.equals(nome, dev.nome) && Objects.equals(conteudosInscritos, dev.conteudosInscritos)
                && Objects.equals(conteudosConcluidos, dev.conteudosConcluidos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, conteudosInscritos, conteudosConcluidos);
    }
}
