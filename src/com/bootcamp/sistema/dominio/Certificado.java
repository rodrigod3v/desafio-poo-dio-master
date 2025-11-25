package com.bootcamp.sistema.dominio;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * Classe que representa um certificado de conclusão de bootcamp.
 * Demonstra ENCAPSULAMENTO através de atributos privados e métodos públicos.
 */
public class Certificado {
    private String codigoCertificado;
    private Dev dev;
    private Bootcamp bootcamp;
    private LocalDate dataEmissao;
    private double xpTotal;

    public Certificado(Dev dev, Bootcamp bootcamp) {
        this.dev = dev;
        this.bootcamp = bootcamp;
        this.dataEmissao = LocalDate.now();
        this.xpTotal = dev.calcularTotalXp();
        this.codigoCertificado = gerarCodigoCertificado();
    }

    /**
     * Gera um código único para o certificado usando UUID.
     * @return Código do certificado
     */
    private String gerarCodigoCertificado() {
        String uuid = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        return "CERT-" + uuid;
    }

    public String getCodigoCertificado() {
        return codigoCertificado;
    }

    public Dev getDev() {
        return dev;
    }

    public Bootcamp getBootcamp() {
        return bootcamp;
    }

    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    public double getXpTotal() {
        return xpTotal;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return "\n╔════════════════════════════════════════════════════════════╗" +
               "\n║              CERTIFICADO DE CONCLUSÃO                     ║" +
               "\n╠════════════════════════════════════════════════════════════╣" +
               "\n║ Código: " + String.format("%-48s", codigoCertificado) + "║" +
               "\n║ Desenvolvedor: " + String.format("%-43s", dev.getNome()) + "║" +
               "\n║ Bootcamp: " + String.format("%-48s", bootcamp.getNome()) + "║" +
               "\n║ Data de Emissão: " + String.format("%-41s", dataEmissao.format(formatter)) + "║" +
               "\n║ XP Total Conquistado: " + String.format("%-36s", String.format("%.0f XP", xpTotal)) + "║" +
               "\n╚════════════════════════════════════════════════════════════╝";
    }
}
