/*	Exercício 1: Leitura de Dados de Sensores (Variáveis e Entrada/Saída)
	Objetivo: Criar um programa que simule a identificação de um sensor no sistema.
	● Pede ao utilizador o nome do sensor (Ex: "PT100").
	● Pede o valor da leitura (Ex: 25.5).
	● Exibe no ecrã a mensagem: "Sensor [NOME] registado com o valor [VALOR]
	unidades."   
*/


import java.util.Scanner;

public class Exercicio1 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Nome do sensor: ");
		String sensor = input.nextLine();
		System.out.println("Valor de leitura: ");
		float reading_value = input.nextFloat();
		input.close();
		System.out.printf("Sensor %s com o valor %.2f unidades.", sensor, reading_value);
	 }
}
