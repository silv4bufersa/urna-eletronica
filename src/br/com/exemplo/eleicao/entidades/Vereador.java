package br.com.exemplo.eleicao.entidades;

public class Vereador extends Politico {

    /**
     * Construtor que repassa os dados para a classe pai (Politico).
     */
    public Vereador(String nome, Partido partido, int numeroCandidato) {
        super(nome, partido, numeroCandidato);
    }

    /**
     * Implementação do método abstrato obrigatório.
     */
    @Override
    public String getCargo() {
        return "Vereador";
    }
}