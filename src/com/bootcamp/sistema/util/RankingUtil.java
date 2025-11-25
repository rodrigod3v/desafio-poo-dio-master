package com.bootcamp.sistema.util;

import com.bootcamp.sistema.dominio.Dev;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

/**
 * Classe utilitária para gerenciar ranking de desenvolvedores.
 * Demonstra uso de métodos estáticos e Stream API.
 */
public class RankingUtil {

    /**
     * Gera uma lista de desenvolvedores ordenada por XP (decrescente).
     * 
     * @param devs Set de desenvolvedores
     * @return Lista ordenada por XP
     */
    public static List<Dev> gerarRanking(Set<Dev> devs) {
        List<Dev> ranking = new ArrayList<>(devs);
        ranking.sort(Comparator.comparingDouble(Dev::calcularTotalXp).reversed());
        return ranking;
    }

    /**
     * Exibe o ranking de desenvolvedores formatado.
     * 
     * @param devs Set de desenvolvedores
     */
    public static void exibirRanking(Set<Dev> devs) {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║                  RANKING DE DESENVOLVEDORES                ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");

        List<Dev> ranking = gerarRanking(devs);

        if (ranking.isEmpty()) {
            System.out.println("║  Nenhum desenvolvedor cadastrado                          ║");
        } else {
            int posicao = 1;
            for (Dev dev : ranking) {
                String emoji = posicao == 1 ? "🥇" : posicao == 2 ? "🥈" : posicao == 3 ? "🥉" : "  ";
                String linha = String.format("║ %s %dº - %-25s | Nível: %-12s | XP: %-6.0f ║",
                        emoji,
                        posicao,
                        dev.getNome(),
                        dev.getNivel().getDescricao(),
                        dev.calcularTotalXp());
                System.out.println(linha);
                posicao++;
            }
        }

        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}
