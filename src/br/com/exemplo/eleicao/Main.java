package br.com.exemplo.eleicao;

import br.com.exemplo.eleicao.entidades.*;
import br.com.exemplo.eleicao.interfaces.Candidato;
import br.com.exemplo.eleicao.sistema.UrnaEletronica;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final UrnaEletronica urna = new UrnaEletronica();
    private static final List<Partido> partidos = new ArrayList<>();
    private static final List<Eleitor> eleitores = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    private static void exibirMenuPrincipal() {
        System.out.println("\n--- SISTEMA DE VOTAÇÃO ELETRÔNICA ---\n");
        System.out.println("1. Cadastrar Partido");
        System.out.println("2. Cadastrar Candidato");
        System.out.println("3. Cadastrar Eleitor");
        System.out.println("4. Iniciar Votação");
        System.out.println("5. Apurar e Exibir Resultados");
        System.out.println("0. Sair do Sistema");
        System.out.print("Escolha uma opção: ");
    }

    private static int lerOpcao() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1; // Retorna um valor inválido para forçar a mensagem de erro.
        }
    }

    private static void cadastrarPartido() {
        System.out.println("\n--- Cadastro de Partido ---");
        System.out.print("Digite o nome do partido: ");
        String nome = scanner.nextLine();
        System.out.print("Digite a sigla do partido: ");
        String sigla = scanner.nextLine();

        partidos.add(new Partido(nome, sigla));
        System.out.println("Partido cadastrado com sucesso!");
    }

    private static void cadastrarCandidato() {
        System.out.println("\n--- Cadastro de Candidato ---");
        if (partidos.isEmpty()) {
            System.out.println("Erro: Nenhum partido cadastrado. Cadastre um partido primeiro.");
            return;
        }

        System.out.print("Nome do candidato: ");
        String nome = scanner.nextLine();

        System.out.print("Número do candidato: ");
        int numero = Integer.parseInt(scanner.nextLine());

        System.out.println("Partidos disponíveis:");
        for (int i = 0; i < partidos.size(); i++) {
            System.out.println((i + 1) + ". " + partidos.get(i).getSigla());
        }
        System.out.print("Escolha o número do partido: ");
        int indicePartido = Integer.parseInt(scanner.nextLine()) - 1;

        if (indicePartido < 0 || indicePartido >= partidos.size()) {
            System.out.println("Erro: Partido inválido.");
            return;
        }
        Partido partidoEscolhido = partidos.get(indicePartido);

        System.out.print("Qual o cargo? (1 - Prefeito, 2 - Vereador): ");
        int tipoCargo = Integer.parseInt(scanner.nextLine());

        Candidato novoCandidato;
        if (tipoCargo == 1) {
            novoCandidato = new Prefeito(nome, partidoEscolhido, numero);
        } else if (tipoCargo == 2) {
            novoCandidato = new Vereador(nome, partidoEscolhido, numero);
        } else {
            System.out.println("Erro: Cargo inválido.");
            return;
        }

        urna.registrarCandidato(novoCandidato);
    }

    private static void cadastrarEleitor() {
        System.out.println("\n--- Cadastro de Eleitor ---");
        System.out.print("Digite o nome do eleitor: ");
        String nome = scanner.nextLine();
        eleitores.add(new Eleitor(nome));
        System.out.println("Eleitor " + nome + " cadastrado com sucesso!");
    }

    private static void iniciarVotacao() {
        System.out.println("\n--- Início da Votação ---");
        if (eleitores.isEmpty()) {
            System.out.println("Nenhum eleitor cadastrado para votar.");
            return;
        }
        if (urna.getCandidatosRegistrados().isEmpty()) {
            System.out.println("Nenhum candidato registrado na urna.");
            return;
        }

        for (Eleitor eleitor : eleitores) {
            System.out.println("\n-- Vez do eleitor: " + eleitor.getNome() + " --");

            System.out.print("Digite o número do seu candidato a Prefeito: ");
            int votoPrefeito = Integer.parseInt(scanner.nextLine());
            urna.receberVoto(new Voto(eleitor, votoPrefeito));

            System.out.print("Digite o número do seu candidato a Vereador: ");
            int votoVereador = Integer.parseInt(scanner.nextLine());
            urna.receberVoto(new Voto(eleitor, votoVereador));
        }
        System.out.println("\n--- Fim da Votação ---");
        System.out.println("Todos os eleitores cadastrados votaram.");
    }

    private static void pressioneEnterParaContinuar() {
        System.out.print("\nPressione ENTER para continuar...");
        scanner.nextLine();
    }

    public static void main(String[] args) {
        int opcao;
        do {
            exibirMenuPrincipal();
            opcao = lerOpcao();

            switch (opcao) {
                case 1:
                    cadastrarPartido();
                    break;
                case 2:
                    cadastrarCandidato();
                    break;
                case 3:
                    cadastrarEleitor();
                    break;
                case 4:
                    iniciarVotacao();
                    break;
                case 5:
                    urna.exibirResultados();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema de votação. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
            pressioneEnterParaContinuar();

        } while (opcao != 0);

        scanner.close();
    }
}