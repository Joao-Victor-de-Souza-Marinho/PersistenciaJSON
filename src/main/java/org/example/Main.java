package org.example;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final ConfigManager manager = new ConfigManager("config_jogo.json");
    private static final Scanner sc = new Scanner(System.in);
    private static ConfiguracoesJogo configuracoes;

    public static void main(String[] args) {
        configuracoes = manager.carregar();
        System.out.println("Painel de configuracoes de jogo");

        int opcao = 0;
        while (opcao != 5) {
            exibirMenu();
            try {
                opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        verConfiguracoes();
                        break;
                    case 2:
                        alterarNomeJogador();
                        break;
                    case 3:
                        alterarDificuldade();
                        break;
                    case 4:
                        alterarAudio();
                        break;
                    case 5:
                            alterarResolucao();
                        break;
                    case 6: System.out.println("Salvando configurações...");
                    default:
                        System.out.println("Opção invalida!!!");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Erro: Por favor. digite um numero.");
                sc.nextLine();
            }
        }
        manager.salvar(configuracoes);
        System.out.println("-Configurações salvas em 'config_jogo.json");

    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU DE CONFIGURAÇÔES ---");
        System.out.println("1. ver configuracoes atuais");
        System.out.println("2. alterar nome do jogador");
        System.out.println("3. alterar dificuldade do jogo");
        System.out.println("4. Habilitar/desabilitar audio do jogo");
        System.out.println("5. Alterar resolução");
        System.out.println("6. Sair e salvar");
        System.out.println("Escolha uma opção: ");
    }

    private static void alterarResolucao(){
        String novaResolucao = sc.nextLine();
        configuracoes.setResolucaoTela(novaResolucao);
        System.out.println("Resolução alterada para: " + novaResolucao);
    }

    private static void verConfiguracoes() {
        System.out.println(configuracoes.toString());
    }

    private static void alterarNomeJogador() {
        System.out.println("Digite o nome do jogador: ");
        String novoNome = sc.nextLine();
        configuracoes.setNomeJogador(novoNome);
        System.out.println("Nome do jogador alterado para " + novoNome);
    }

    private static void alterarDificuldade() {
        System.out.println("Digite o dificuldade (1 = facil, 2 = media, 3 = dificil) ");
        try {
            int novoDificuldade = sc.nextInt();
            sc.nextLine();
            if (novoDificuldade >= 1 && novoDificuldade <= 3) {
                configuracoes.setNivelDificuldade(novoDificuldade);
                System.out.println("Nivel de diificuldade alterado para " + novoDificuldade);
            } else {
                System.out.println("Nivel invalido. use 1, 2 ou 3");
            }
        } catch (InputMismatchException e) {
            System.out.println("Entrada invalida. digite um numero.");
            sc.nextLine();
        }
    }

    private static void alterarAudio() {
        boolean audioAtualizado = configuracoes.isAudioHabilitado();
        configuracoes.setAudioHabilitado(!audioAtualizado);
        String novoStatus = configuracoes.isAudioHabilitado() ? "HABILITADO" : "DESABILITADO";
        System.out.println("Audio agora está " + novoStatus);
    }


}