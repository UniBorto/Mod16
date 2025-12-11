import java.util.ArrayList;
import java.util.List;

abstract class Carro {
    String marca;
    String modelo;
}

class Honda extends Carro {
    public Honda(String Modelo) {
        this.marca = "Honda";
        this.modelo = Modelo;
    }
}
class Volkswagen extends Carro {
    public Volkswagen(String Modelo) {
        this.marca = "Volkswagen";
        this.modelo = Modelo;
    }
}

public class Main {
    public static void main(String[] args) {

        List<Carro> lista = new ArrayList<>();

        lista.add(new Honda("Civic"));
        lista.add(new Volkswagen("Beetle"));

        for (Carro c : lista) {
            System.out.println("Marca: " + c.marca + " " + "Modelo: " + c.modelo);
        }
    }
}