import java.io.*;
import java.util.ArrayList;

public class ContactBook {
    private ArrayList<Contact> contactsList;
    private final String FILE_NAME = "contacts.txt";

    public ContactBook() {
        contactsList = new ArrayList<>();
        loadFromFile();
    }

    public void addContact(Contact contact) {
        contactsList.add(contact);
        saveToFile();
    }

    public Contact searchByName(String searchName) {
        for (Contact c : contactsList) {
            if (c.getName().toLowerCase().contains(searchName.toLowerCase())) {
                return c;
            }
        }
        return null;
    }

    public void displayAllContacts() {
        if (contactsList.isEmpty()) {
            System.out.println("📭 Your contact book is empty.");
            return;
        }
        System.out.println("\n--- ALL CONTACTS LIST ---");
        for (Contact c : contactsList) {
            System.out.println("▪️ " + c.getName() + " (" + c.getPhoneNumber() + ")");
        }
    }

    private void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Contact c : contactsList) {
                writer.println(c.getName() + "," + c.getPhoneNumber() + "," + c.getEmail());
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error saving data: " + e.getMessage());
        }
    }

    private void loadFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    contactsList.add(new Contact(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
            System.out.println("⚠️ Error loading data: " + e.getMessage());
        }
    }
}