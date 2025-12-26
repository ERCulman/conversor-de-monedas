import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConversorMonedas conversor = new ConversorMonedas();
        Menu menu = new Menu();

        //Todo el proceso dentro de un ciclo while para que el usuario decida cuando salir del programa
        while (true) {
            menu.mostrarMenu();

            //Solicitar la opción al usuario
            System.out.print("Ingrese la opción de conversión a realizar: ");
            try {
                int opcion = Integer.parseInt(lectura.nextLine());

                //Saliendo del ciclo si el usuario selecciona la opción salir
                if (opcion == 0) {
                    System.out.println("Saliendo del sistema de conversión...");
                    break;
                }

                //Buscamos en el mapa creado en el menu si la opción seleccionada existe
                MonedaPar par = menu.obtenerOpcion(opcion);

                //Consultando el objetivo (valor) del simbolo base elegido
                if (par != null) {
                    MonedaResponse respuesta = conversor.consultarMoneda(par.base());
                    Double tasa = respuesta.conversion_rates().get(par.objetivo());


                    //Solicitamos al usuario la cantidad que desea convertir
                    System.out.print("Ingrese la cantidad a convertir: ");
                    double cantidad = Double.parseDouble(lectura.nextLine());

                    //Calculamos el valor total de la conversión
                    double total = cantidad * tasa;

                    //Mostrams el resultado al usuario
                    System.out.println("-".repeat(42));
                    System.out.println("     ..:Resultado de la conversión:..");
                    System.out.printf("%.2f %s equivale a %.2f %s%n",
                            cantidad, par.base(), total, par.objetivo());
                    System.out.printf("Tasa de cambio: 1 %s = %.4f %s%n", par.base(), tasa, par.objetivo());
                    System.out.println("-".repeat(42));
                }else {
                    System.out.println("Opción no válida. Intenta de nuevo.");
                }

            } catch (NumberFormatException e) {
                System.out.println("ERROR: Debe ingresar un valor numérico válido.");
            } catch (Exception e) {
                System.out.println("Error inesperado. Intente de nuevo.");
            }

            //Pidiendo al usuario presionar cualquier tecla para continuar para mostrar el resultado antes de volver a mostrar el menú
            System.out.println("Presione cualquier tecla para continuar...");
            lectura.nextLine();
            System.out.println();

        }
    }
}