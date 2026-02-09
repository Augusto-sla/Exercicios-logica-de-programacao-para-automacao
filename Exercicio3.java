/*	Exercício 3: Média de Produção de um Turno (Ciclos/Loops)
	Objetivo: Calcular a média de peças produzidas numa linha de montagem durante
	5 horas.
	● Utiliza um ciclo for ou while para pedir ao utilizador 5 valores (produção por
	hora).
	● No final, calcula e exibe a soma total e a média horária.
*/

import java.util.Scanner;
public class Exercicio3 {
	 public static void main(String[] args) {
		Scanner production = new Scanner(System.in);
		int productionSum= 0;
		int hour = 1;
		while (hour <= 5) {
			System.out.printf("Produção na hora %d: ", hour);
			productionSum += production.nextInt();
			hour++;
		}
		float productionMean = productionSum / hour;
		System.out.printf("Produção total: %d\n", productionSum);
		System.out.printf("Média de produção: %f\n", productionMean);
	 }
}
