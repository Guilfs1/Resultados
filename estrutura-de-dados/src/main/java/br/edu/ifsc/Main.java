package br.edu.ifsc;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Stack<String> pilha = new Stack<>();
        pilha.push("Fabio");
        pilha.push("Natasha");
        pilha.push("Guilherme");

        Impressao<String> impressora = new Impressao<>();
        impressora.adicionar(pilha.peek());
        impressora.adicionar(pilha.peek());
        impressora.adicionar(pilha.peek());
        impressora.adicionar(pilha.pop());
        impressora.adicionar(pilha.pop());
        impressora.adicionar(pilha.pop());
        impressora.listar("Exemplo de pilha");

        Queue<String> fila = new LinkedList<>();
        fila.add("Fabio");
        fila.add("Natasha");
        fila.add("Guilherme");
        impressora.limpar();
        impressora.adicionar(fila.peek());
        impressora.adicionar(fila.peek());
        impressora.adicionar(fila.peek());
        impressora.adicionar(fila.poll());
        impressora.adicionar(fila.poll());
        impressora.adicionar(fila.poll());
        impressora.listar("Exemplo de fila");

        TreeSet<String> lista = new TreeSet<>();
        lista.add("Fabio");
        lista.add("Fabio");
        lista.add("fabio");
        lista.add("Natasha");
        lista.add("Guilherme");
        lista.add("Helena");
        lista.add("Alexandre");
        lista.add("Marianna");

        System.out.println("===== Imprimindo Treeset =====");
        for(String e: lista){
            System.out.println(e);
        }
        System.out.println("Elementos: " + lista.size());

        System.out.println("====== Imprimindo ArrayList ======");
        ArrayList<String> lista2 = new ArrayList<>();
        lista2.addAll(lista);
        lista2.add("Fabio");
        Collections.sort(lista2);
        for(String e: lista2){
            System.out.println(e);
        }

        lista2.remove(3);

        System.out.println("Elementos: " + lista2.size());

        System.out.println("====== Imprimindo ArrayList ======");
        lista2.remove(3);
        for(String e: lista2){
            System.out.println(e);
        }
        System.out.println("Elementos: " + lista2.size());

        System.out.println("====== Imprimindo ArrayList ======");
        lista2.remove("Fabio");
        for(String e: lista2){
            System.out.println(e);
        }
        System.out.println("Elementos: " + lista2.size());

        System.out.println("====== Imprimindo ArrayList ======");
        lista2.add(3,"Guilherme");
        for(String e: lista2){
            System.out.println(e);
        }
        System.out.println("Elementos: " + lista2.size());

        System.out.println("==== Dicionário =====");
        HashMap<String, String> dicionarioIngles = new HashMap<>();
        dicionarioIngles.put("house", "casa");
        dicionarioIngles.put("mouse", "camundongo");
        dicionarioIngles.put("rat", "rato");
        dicionarioIngles.put("keyboard", "teclado");
        dicionarioIngles.put("House", "moradia");


        System.out.println("Quantas palavras cadastradas? " + dicionarioIngles.size());
        System.out.println("Chaves cadastradas:");
        for(String key: dicionarioIngles.keySet()){
            System.out.println("\t"+key + " - " + dicionarioIngles.get(key));
        }

        dicionarioIngles.remove("house");
        System.out.println("Chaves cadastradas:");
        for(String key: dicionarioIngles.keySet()){
            System.out.println("\t"+key + " - " + dicionarioIngles.get(key));
        }
        HashMap<Integer, String> idades = new HashMap<>();
        idades.put(10,"descricao");

        System.out.println("house".hashCode());
        System.out.println("House".hashCode());
        System.out.println("ab".hashCode());
        System.out.println("ab".hashCode());
        System.out.println("ba".hashCode());
        System.out.println("a".hashCode());
        System.out.println("b".hashCode());
        System.out.println("a+b = " + ("a".hashCode() + "b".hashCode()));
        System.out.println("b+a = " + ("b".hashCode() + "a".hashCode()));
        System.out.println("ab = "+ "ab".hashCode());
        System.out.println("ba = "+ "ba".hashCode());



    }
}
