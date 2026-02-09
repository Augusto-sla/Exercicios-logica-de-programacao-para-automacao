/*Exercício 4: Histórico de Estados da Máquina (Arrays/Vetores)
Objetivo: Armazenar e analisar o estado de uma máquina durante o dia.
● Cria um array de inteiros de tamanho 4.
● Preenche o array com estados (0 para "Parada", 1 para "Em Operação").
● Percorre o array e conta quantas vezes a máquina esteve "Em Operação".*/

import java.util.HashMap;
import java.util.Map;

public class Exercicio4 {
    public static void main(String[] args) {
        int[] historico = {1, 0, 1, 1}; 
        Map<Integer, Integer> contagem = new HashMap<>();
        for (int estado : historico) {
            contagem.put(estado, contagem.getOrDefault(estado, 0) + 1);
        }
        System.out.println("Número de vezes em operação: " + contagem.getOrDefault(1, 0));
        System.out.println("Resumo: " + contagem);
    }
}