package com.bootcamp.sistema.enums;

/**
 * Enum que representa os níveis de experiência de um desenvolvedor.
 * O nível é determinado pela quantidade total de XP acumulado.
 */
public enum NivelDev {
    JUNIOR("Júnior", 0, 100),
    PLENO("Pleno", 101, 300),
    SENIOR("Sênior", 301, 600),
    ESPECIALISTA("Especialista", 601, Double.MAX_VALUE);

    private final String descricao;
    private final double xpMinimo;
    private final double xpMaximo;

    NivelDev(String descricao, double xpMinimo, double xpMaximo) {
        this.descricao = descricao;
        this.xpMinimo = xpMinimo;
        this.xpMaximo = xpMaximo;
    }

    public String getDescricao() {
        return descricao;
    }

    public double getXpMinimo() {
        return xpMinimo;
    }

    public double getXpMaximo() {
        return xpMaximo;
    }

    /**
     * Calcula o nível do desenvolvedor baseado no XP total.
     * @param xpTotal XP total acumulado
     * @return NivelDev correspondente ao XP
     */
    public static NivelDev calcularNivel(double xpTotal) {
        for (NivelDev nivel : values()) {
            if (xpTotal >= nivel.xpMinimo && xpTotal <= nivel.xpMaximo) {
                return nivel;
            }
        }
        return JUNIOR; // Fallback
    }

    @Override
    public String toString() {
        return descricao;
    }
}
