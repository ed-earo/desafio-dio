package br.com.dio.desafio.dominio;

import java.time.LocalDate;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Bootcamp {
    private String nome;
    private String descricao;
    private final LocalDate dataInicial = LocalDate.now();
    private final LocalDate dataFinal = dataInicial.plusDays(45);
    private Set<Dev> devsInscritos = new HashSet<>();
    private Set<Conteudo> conteudos = new LinkedHashSet<>();

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDate getDataInicial() { return dataInicial; }
    public LocalDate getDataFinal() { return dataFinal; }

    public void adicionarConteudo(Conteudo conteudo) { this.conteudos.add(conteudo); }

    public Set<Dev> getDevsInscritos() { return Collections.unmodifiableSet(devsInscritos); }
    public void inscreverDev(Dev dev) { this.devsInscritos.add(dev); }

    public Set<Conteudo> getConteudos() { return Collections.unmodifiableSet(conteudos); }

    public boolean isAtivo() { return LocalDate.now().isBefore(dataFinal); }

    @Override
    public String toString() {
        return "Bootcamp{" +
                "nome='" + nome + '\'' +
                ", descricao='" + descricao + '\'' +
                ", dataInicial=" + dataInicial +
                ", dataFinal=" + dataFinal +
                ", conteudos=" + conteudos.size() +
                ", devsInscritos=" + devsInscritos.size() +
                '}';
    }
}