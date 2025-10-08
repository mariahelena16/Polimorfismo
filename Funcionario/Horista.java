package Polimorfismo.Funcionario;

public class Horista extends Funcionario {
	private double valorHora;
	private int horasTrabalhadas;

	public Horista(String nome, String telefone, String endereco, int id, String matricula, double valorHora,
			int horasTrabalhadas) {
		super(nome, telefone, endereco, id, matricula);
		this.valorHora = valorHora;
		this.horasTrabalhadas = horasTrabalhadas;
	}

	@Override
	public double calcularSalario() {
		return valorHora * horasTrabalhadas;
	}
}