package InterfaceDeAnimais;

import java.util.ArrayList;
import java.util.List;

public class BootAnimal {

    List<Animal> animals = new ArrayList<>();

    public void makeAnimals() {
        Cachorro cachorro = new Cachorro();
        animals.add(cachorro);

        Gato gato = new Gato();
        animals.add(gato);

        Calopisita calopisita = new Calopisita();
        animals.add(calopisita);
    }

    public void emitirSons(){
        for  (Animal animal : animals) {
            animal.emitirSom();
        }
    }
}
