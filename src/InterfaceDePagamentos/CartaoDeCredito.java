package InterfaceDePagamentos;

public class CartaoDeCredito implements Pagamento {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagou " + valor + " no cartao de credito");
    }
}
