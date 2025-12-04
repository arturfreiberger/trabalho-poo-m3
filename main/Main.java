package main;

public class Main {

	public static void main(String[] args) {

		System.out.println("=== Pagamento via Pix ===");
		Pagamento pagamentoPix = new PagamentoPix();
		pagamentoPix.realizarPagamento();

		System.out.println("\n=== Pagamento via Cartão de Crédito ===");
		Pagamento pagamentoCartao = new PagamentoCartao();
		pagamentoCartao.realizarPagamento();

		System.out.println("\n=== Pagamento em Dinheiro ===");
		Pagamento pagamentoDinheiro = new PagamentoDinheiro();
		pagamentoDinheiro.realizarPagamento();

	}
}