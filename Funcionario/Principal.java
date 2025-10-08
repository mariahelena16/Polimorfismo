package Polimorfismo.Funcionario;

import java.util.Scanner;

public class Principal {
	public static void main(String[] args) {

		Horista horista = new Horista(001, "José", "99999-9999", 001, "Rua dos bobos");
		System.out.println("Salário horista: " + horista.calcularSalario(50, 0.70));

		Jornada jornada = new Jornada(001, "José", "99999-9999", 001, "Rua dos bobos");
		System.out.println("\nSalário jornada: " + jornada.calcularSalario(0.70, 30));

		ConsultorPj consultor = new ConsultorPj(001, "José", "99999-9999", 001, "Rua dos bobos");
		System.out.println("\nSalário consultor PJ: " + consultor.calcularSalario(15000, 0.70));
	}

}