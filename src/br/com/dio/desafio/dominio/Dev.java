package br.com.dio.desafio.dominio;

import java.util.LinkedHashSet;
import java.util.Optional;
import java.util.Set;

public class Dev {
    private String nome;
    private Set<Conteudo> conteudosInscritos = new LinkedHashSet<>();
    private Set<Conteudo> conteudosConcluidos = new LinkedHashSet<>();

    public void inscreverBootcamp(Bootcamp bootcamp){
        this.conteudosInscritos.addAll(bootcamp.getConteudos());
        bootcamp.inscreverDev(this);
    }

    public void progredir(){
        Optional<Conteudo> conteudo = this.conteudosInscritos.stream().findFirst();
        if(conteudo.isPresent()){
            this.conteudosConcluidos.add(conteudo.get());
            this.conteudosInscritos.remove(conteudo.get());
            System.out.println("Parabéns! Você concluiu: " + conteudo.get().getTitulo());
        } else {
            System.err.println("Você não está matriculado em nenhum conteúdo!");
        }
    }

    public double calcularXp(){
        return this.conteudosConcluidos.stream().mapToDouble(Conteudo::calcularXp).sum();
    }

    public Nivel getNivel(){
        double xp = calcularXp();
        if(xp >= Nivel.SENIOR.getXpMinimo()) return Nivel.SENIOR;
        if(xp >= Nivel.PLENO.getXpMinimo()) return Nivel.PLENO;
        return Nivel.JUNIOR;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Set<Conteudo> getConteudosInscritos() { return conteudosInscritos; }
    public Set<Conteudo> getConteudosConcluidos() { return conteudosConcluidos; }

    @Override
    public String toString() {
        return "Dev{" +
                "nome='" + nome + '\'' +
                ", XP=" + calcularXp() +
                ", Nivel=" + getNivel() +
                ", Conteúdos Inscritos=" + conteudosInscritos +
                ", Conteúdos Concluídos=" + conteudosConcluidos +
                '}';
    }
}