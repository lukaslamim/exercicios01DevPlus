package InterfaceDeVeiculos;

public class Bicicleta implements Veiculo {
    @Override
    public void acelerar() {

    }

    @Override
    public void frear() {

    }

    @Override
    public void ligarMotor() {
        Veiculo.super.ligarMotor();
    }
}
