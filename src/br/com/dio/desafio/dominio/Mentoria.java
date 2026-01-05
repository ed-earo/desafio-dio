package br.com.dio.desafio.dominio;

import java.time.LocalDate;

public class Mentoria extends Conteudo {
    private LocalDate data;

    @Override
    public double calcularXp() { return XP_PADRAO + 20d; }

    public LocalDate getData() { return data; }

    public void setData(LocalDate data) {
        if(data == null) throw new IllegalArgumentException("Data da mentoria não pode ser nula");
        this.data = data;
    }

    @Override
    public String toString() {
        return "Mentoria{" +
                "titulo='" + getTitulo() + '\'' +
                ", descricao='" + getDescricao() + '\'' +
                ", data=" + data +
                '}';
    }
}