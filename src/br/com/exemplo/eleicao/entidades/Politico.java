package br.com.exemplo.eleicao.entidades;

import br.com.exemplo.eleicao.interfaces.Candidato;

/**
 * CLASSE ABSTRATA que serve como molde para todos os políticos.
 * Ela não pode ser instanciada diretamente ("new Politico() dá erro").
 * Ela já implementa o comportamento padrão de um candidato.
 */
public abstract class Politico implements Candidato {

    protected String nome;
    protected Partido partido;
    protected int numeroCandidato;
    protected int totalVotos;

    /**
     * Construtor para inicializar os dados de um político.
     * O total de votos é inicializado como 0.
     */
    public Politico(String nome, Partido partido, int numeroCandidato) {
        this.nome = nome;
        this.partido = partido;
        this.numeroCandidato = numeroCandidato;
        this.totalVotos = 0;
    }

    /*
     * == Implementação da Interface Candidato ==
     * Agora, vamos implementar os métodos exigidos pelo contrato "Candidato"
     */
    @Override
    public int getNumeroCandidato() {
        return this.numeroCandidato;
    }

    @Override
    public void receberVoto() {
        this.totalVotos++;
    }

    @Override
    public int getTotalVotos() {
        return this.totalVotos;
    }

    @Override
    public void exibirDados() {
        System.out.println("Nome: " + this.nome);
        System.out.println("Partido: " + this.partido.getNome() + " (" + this.partido.getSigla() + ")");
        System.out.println("Número: " + this.numeroCandidato);
        // A mágica acontece aqui: chamamos um método que AINDA NÃO EXISTE.
        // As classes filhas serão OBRIGADAS a criá-lo.
        System.out.println("Cargo: " + getCargo());
    }

    /*
     * == Método Abstrato ==
     * Este é o método que as classes filhas (Prefeito, Vereador)
     * serão forçadas a implementar.
     */
    public abstract String getCargo();
}