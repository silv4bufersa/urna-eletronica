package br.com.exemplo.eleicao.sistema;

import br.com.exemplo.eleicao.entidades.Voto;
import br.com.exemplo.eleicao.interfaces.Candidato;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class UrnaEletronica {

    private List<Candidato> candidatosRegistrados;
    private List<Voto> votosComputados;

    public UrnaEletronica() {
        // Inicializa a lista de candidatos e de votos.
        this.candidatosRegistrados = new ArrayList<>();
        this.votosComputados = new ArrayList<>();
    }

    public void registrarCandidato(Candidato novoCandidato) {
        // Percorre a lista para verificar se o número já existe.
        for (Candidato existente : candidatosRegistrados) {
            if (existente.getNumeroCandidato() == novoCandidato.getNumeroCandidato()) {
                System.out.println("Erro: Já existe um candidato com o número " + novoCandidato.getNumeroCandidato());
                return; // Encerra o método se o candidato já existe.
            }
        }
        // Se o número não existir, adiciona o candidato.
        this.candidatosRegistrados.add(novoCandidato);
        System.out.println("Sucesso: Candidato registrado!");
    }

    public void receberVoto(Voto voto) {
        int numeroVotado = voto.getNumeroCandidatoVotado();
        Candidato candidatoEncontrado = null;

        // Procura o candidato com o número votado.
        for (Candidato candidato : candidatosRegistrados) {
            if (candidato.getNumeroCandidato() == numeroVotado) {
                candidatoEncontrado = candidato;
                break; // Para o loop assim que encontrar.
            }
        }

        if (candidatoEncontrado != null) {
            // Se encontrou, registra o voto.
            candidatoEncontrado.receberVoto(); // Incrementa o contador do candidato.
            this.votosComputados.add(voto); // Adiciona na lista de votos computados.
            System.out.println("Voto para o número " + numeroVotado + " confirmado!");
        } else {
            // Se não encontrou, o voto é nulo.
            System.out.println("Voto nulo (candidato " + numeroVotado + " não encontrado).");
        }
    }

    public void exibirResultados() {
        System.out.println("\n--- RESULTADO DA APURAÇÃO ---");
        if (candidatosRegistrados.isEmpty()) {
            System.out.println("Nenhum candidato foi registrado.");
            return;
        }

        // Ordena a lista de candidatos pelo número de votos (do maior para o menor)
        candidatosRegistrados.sort(Comparator.comparingInt(Candidato::getTotalVotos).reversed());

        System.out.println("Total de votos computados: " + votosComputados.size());
        System.out.println("\n--- VOTAÇÃO POR CANDIDATO ---");
        for (Candidato candidato : candidatosRegistrados) {
            System.out.println("---------------------------------");
            candidato.exibirDados();
            System.out.println("Total de Votos: " + candidato.getTotalVotos());
        }
        System.out.println("---------------------------------");
    }

    public List<Candidato> getCandidatosRegistrados() {
        return this.candidatosRegistrados;
    }
}