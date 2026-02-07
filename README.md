# BankM - Smart Bank Management System

A simple Java-based banking application that allows users to manage their bank accounts with essential banking operations.

## Features

- **Account Registration**: Create a new bank account with username and password
- **Deposit Money**: Add funds to your account
- **Withdraw Money**: Remove funds from your account (with balance validation)
- **Check Balance**: View your current account balance
- **Transaction History**: View all past transactions (deposits, withdrawals, account creation)
- **Secure Login**: Password-protected accounts

## Project Structure

```
Bankm.java
├── BankAccount (Inner class)
│   ├── username (private)
│   ├── password (private)
│   ├── balance (private)
│   ├── history (ArrayList for transactions)
│   └── Methods:
│       ├── login()
│       ├── deposit()
│       ├── withdraw()
│       ├── checkBalance()
│       └── showHistory()
│
└── Bankm (Main class)
    └── main() - Application entry point
```

## How to Run

### Prerequisites
- Java Development Kit (JDK) installed (version 8 or higher)

### Compilation
```bash
javac Bankm.java
```

### Execution
```bash
java Bankm
```

## Usage

1. **Start the Application**: Run the compiled class
2. **Create Account**: Enter your desired username and password
3. **Choose Operations**:
   - Press `1` to Deposit money
   - Press `2` to Withdraw money
   - Press `3` to Check your balance
   - Press `4` to View transaction history
   - Press `5` to Exit the application

## Example Workflow

```
===== WELCOME TO SMART BANK =====
Enter username to register: john_doe
Enter password: pass123
Account created successfully!

--- BANK MENU ---
1. Deposit
2. Withdraw
3. Check Balance
4. Transaction History
5. Exit
Choose an option: 1
Enter amount to deposit: $500
Deposited successfully!
```

## Features in Detail

### Deposit
- Adds specified amount to account balance
- Updates transaction history
- Validates positive amounts

### Withdraw
- Removes specified amount from balance
- Prevents overdraft (checks sufficient funds)
- Updates transaction history
- Validates positive amounts

### Balance Check
- Displays current account balance

### Transaction History
- Shows all transactions from account creation
- Displays deposits and withdrawals with date/balance info

## Limitations

- Single account per session
- No data persistence (account is lost after exit)
- Simple password validation (no encryption)
- Console-based interface (no GUI)

## Future Enhancements

- Multiple user accounts
- Database/file persistence
- Encryption for passwords
- Interest calculation
- Transfer between accounts
- GUI implementation with Swing/JavaFX

## Author
Created for learning Java fundamentals

## License
Free to use and modify
