# Banking System Console Application

A comprehensive Java-based banking system console application with clear formatting and user-friendly interface.

## Features

✅ **Customer Management**
- Register new customers
- Store customer information
- View customer details

✅ **Account Management**
- Create multiple account types (SAVINGS, CHECKING)
- Maintain account balance
- Support multiple accounts per customer

✅ **Banking Operations**
- Deposit money
- Withdraw money
- Transfer money between accounts
- Check account balance

✅ **Transaction Tracking**
- Record all transactions with timestamp
- View complete transaction history
- Display balance after each transaction

✅ **Clear Formatting**
- Box-formatted menus
- Well-organized information display
- Professional console interface

---

## Project Structure

```
Banking System Console/
├── Account.java                    # Account class
├── Customer.java                   # Customer class
├── Transaction.java                # Transaction class
├── Bank.java                       # Bank operations class
├── BankingSystemApplication.java   # Main application class
└── README.md                       # This file
```

---

## How to Compile

Open Command Prompt or PowerShell in the project directory and run:

```bash
javac *.java
```

This will compile all Java files in the current directory.

---

## How to Run

After compilation, run the application with:

```bash
java BankingSystemApplication
```

---

## Usage Guide

### Main Menu Options

1. **Register New Customer** - Register a new customer in the bank
2. **Create New Account** - Create a new account for existing customer
3. **Deposit Money** - Deposit money into an account
4. **Withdraw Money** - Withdraw money from an account
5. **Check Balance** - Check current account balance
6. **Transfer Money** - Transfer money between accounts
7. **View Account Details** - View detailed account information
8. **View Transaction History** - View all transactions for an account
9. **View Customer Information** - View customer profile
10. **View Bank Information** - View overall bank statistics
11. **Exit** - Exit the application

---

## Sample Usage Workflow

### Step 1: Register a Customer
```
Choose Option 1: Register New Customer
Enter:
- First Name: John
- Last Name: Doe
- Email: john.doe@email.com
- Phone: 9876543210
- Address: 123 Main Street
- Date of Birth: 1990-05-15
```

### Step 2: Create an Account
```
Choose Option 2: Create New Account
Enter:
- Customer ID: CUST123
- Initial Balance: 5000
- Account Type: SAVINGS
```

### Step 3: Deposit Money
```
Choose Option 3: Deposit Money
Enter:
- Account Number: ACC1001
- Amount: 2000
```

### Step 4: Check Balance
```
Choose Option 5: Check Balance
Enter:
- Account Number: ACC1001
Result: Account Balance: ₹7000.00
```

### Step 5: View Transaction History
```
Choose Option 8: View Transaction History
Enter:
- Account Number: ACC1001
Display all transactions with dates, amounts, and balances
```

---

## Key Classes

### Account.java
Manages individual bank accounts with:
- Balance management
- Deposit/Withdraw operations
- Money transfers
- Transaction history tracking

### Customer.java
Represents bank customers with:
- Personal information storage
- Customer identification
- Registration date tracking

### Transaction.java
Records individual transactions with:
- Transaction type
- Amount
- Balance after transaction
- Timestamp

### Bank.java
Main banking system controller with:
- Customer registration
- Account creation
- All banking operations
- Account and customer retrieval

### BankingSystemApplication.java
Console interface with:
- Menu-driven interaction
- User input handling
- Formatted output display
- Session management

---

## Input Format Guide

- **Names**: Text input (e.g., John)
- **Amount**: Decimal number (e.g., 5000.50)
- **Date of Birth**: YYYY-MM-DD format (e.g., 1990-05-15)
- **Phone**: Any numeric format (e.g., 9876543210)
- **Email**: Standard email format (e.g., user@domain.com)

---

## System Requirements

- Java 11 or higher
- 100 MB free disk space
- Terminal/Command Prompt access

---

## Notes

- All amounts are in Rupees (₹)
- Customer IDs and Account Numbers are auto-generated
- Transaction history is maintained per account
- All data is stored in memory (not persisted to disk)
- Minimum balance requirements can be added in future versions

---

## Future Enhancements

- Database persistence (MySQL/PostgreSQL)
- User authentication and login system
- Loan management
- Interest calculation
- Bill payment features
- Mobile number verification
- Account deactivation
- Overdraft facility
- Data export to CSV/PDF

---

## License

This is a sample banking system application for educational purposes.

---

## Support

For issues or questions, please review the code comments or modify the application as per your requirements.

**Happy Banking! 🏦**
