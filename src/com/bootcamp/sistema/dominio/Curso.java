package com.bootcamp.sistema.dominio;

import com.bootcamp.sistema.enums.NivelDificuldade;

/**
 * Classe que representa um curso.
 * Demonstra HERANÇA ao estender Conteudo e POLIMORFISMO ao implementar calcularXp().
 */
public class Curso extends Conteudo {

    private int cargaHoraria;
    private NivelDificuldade nivelDificuldade;

    public Curso() {
        this.nivelDificuldade = NivelDificuldade.INICIANTE; // Padrão
    }

    public Curso(String titulo, String descricao, int cargaHoraria, NivelDificuldade nivelDificuldade) {
        super(titulo, descricao);
        setCargaHoraria(cargaHoraria);
        this.nivelDificuldade = nivelDificuldade != null ? nivelDificuldade : NivelDificuldade.INICIANTE;
    }

    /**
     * Calcula XP do curso considerando carga horária e nível de dificuldade.
     * Demonstra POLIMORFISMO - implementação específica para Curso.
     * @return XP calculado
     */
    @Override
    public double calcularXp() {
        return XP_PADRAO * cargaHoraria * nivelDificuldade.getMultiplicadorXp();
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        if (cargaHoraria <= 0) {
            throw new IllegalArgumentException("Carga horária deve ser maior que zero");
        }
        this.cargaHoraria = cargaHoraria;
    }

    public NivelDificuldade getNivelDificuldade() {
        return nivelDificuldade;
    }

    public void setNivelDificuldade(NivelDificuldade nivelDificuldade) {
        this.nivelDificuldade = nivelDificuldade != null ? nivelDificuldade : NivelDificuldade.INICIANTE;
    }

    @Override
    public String toString() {
        return "Curso{" +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", cargaHoraria=" + cargaHoraria + "h" +
                ", nivel=" + nivelDificuldade.getDescricao() +
                ", XP=" + String.format("%.0f", calcularXp()) +
                '}';
    }
}
