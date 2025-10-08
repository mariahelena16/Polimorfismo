package Polimorfismo.Funcionario;

public class Jornada extends Funcionario {
	private double salarioMensal;

	public Jornada(String nome, String telefone, String endereco, int id, String matricula, double salarioMensal) {
		super(nome, telefone, endereco, id, matricula);
		this.salarioMensal = salarioMensal;
	}

	@Override
	public double calcularSalario() {
		return salarioMensal;
	}
}
