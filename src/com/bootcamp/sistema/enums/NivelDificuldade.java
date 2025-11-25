package com.bootcamp.sistema.enums;

/**
 * Enum que representa os níveis de dificuldade dos cursos.
 * Cada nível possui um multiplicador de XP que afeta o cálculo de experiência.
 */
public enum NivelDificuldade {
    INICIANTE("Iniciante", 1.0),
    INTERMEDIARIO("Intermediário", 1.5),
    AVANCADO("Avançado", 2.0),
    EXPERT("Expert", 2.5);

    private final String descricao;
    private final double multiplicadorXp;

    NivelDificuldade(String descricao, double multiplicadorXp) {
        this.descricao = descricao;
        this.multiplicadorXp = multiplicadorXp;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getMultiplicadorXp() {
        return multiplicadorXp;
    }

    @Override
    public String toString() {
        return descricao + " (XP x" + multiplicadorXp + ")";
    }
}
