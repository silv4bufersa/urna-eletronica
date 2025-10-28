package br.com.exemplo.eleicao.entidades;

public class Prefeito extends Politico {

    /**
     * Construtor que repassa os dados para a classe pai (Politico).
     *
     * @param nome            O nome do candidato a prefeito.
     * @param partido         O partido do candidato.
     * @param numeroCandidato O número do candidato.
     */
    public Prefeito(String nome, Partido partido, int numeroCandidato) {
        super(nome, partido, numeroCandidato);
    }

    /**
     * Implementação do método abstrato obrigatório.
     *
     * @return A string "Prefeito".
     */
    @Override
    public String getCargo() {
        return "Prefeito";
    }
}