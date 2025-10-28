package br.com.exemplo.eleicao.interfaces;

/**
 * Interface que define as ações essenciais de um candidato.
 * É como um contrato que obriga qualquer classe que a implemente
 * a ter os métodos abaixo.
 */
public interface Candidato {
    /**
     * Retorna o número do candidato para a votação.
     */
    int getNumeroCandidato();

    /**
     * Incrementa a contagem de votos do candidato.
     */
    void receberVoto();

    /**
     * Retorna o total de votos recebidos pelo candidato.
     */
    int getTotalVotos();

    /**
     * Exibe os dados formatados do candidato no console.
     */
    void exibirDados();
}