import java.util.Scanner;

public class ContactApp {
    public static void main(String[] args) {
        ContactBook myBook = new ContactBook();
        Scanner scanner = new Scanner(System.in);

        System.out.println("📱 Welcome to your Personal Contact Management App 📱");

        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. View All Contacts");
            System.out.println("2. Add New Contact");
            System.out.println("3. Search Contact by Name");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                myBook.displayAllContacts();

            } else if (choice.equals("2")) {
                System.out.print("Enter Full Name: ");
                String name = scanner.nextLine().trim();
                
                System.out.print("Enter Phone Number: ");
                String phone = scanner.nextLine().trim();
                
                System.out.print("Enter Email Address: ");
                String email = scanner.nextLine().trim();

                if (name.isEmpty() || phone.isEmpty()) {
                    System.out.println("❌ Error: Name and Phone Number cannot be blank!");
                } else {
                    Contact newContact = new Contact(name, phone, email);
                    myBook.addContact(newContact);
                    System.out.println("✅ Contact saved successfully!");
                }

            } else if (choice.equals("3")) {
                System.out.print("Enter name to search for: ");
                String searchName = scanner.nextLine().trim();
                Contact found = myBook.searchByName(searchName);

                if (found != null) {
                    found.displayContact();
                } else {
                    System.out.println("❌ No contact found matching '" + searchName + "'");
                }

            } else if (choice.equals("4")) {
                System.out.println("Closing Contact Book. Goodbye!");
                break;
            } else {
                System.out.println("❌ Invalid option. Please select 1, 2, 3, or 4.");
            }
        }
        scanner.close();
    }
}
    

