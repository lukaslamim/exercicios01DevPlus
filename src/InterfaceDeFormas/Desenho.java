package InterfaceDeFormas;



import InterfaceDeAnimais.Animal;
import InterfaceDeAnimais.Cachorro;
import InterfaceDeAnimais.Calopisita;
import InterfaceDeAnimais.Gato;

import java.util.ArrayList;
import java.util.List;

public class Desenho {

    List<Forma> formas = new ArrayList<>();

    public void makeForms(){
        Circulo circulo = new Circulo();
        formas.add(circulo);

        Quadrado quadrado = new Quadrado();
        formas.add(quadrado);

    }

    public void calcularAreaTotal(){
        double valorTotal = 0;
        for  (Forma forma : formas) {
            valorTotal += forma.calcularArea();
        }
        System.out.println("Calculo da area total: " + valorTotal);
    }

}
