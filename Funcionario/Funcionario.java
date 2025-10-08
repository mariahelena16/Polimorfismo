package Polimorfismo.Funcionario;

public class Funcionario {
	    String nome;
	    String telefone;
	    String endereco;
	    int id;
	    String matricula;

	    public Funcionario(String nome, String telefone, String endereco, int id, String matricula) {
	        this.nome = nome;
	        this.telefone = telefone;
	        this.endereco = endereco;
	        this.id = id;
	        this.matricula = matricula;
	    }

	    // Método genérico que será sobrescrito nas subclasses
	    public double calcularSalario() {
	        return 0.0;
	    }

	    public void exibirDados() {
	        System.out.println("Nome: " + nome);
	        System.out.println("Telefone: " + telefone);
	        System.out.println("Endereço: " + endereco);
	        System.out.println("ID: " + id);
	        System.out.println("Matrícula: " + matricula);
	    }
	}

