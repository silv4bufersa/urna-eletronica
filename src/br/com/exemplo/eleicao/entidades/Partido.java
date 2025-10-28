package br.com.exemplo.eleicao.entidades;

/**
 * Representa a entidade Partido Político, com nome e sigla.
 */
public class Partido {
    private String nome;
    private String sigla;

    /**
     * Construtor que inicializa o nome e a sigla do partido.
     *
     * @param nome  O nome completo do partido.
     * @param sigla A sigla do partido.
     */
    public Partido(String nome, String sigla) {
        this.nome = nome;
        this.sigla = sigla;
    }

    public String getNome() {
        return nome;
    }

    public String getSigla() {
        return sigla;
    }
}