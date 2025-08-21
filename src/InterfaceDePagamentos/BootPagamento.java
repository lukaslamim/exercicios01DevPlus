package InterfaceDePagamentos;

import java.util.ArrayList;
import java.util.List;

public class BootPagamento {
    List<Produto> produtos = new ArrayList<>();

    public void MakeProducts(){
        Produto produto = new Produto(10, "biscoito");
        produtos.add(produto);
        Produto produto2 = new Produto(10, "bolacha");
        produtos.add(produto2);
    }

    public void PagarProdutos(){

        Dinheiro  dinheiro = new Dinheiro();
        CartaoDeCredito cartao = new CartaoDeCredito();
        Pix pix = new Pix();

        for  (Produto produto : produtos) {
            System.out.println("produto: " + produto.nome + " foi pago:");
            dinheiro.pagar(produto.valor);
            cartao.pagar(produto.valor);
            pix.pagar(produto.valor);
        }

    }

}
