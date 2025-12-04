package main;

public class PagamentoDinheiro extends Pagamento {

	@Override
	protected void processarPagamento() {
		System.out.println("Confirmando pagamento em dinheiro...");
	}
}
