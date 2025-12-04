package main;

public abstract class Pagamento {

	// Método Template: define o fluxo geral
	public final void realizarPagamento() {
		validarDados();
		processarPagamento();
		gerarComprovante();
		registrarPagamento();
	}

	protected void validarDados() {
		System.out.println("Validando dados do pagamento...");
	}

	// Método a ser implementado por cada forma específica
	protected abstract void processarPagamento();

	protected void gerarComprovante() {
		System.out.println("Gerando comprovante...");
	}

	protected void registrarPagamento() {
		System.out.println("Registrando pagamento no sistema...");
	}
}
