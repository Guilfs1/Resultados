package br.edu.ifsc.exercicio;

/*
 * Aluno: Guilherme Guzzo
 */

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;
import java.util.Stack;

public class Questao2 {

    public static class Atendimento {
        public String nome;
        public int senha;

        public Atendimento(String nome, int senha) {
            this.nome = nome;
            this.senha = senha;
        }

        public String toString() {
            return "Nome: " + nome + " | Senha: " + senha;
        }
    }

    public static Queue<Atendimento> fila = new LinkedList<>();
    public static Queue<Atendimento> filaPrioridade = new LinkedList<>();
    public static Stack<Atendimento> atendidos = new Stack<>();
    public static Stack<Atendimento> atendidosPrioridade = new Stack<>();
    private static Random random = new Random();
    private static Scanner s = new Scanner(System.in);

    // 1 - Gerar senha de atendimento
    public static void gerarSenha() {
        System.out.println("Informe o nome do cliente: ");
        String nome = s.nextLine();

        System.out.println("Informe a idade do cliente: ");
        int idade = Integer.parseInt(s.nextLine().trim());

        int senhaGerada;
        boolean senhaRepetida;

        // Garante que a senha não está repetida em nenhuma das filas
        do {
            senhaGerada = random.nextInt(101);
            senhaRepetida = false;

            for (Atendimento a : fila) {
                if (a.senha == senhaGerada) {
                    senhaRepetida = true;
                    break;
                }
            }
            if (!senhaRepetida) {
                for (Atendimento a : filaPrioridade) {
                    if (a.senha == senhaGerada) {
                        senhaRepetida = true;
                        break;
                    }
                }
            }
        } while (senhaRepetida);

        Atendimento novoAtendimento = new Atendimento(nome, senhaGerada);

        if (idade >= 60) {
            filaPrioridade.add(novoAtendimento);
            System.out.println("Senha gerada com PRIORIDADE! " + novoAtendimento);
        } else {
            fila.add(novoAtendimento);
            System.out.println("Senha gerada com sucesso! " + novoAtendimento);
        }
    }

    // 2 - Chamar próximo
    public static void chamarProximo() {
        // Esgota a fila de prioridade antes da fila normal
        if (!filaPrioridade.isEmpty()) {
            Atendimento proximo = filaPrioridade.poll();
            System.out.println("Chamando (PRIORITÁRIO): " + proximo.nome + " (Senha: " + proximo.senha + ")");
            atendidosPrioridade.push(proximo);
        } else if (!fila.isEmpty()) {
            Atendimento proximo = fila.poll();
            System.out.println("Chamando: " + proximo.nome + " (Senha: " + proximo.senha + ")");
            atendidos.push(proximo);
        } else {
            System.out.println("FILA VAZIA");
        }
    }

    // 3 - Ver fila de atendimento pendente
    public static void verFilaPendente() {
        if (filaPrioridade.isEmpty() && fila.isEmpty()) {
            System.out.println("Nenhum atendimento pendente na fila.");
            return;
        }

        if (!filaPrioridade.isEmpty()) {
            System.out.println("--- Fila de Prioridade ---");
            for (Atendimento a : filaPrioridade) {
                System.out.println(a);
            }
        } else {
            System.out.println("--- Fila de Prioridade: VAZIA ---");
        }

        if (!fila.isEmpty()) {
            System.out.println("--- Fila Normal ---");
            for (Atendimento a : fila) {
                System.out.println(a);
            }
        } else {
            System.out.println("--- Fila Normal: VAZIA ---");
        }
    }

    // 4 - Ver pilha de atendidos
    public static void verPilhaAtendidos() {
        if (atendidosPrioridade.isEmpty() && atendidos.isEmpty()) {
            System.out.println("Nenhum cliente foi atendido ainda.");
            return;
        }

        if (!atendidosPrioridade.isEmpty()) {
            System.out.println("--- Pilha de Atendidos Prioritários (mais recente primeiro) ---");
            for (int i = atendidosPrioridade.size() - 1; i >= 0; i--) {
                System.out.println(atendidosPrioridade.get(i));
            }
        } else {
            System.out.println("--- Pilha de Atendidos Prioritários: VAZIA ---");
        }

        if (!atendidos.isEmpty()) {
            System.out.println("--- Pilha de Atendidos Normais (mais recente primeiro) ---");
            for (int i = atendidos.size() - 1; i >= 0; i--) {
                System.out.println(atendidos.get(i));
            }
        } else {
            System.out.println("--- Pilha de Atendidos Normais: VAZIA ---");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n-------------------------------------");
            System.out.println("1 - Gerar senha");
            System.out.println("2 - Chamar próximo");
            System.out.println("3 - Ver fila pendente");
            System.out.println("4 - Ver pilha de atendidos");
            System.out.println("5 - Fechar programa");
            System.out.println("Escolha uma opção: ");

            int opcao = Integer.parseInt(s.nextLine());
            System.out.println("-------------------------------------");

            switch (opcao) {
                case 1:
                    gerarSenha();
                    break;
                case 2:
                    chamarProximo();
                    break;
                case 3:
                    verFilaPendente();
                    break;
                case 4:
                    verPilhaAtendidos();
                    break;
                case 5:
                    System.out.println("Encerrando o programa...");
                    System.exit(0);
                default:
                    System.out.println("Opção Inválida");
            }
        }
    }
}
