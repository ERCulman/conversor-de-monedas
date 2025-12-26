import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Menu {
    private final Map<Integer, MonedaPar> opciones;

    //Constructor
    public Menu(){
        this.opciones = new HashMap<>();
        inicializarOpciones();
    }

    //Método para inicializar las opciones del menú
    private void inicializarOpciones(){
        opciones.put(1, new MonedaPar("USD", "EUR"));
        opciones.put(2, new MonedaPar("EUR", "USD"));
        opciones.put(3, new MonedaPar("USD", "COP"));
        opciones.put(4, new MonedaPar("COP", "USD"));
        opciones.put(5, new MonedaPar("EUR", "COP"));
        opciones.put(6, new MonedaPar("CNH", "COP"));
        opciones.put(7, new MonedaPar("USD", "MXN"));
    }

    //Método para obtener la opción según número elegido
    public MonedaPar obtenerOpcion(int numero){
        return opciones.get(numero);
    }

    //Metodo para mostrar el menú
    public void mostrarMenu(){
        System.out.println("*".repeat(42));
        System.out.println("*   BIENVENIDOS AL CONVERSOR DE MONEDAS  *");
        System.out.println("*" + "-".repeat(40) + "*");
        System.out.println("*     Seleccione una opción del Menú     *");
        System.out.println("*".repeat(42));
        opciones.forEach((k, v) -> System.out.println(k + ". " + v));
        System.out.println("0. Salir");

    }
}
