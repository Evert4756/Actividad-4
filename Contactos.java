import java.util.Scanner;

public class Contactos {
    public static void main(String[] args) {
        AddressBook addressBook = new AddressBook("agenda.csv");
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n Menu de Agenda Telefonica");
            System.out.println("1. Lista de contactos");
            System.out.println("2. Crear contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            option = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (option) {
                case 1 -> addressBook.list();
                case 2 -> {
                    System.out.print("Ingrese el numero: ");
                    String number = scanner.nextLine();
                    System.out.print("Ingrese el nombre: ");
                    String name = scanner.nextLine();
                    addressBook.create(number, name);
                }
                case 3 -> {
                    System.out.print("Ingrese el numero a eliminar: ");
                    String number = scanner.nextLine();
                    addressBook.delete(number);
                }
                case 4 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida.");
            }
        } while (option != 4);

        scanner.close();
    }
}
