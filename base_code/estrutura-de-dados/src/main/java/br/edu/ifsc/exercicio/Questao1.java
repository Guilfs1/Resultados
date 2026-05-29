package br.edu.ifsc.exercicio;

/*
 * Aluno: Guilherme Guzzo
 */

import java.util.*;

public class Questao1 {

    public static void main(String[] args) {
        Map<String, String> mapCodon1Letra = new HashMap<>();
        Map<String, String> mapCodonAminoacido = new HashMap<>();

        mapCodon1Letra.put("GCA", "A");
        mapCodonAminoacido.put("GCA", "Alanina");
        mapCodon1Letra.put("GCC", "A");
        mapCodonAminoacido.put("GCC", "Alanina");
        mapCodon1Letra.put("GCG", "A");
        mapCodonAminoacido.put("GCG", "Alanina");
        mapCodon1Letra.put("GCU", "A");
        mapCodonAminoacido.put("GCU", "Alanina");

        mapCodon1Letra.put("UGC", "C");
        mapCodonAminoacido.put("UGC", "Cisteina");
        mapCodon1Letra.put("UGU", "C");
        mapCodonAminoacido.put("UGU", "Cisteina");

        mapCodon1Letra.put("GAC", "D");
        mapCodonAminoacido.put("GAC", "Aspartato");
        mapCodon1Letra.put("GAU", "D");
        mapCodonAminoacido.put("GAU", "Aspartato");

        mapCodon1Letra.put("GAA", "E");
        mapCodonAminoacido.put("GAA", "Glutamato");
        mapCodon1Letra.put("GAG", "E");
        mapCodonAminoacido.put("GAG", "Glutamato");

        mapCodon1Letra.put("UUC", "F");
        mapCodonAminoacido.put("UUC", "Fenilalanina");
        mapCodon1Letra.put("UUU", "F");
        mapCodonAminoacido.put("UUU", "Fenilalanina");

        mapCodon1Letra.put("GGA", "G");
        mapCodonAminoacido.put("GGA", "Glicina");
        mapCodon1Letra.put("GGC", "G");
        mapCodonAminoacido.put("GGC", "Glicina");
        mapCodon1Letra.put("GGG", "G");
        mapCodonAminoacido.put("GGG", "Glicina");
        mapCodon1Letra.put("GGU", "G");
        mapCodonAminoacido.put("GGU", "Glicina");

        mapCodon1Letra.put("CAC", "H");
        mapCodonAminoacido.put("CAC", "Histidina");
        mapCodon1Letra.put("CAU", "H");
        mapCodonAminoacido.put("CAU", "Histidina");

        mapCodon1Letra.put("AUA", "I");
        mapCodonAminoacido.put("AUA", "Isoleucina");
        mapCodon1Letra.put("AUC", "I");
        mapCodonAminoacido.put("AUC", "Isoleucina");
        mapCodon1Letra.put("AUU", "I");
        mapCodonAminoacido.put("AUU", "Isoleucina");

        mapCodon1Letra.put("AAA", "K");
        mapCodonAminoacido.put("AAA", "Lisina");
        mapCodon1Letra.put("AAG", "K");
        mapCodonAminoacido.put("AAG", "Lisina");

        mapCodon1Letra.put("CUA", "L");
        mapCodonAminoacido.put("CUA", "Leucina");
        mapCodon1Letra.put("CUC", "L");
        mapCodonAminoacido.put("CUC", "Leucina");
        mapCodon1Letra.put("CUG", "L");
        mapCodonAminoacido.put("CUG", "Leucina");
        mapCodon1Letra.put("CUU", "L");
        mapCodonAminoacido.put("CUU", "Leucina");
        mapCodon1Letra.put("UUA", "L");
        mapCodonAminoacido.put("UUA", "Leucina");
        mapCodon1Letra.put("UUG", "L");
        mapCodonAminoacido.put("UUG", "Leucina");

        mapCodon1Letra.put("AUG", "M");
        mapCodonAminoacido.put("AUG", "Metionina");

        mapCodon1Letra.put("AAC", "N");
        mapCodonAminoacido.put("AAC", "Asparagina");
        mapCodon1Letra.put("AAU", "N");
        mapCodonAminoacido.put("AAU", "Asparagina");

        mapCodon1Letra.put("CCA", "P");
        mapCodonAminoacido.put("CCA", "Prolina");
        mapCodon1Letra.put("CCC", "P");
        mapCodonAminoacido.put("CCC", "Prolina");
        mapCodon1Letra.put("CCG", "P");
        mapCodonAminoacido.put("CCG", "Prolina");
        mapCodon1Letra.put("CCU", "P");
        mapCodonAminoacido.put("CCU", "Prolina");

        mapCodon1Letra.put("CAA", "Q");
        mapCodonAminoacido.put("CAA", "Glutamina");
        mapCodon1Letra.put("CAG", "Q");
        mapCodonAminoacido.put("CAG", "Glutamina");

        mapCodon1Letra.put("AGA", "R");
        mapCodonAminoacido.put("AGA", "Arginina");
        mapCodon1Letra.put("AGG", "R");
        mapCodonAminoacido.put("AGG", "Arginina");
        mapCodon1Letra.put("CGA", "R");
        mapCodonAminoacido.put("CGA", "Arginina");
        mapCodon1Letra.put("CGC", "R");
        mapCodonAminoacido.put("CGC", "Arginina");
        mapCodon1Letra.put("CGG", "R");
        mapCodonAminoacido.put("CGG", "Arginina");
        mapCodon1Letra.put("CGU", "R");
        mapCodonAminoacido.put("CGU", "Arginina");

        mapCodon1Letra.put("AGC", "S");
        mapCodonAminoacido.put("AGC", "Serina");
        mapCodon1Letra.put("AGU", "S");
        mapCodonAminoacido.put("AGU", "Serina");
        mapCodon1Letra.put("UCA", "S");
        mapCodonAminoacido.put("UCA", "Serina");
        mapCodon1Letra.put("UCC", "S");
        mapCodonAminoacido.put("UCC", "Serina");
        mapCodon1Letra.put("UCG", "S");
        mapCodonAminoacido.put("UCG", "Serina");
        mapCodon1Letra.put("UCU", "S");
        mapCodonAminoacido.put("UCU", "Serina");

        mapCodon1Letra.put("ACA", "T");
        mapCodonAminoacido.put("ACA", "Treonina");
        mapCodon1Letra.put("ACC", "T");
        mapCodonAminoacido.put("ACC", "Treonina");
        mapCodon1Letra.put("ACG", "T");
        mapCodonAminoacido.put("ACG", "Treonina");
        mapCodon1Letra.put("ACU", "T");
        mapCodonAminoacido.put("ACU", "Treonina");

        mapCodon1Letra.put("GUA", "V");
        mapCodonAminoacido.put("GUA", "Valina");
        mapCodon1Letra.put("GUC", "V");
        mapCodonAminoacido.put("GUC", "Valina");
        mapCodon1Letra.put("GUG", "V");
        mapCodonAminoacido.put("GUG", "Valina");
        mapCodon1Letra.put("GUU", "V");
        mapCodonAminoacido.put("GUU", "Valina");

        mapCodon1Letra.put("UGG", "W");
        mapCodonAminoacido.put("UGG", "Triptofano");

        mapCodon1Letra.put("UAA", "*");
        mapCodonAminoacido.put("UAA", "Fim");
        mapCodon1Letra.put("UAG", "*");
        mapCodonAminoacido.put("UAG", "Fim");
        mapCodon1Letra.put("UGA", "*");
        mapCodonAminoacido.put("UGA", "Fim");

        mapCodon1Letra.put("UAC", "Y");
        mapCodonAminoacido.put("UAC", "Tirosina");
        mapCodon1Letra.put("UAU", "Y");
        mapCodonAminoacido.put("UAU", "Tirosina");

        System.out.println("Digite a sequencia de DNA:");
        Scanner s = new Scanner(System.in);

        StringBuilder dnaBuilder = new StringBuilder();
        while (s.hasNextLine()) {
            String linha = s.nextLine().trim();
            if (linha.isEmpty()) break;
            dnaBuilder.append(linha);
        }
        String dna = dnaBuilder.toString();

        // =========================
        // Troca T por U
        // =========================
        String rna = dna.replace('T', 'U');

        // =========================
        // Fila de tradução (codons)
        // =========================
        Queue<String> filaCodon = new LinkedList<>();

        // =========================
        // Sequência proteica
        // =========================
        StringBuilder proteinaBuilder = new StringBuilder();

        // =========================
        // Tradução
        // =========================
        for (int i = 0; i <= rna.length() - 3; i += 3) {
            String codon = rna.substring(i, i + 3);
            filaCodon.add(codon);
            if (mapCodon1Letra.containsKey(codon)) {
                proteinaBuilder.append(mapCodon1Letra.get(codon));
            } else {
                proteinaBuilder.append("?");
            }
        }

        String proteina = proteinaBuilder.toString();

        // =========================
        // SAÍDA PRINCIPAL
        // =========================

        System.out.println("=== DNA ===");
        System.out.println(dna);

        System.out.println("\n=== RNA ===");
        System.out.println(rna);

        System.out.println("\n=== Sequência de Aminoácidos ===");
        System.out.println(proteina);

        System.out.println("\n=== Quantidade de aminoácidos traduzidos ===");
        System.out.println(proteina.length());

        System.out.println("\n=== Fila de Tradução (Codons) ===");
        Queue<String> filaCodonImpressao = new LinkedList<>(filaCodon);
        while (!filaCodonImpressao.isEmpty()) {
            String codon = filaCodonImpressao.poll();
            System.out.println(codon + " - " + mapCodon1Letra.get(codon) + " - " + mapCodonAminoacido.get(codon));
        }

        // =========================
        // 1a) FILA e PILHA de aminoácidos da proteína
        // =========================
        Queue<String> filaAminoacidos = new LinkedList<>();
        Stack<String> pilhaAminoacidos = new Stack<>();

        for (char c : proteina.toCharArray()) {
            String aa = String.valueOf(c);
            filaAminoacidos.add(aa);
            pilhaAminoacidos.push(aa);
        }

        System.out.println("\n=== Fila de Aminoácidos ===");
        StringBuilder filaStr = new StringBuilder();
        while (!filaAminoacidos.isEmpty()) {
            filaStr.append(filaAminoacidos.poll());
        }
        System.out.println(filaStr.toString());

        System.out.println("\n=== Pilha de Aminoácidos ===");
        StringBuilder pilhaStr = new StringBuilder();
        while (!pilhaAminoacidos.isEmpty()) {
            pilhaStr.append(pilhaAminoacidos.pop());
        }
        System.out.println(pilhaStr.toString());

        // =========================
        // 1b) MAPA com contagem de cada aminoácido
        // =========================
        HashMap<String, Integer> mapAAs = new HashMap<>();

        for (char c : proteina.toCharArray()) {
            String aa = String.valueOf(c);
            mapAAs.put(aa, mapAAs.getOrDefault(aa, 0) + 1);
        }

        System.out.println("\n=== Mapa de Aminoácidos (contagem) ===");
        for (String key : mapAAs.keySet()) {
            System.out.println(key + " - " + mapAAs.get(key));
        }
    }
}
