package com.bootcamp.sistema.dominio;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Classe que representa uma mentoria.
 * Demonstra HERANÇA ao estender Conteudo e POLIMORFISMO ao implementar calcularXp().
 */
public class Mentoria extends Conteudo {

    private LocalDate data;

    public Mentoria() {
    }

    public Mentoria(String titulo, String descricao, LocalDate data) {
        super(titulo, descricao);
        setData(data);
    }

    /**
     * Calcula XP da mentoria com bônus fixo.
     * Demonstra POLIMORFISMO - implementação específica para Mentoria.
     * @return XP calculado
     */
    @Override
    public double calcularXp() {
        return XP_PADRAO + 30d;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        if (data == null) {
            throw new IllegalArgumentException("Data não pode ser nula");
        }
        this.data = data;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "Mentoria{" +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", data=" + data.format(formatter) +
                ", XP=" + String.format("%.0f", calcularXp()) +
                '}';
    }
}
