package InterfaceDeAnimais;

public class Cachorro implements Animal {
    @Override
    public void emitirSom() {
        System.out.println("cachorro faz au-au");
    }
}
