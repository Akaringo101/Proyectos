import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaEnlazada lista = new ListaEnlazada();

        // Canales iniciales por default para que no inicie vacío
        lista.agregarCanal("Aquino", 17500, 1600, 40900, "En este canal se subirá todo tipo de contenido que salga de los directos de Kick de AQUINO");
        lista.agregarCanal("JuegaGerman", 544000, 2300, 15000, "Lento pero seguro.");
        lista.agregarCanal("MissaSinfonia", 205000, 249, 6000, "Hola, soy Missa, me gusta hacer videos, mi mamá dice que están chidos.");

        boolean salir = false;

        while (!salir) {
            System.out.println("\nYOUTUBE -> Canales ");
            System.out.println("1. Mostrar todos los canales");
            System.out.println("2. Consultar canal");
            System.out.println("3. Agregar canal");
            System.out.println("4. Desuscribirse");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opción: ");
            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    lista.imprimirCanal();
                    break;

                case "2":
                    System.out.println("Lista de canales:");
                    lista.imprimirCanal();
                    System.out.println("Selecciona el número del canal que desea consultar: ");
                    int numConsulta = sc.nextInt();
                    sc.nextLine();
                    lista.consultar(numConsulta);
                    break;
                    
                case "3":
                    System.out.print("Nombre del canal: ");
                    String nombre = sc.nextLine();

                    System.out.print("Suscriptores: ");
                    long subs = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Videos: ");
                    int vids = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Vistas totales: ");
                    long vistas = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Descripción: ");
                    String desc = sc.nextLine();
                    lista.agregarCanal(nombre, subs, vids, vistas, desc);
                    break;

                case "4":
                    System.out.println("Lista de canales:");
                    lista.imprimirCanal();
                    System.out.println("Selecciona el número del canal que desea eliminar: ");
                    int numEliminar = sc.nextInt();
                    sc.nextLine();
                    lista.eliminar(numEliminar);
                    break;

                case "5":
                    salir = true;
                    System.out.println("Saliste del programa");
                    break;

                default:
                    System.out.println("Opción no válida");
            }
        }

        sc.close();
    }
}


