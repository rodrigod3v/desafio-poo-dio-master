package com.bootcamp.sistema.dominio;

/**
 * Classe abstrata que representa um conteúdo genérico.
 * Demonstra ABSTRAÇÃO ao definir comportamento comum e POLIMORFISMO
 * através do método abstrato calcularXp() que será implementado pelas subclasses.
 */
public abstract class Conteudo {

    protected static final double XP_PADRAO = 15d;

    private String titulo;
    private String descricao;

    protected Conteudo() {
    }

    protected Conteudo(String titulo, String descricao) {
        setTitulo(titulo);
        setDescricao(descricao);
    }

    /**
     * Método abstrato que deve ser implementado pelas classes filhas.
     * Demonstra POLIMORFISMO - cada tipo de conteúdo calcula XP de forma diferente.
     * @return XP calculado para o conteúdo
     */
    public abstract double calcularXp();

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio");
        }
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        if (descricao == null || descricao.trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição não pode ser vazia");
        }
        this.descricao = descricao;
    }
}
