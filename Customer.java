import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Customer class represents a bank customer
 */
public class Customer {
    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String address;
    private LocalDate dateOfBirth;
    private LocalDate registrationDate;

    // Constructor
    public Customer(String customerId, String firstName, String lastName, 
                   String email, String phoneNumber, String address, LocalDate dateOfBirth) {
        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.registrationDate = LocalDate.now();
    }

    // Getters
    public String getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public LocalDate getRegistrationDate() {
        return registrationDate;
    }

    // Display customer information
    public void displayCustomerInfo() {
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║          CUSTOMER INFORMATION                      ║");
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.printf("║ Customer ID:   %-37s ║%n", customerId);
        System.out.printf("║ Name:          %-37s ║%n", getFullName());
        System.out.printf("║ Email:         %-37s ║%n", email);
        System.out.printf("║ Phone:         %-37s ║%n", phoneNumber);
        System.out.printf("║ Address:       %-37s ║%n", address);
        System.out.printf("║ DOB:           %-37s ║%n", dateOfBirth.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.printf("║ Member Since:  %-37s ║%n", registrationDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        System.out.println("╚════════════════════════════════════════════════════╝");
    }

    @Override
    public String toString() {
        return String.format("Customer: %s | ID: %s | Email: %s | Phone: %s", 
            getFullName(), customerId, email, phoneNumber);
    }
}
