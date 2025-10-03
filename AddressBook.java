import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class AddressBook {
    private Map<String, String> contacts = new HashMap<>();
    private File file;

    public AddressBook(String filename) {
        this.file = new File(filename);
        load();
    }

    public void load() {
        contacts.clear();
        if (!file.exists()) {
            return;
        }
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length == 2) {
                    contacts.put(parts[0], parts[1]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error al cargar contactos: " + e.getMessage());
        }
    }

    public void save() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                pw.println(entry.getKey() + "," + entry.getValue());
            }
        } catch (IOException e) {
            System.out.println("Error al guardar contactos: " + e.getMessage());
        }
    }

    public void list() {
        System.out.println("\nContactos:");
        if (contacts.isEmpty()) {
            System.out.println("Agenda vacía.");
        } else {
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }
    }

    public void create(String number, String name) {
        if (contacts.containsKey(number)) {
            System.out.println("El número ya existe en la agenda.");
        } else {
            contacts.put(number, name);
            save();
            System.out.println("Contacto agregado correctamente.");
        }
    }

    public void delete(String number) {
        if (contacts.remove(number) != null) {
            save();
            System.out.println("Contacto eliminado correctamente.");
        } else {
            System.out.println("El número no existe en la agenda.");
        }
    }
}

