package br.edu.ifsc;

import java.util.ArrayList;

public class Impressao <E>{
    private ArrayList<E> lista = new ArrayList<>();
    public void adicionar(E elemento){
        lista.add(elemento);
    }
    public void limpar(){
        lista.clear();
    }
    public void listar(String titulo){
        System.out.println("===== " +titulo+ "=====" );
        for(E e: lista){
            System.out.println(e);
        }
        System.out.println("============");
    }

}
