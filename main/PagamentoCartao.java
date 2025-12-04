package main;

public class PagamentoCartao extends Pagamento {

	@Override
	protected void processarPagamento() {
		System.out.println("Processando pagamento via Cartão de Crédito...");
	}
}
