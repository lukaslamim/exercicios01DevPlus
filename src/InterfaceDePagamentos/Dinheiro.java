package InterfaceDePagamentos;

public class Dinheiro implements Pagamento{
    @Override
    public void pagar(double valor) {
        System.out.println("Pagou " + valor + " no dinheiro");
    }
}
