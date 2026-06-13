public class Contact {
    private String name;
    private String phoneNumber;
    private String email;

    public Contact(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getName() { return name; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getEmail() { return email; }

    public void displayContact() {
        System.out.println("\n👤 Contact Details:");
        System.out.println("-------------------------");
        System.out.println("Name:         " + name);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Email:        " + email);
        System.out.println("-------------------------");
    }
}
    

