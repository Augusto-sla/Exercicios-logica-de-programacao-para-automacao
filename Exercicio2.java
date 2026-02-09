/*	Exercício 2: Controlo de Segurança de um Tanque (Condicionais)
	Objetivo: Implementar uma lógica de intertravamento simples.
	● Lê um valor inteiro que representa o nível de um tanque (0 a 100%).
	● Se o nível for maior ou igual a 90, exibe: "ALERTA: Nível Crítico - Abrir
	Válvula de Escoamento!".
	● Se for menor que 10, exibe: "ALERTA: Nível Baixo - Ativar Bomba de
	Enchimento!".
	● Caso contrário, exibe: "Sistema Estável".
*/

public class Exercicio2 {
	 public static void main(String[] args) {
		int nivelTanque = 95; // Simulação de valor recebido

		if (nivelTanque < 10) {
			System.out.println("ALERTA: Nível Baixo - Ativar Bomba de Enchimento!");
		} else if (nivelTanque >= 90) {
			System.out.println("ALERTA: Nível Crítico - Abrir Válvula de Escoamento!");
		} else {
			System.out.println("Sistema Estável");
		}

	 }
}
