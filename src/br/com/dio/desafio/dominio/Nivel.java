package br.com.dio.desafio.dominio;

public enum Nivel {
    JUNIOR(0), PLENO(100), SENIOR(300);

    private final double xpMinimo;

    Nivel(double xpMinimo) { this.xpMinimo = xpMinimo; }

    public double getXpMinimo() { return xpMinimo; }
}