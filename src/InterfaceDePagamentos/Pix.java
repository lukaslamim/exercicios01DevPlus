package InterfaceDePagamentos;

public class Pix implements Pagamento{
    @Override
    public void pagar(double valor) {
        System.out.println("Pagou " + valor + " no pix");
    }
}
