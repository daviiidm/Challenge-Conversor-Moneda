import java.io.IOException;
import java.util.Scanner;

public class Principal {

    public static void exibirMenu() {
        System.out.println("""
                ***************************************************
                Bienvenido/a al Conversor de Monedas
                
                1) Dolar -->> Peso argentino
                2) Peso argentino -->> Dolar
                3) Dolar -->> Real brasileno
                4) Real brasileno -->> Dolar
                5) Dolar -->> Peso colombiano
                6) Peso colombiano -->> Dolar
                7) Salir
                Elija una opcion valida:
                ***************************************************
                """);
    }

    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultaMoneda consulta = new ConsultaMoneda();
        int opcion = 0;

        while (opcion != 7) {
            exibirMenu();

            try {
                opcion = Integer.parseInt(lectura.nextLine().trim());

                if (opcion == 7) {
                    System.out.println("Gracias por usar el Conversor de Monedas.");
                    break;
                }

                if (opcion < 1 || opcion > 7) {
                    System.out.println("Opcion invalida. Intente nuevamente.");
                    continue;
                }

                System.out.println("Ingrese el monto a convertir:");
                double monto = Double.parseDouble(lectura.nextLine().trim());

                String base;
                String destino;

                switch (opcion) {
                    case 1 -> { base = "USD"; destino = "ARS"; }
                    case 2 -> { base = "ARS"; destino = "USD"; }
                    case 3 -> { base = "USD"; destino = "BRL"; }
                    case 4 -> { base = "BRL"; destino = "USD"; }
                    case 5 -> { base = "USD"; destino = "COP"; }
                    case 6 -> { base = "COP"; destino = "USD"; }
                    default -> throw new RuntimeException("Opcion invalida.");
                }

                Moneda moneda = consulta.buscaMoneda(base);
                double tasa = moneda.conversion_rates().get(destino);
                double resultado = monto * tasa;

                System.out.println("\nEl valor " + monto + " " + base + " corresponde al valor final de --->>> " + resultado + " " + destino + "\n");

                GeneradorArchivo generador = new GeneradorArchivo();
                generador.guardarJson(moneda);

            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Ingrese un numero.");
            } catch (RuntimeException | IOException e) {
                System.out.println(e.getMessage());
                System.out.println("Finalizando la aplicacon.");
                break;
            }
        }

        lectura.close();
    }
}