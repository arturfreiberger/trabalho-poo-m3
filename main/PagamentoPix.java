package main;

public class PagamentoPix extends Pagamento {

	@Override
	protected void processarPagamento() {
		System.out.println("Processando pagamento via Pix (QR Code ou código)...");
	}
}
