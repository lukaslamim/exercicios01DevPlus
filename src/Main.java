import InterfaceDeAnimais.BootAnimal;
import InterfaceDeFormas.Desenho;
import InterfaceDeNotificacoes.BootNotificacao;
import InterfaceDePagamentos.BootPagamento;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        BootAnimal boot = new BootAnimal();
        boot.makeAnimals();
        boot.emitirSons();
        System.out.println("//");
        Desenho desenho = new Desenho();
        desenho.makeForms();
        desenho.calcularAreaTotal();
        System.out.println("//");
        BootPagamento bootPagamento = new BootPagamento();
        bootPagamento.MakeProducts();
        bootPagamento.PagarProdutos();
        System.out.println("//");
        BootNotificacao bootNotificacao = new BootNotificacao();
        bootNotificacao.makeNotificacao();
        bootNotificacao.dispararNotificacao();
    }
}