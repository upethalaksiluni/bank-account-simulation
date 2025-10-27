# 🏦 Bank Account Simulation

A **Java-based banking system** that simulates real-world bank operations using **Object-Oriented Programming (OOP)** principles.

---

## 📘 Project Description

This project demonstrates **core OOP concepts** — *inheritance, polymorphism, encapsulation,* and *method overriding* — through a practical **bank account management system**.  
The system supports multiple account types, transaction tracking, and rule-based banking operations.

---

## 🚀 Features

✅ Create and manage multiple bank accounts  
✅ Two account types: **Savings Account** & **Current Account**  
✅ Deposit and withdrawal operations with validation  
✅ Real-time account balance updates  
✅ Interest calculation for Savings Accounts  
✅ Overdraft facility for Current Accounts  
✅ Minimum balance requirement enforcement  
✅ Full transaction history with timestamps  

---

## 🧾 Account Types

### 💰 Savings Account
- Minimum balance requirement: `$1000`
- Interest calculation feature
- Limited withdrawal capability
- Protected savings with interest accrual

### 🏢 Current Account
- Overdraft facility for business use
- No minimum balance requirement
- Flexible withdrawal options
- Ideal for frequent transactions

---

## ⚙️ Getting Started

### 🔧 Prerequisites
- Java Development Kit (**JDK 8** or higher)
- **VS Code**, IntelliJ IDEA, or any Java IDE
- **Git**
- **Terminal / Command Prompt**

---

### 💻 Installation

```bash
# Clone the repository
git clone https://github.com/upethalaksiluni/bank-account-simulation.git
cd bank-account-simulation

# Verify structure
ls com/bank/
```

---

## 🧮 How to Compile and Run

### ⚡ Quick Start (Copy & Paste)

**Windows PowerShell**
```bash
javac com/bank/*.java && java com.bank.BankSystem
```

**Windows CMD**
```bash
javac com\bank\*.java
java com.bank.BankSystem
```

**Linux/Mac**
```bash
javac com/bank/*.java && java com.bank.BankSystem
```

---

### 🪜 Step-by-Step Compilation

**Step 1:** Navigate to the project root (where the `com/` folder is).  
**Step 2:** Compile all Java files.
```bash
javac com/bank/*.java
```
**Step 3:** Run the application.
```bash
java com.bank.BankSystem
```

---

### 🧹 Clean Build (Remove Old `.class` Files)

**PowerShell**
```bash
Get-ChildItem -Recurse -Filter "*.class" | Remove-Item -Force
javac com/bank/*.java
java com.bank.BankSystem
```

**CMD**
```bash
del /s *.class
javac com\bank\*.java
java com.bank.BankSystem
```

**Linux/Mac**
```bash
find . -name "*.class" -delete
javac com/bank/*.java
java com.bank.BankSystem
```

---

## 🧠 Usage

When you run the application, you’ll see:

```
========== BANK SYSTEM MENU ==========
1. Create Account
2. Perform Transaction
3. View Account Details
4. View Transaction History
5. Apply Interest (Savings Account)
6. List All Accounts
7. Exit
```

---

### 🧩 Example Workflow

**Create a Savings Account**
```
Select "1" → Create Account
Enter account number: SAV001
Enter account holder name: John Doe
Enter initial balance: 5000
Select account type: 1 (Savings)
Enter interest rate: 3.5
```

**Perform a Deposit**
```
Select "2" → Perform Transaction
Enter account number: SAV001
Select "1" (Deposit)
Enter amount: 1000
```

**View Transaction History**
```
Select "4"
Enter account number: SAV001
```

**Apply Interest**
```
Select "5"
Enter account number: SAV001
Interest calculated & applied
```

---

## 🧱 Project Structure

```
bank-account-simulation/
├── com/
│   └── bank/
│       ├── Account.java              (Base class)
│       ├── SavingsAccount.java       (Inherits from Account)
│       ├── CurrentAccount.java       (Inherits from Account)
│       ├── Transaction.java          (Transaction model)
│       └── BankSystem.java           (Main program)
├── README.md
```

---

## 🧩 Key OOP Concepts Implemented

### 🧬 1. Inheritance
`SavingsAccount` and `CurrentAccount` inherit from `Account`, reusing shared fields and behaviors.

```java
public class SavingsAccount extends Account {
    private double interestRate;
    private double minimumBalance;
}
```

### 🔄 2. Polymorphism
Each account type overrides methods like `withdraw()` for specific rules.

```java
@Override
public void withdraw(double amount) {
    if (balance - amount < minimumBalance) {
        System.out.println("Error: Withdrawal would violate minimum balance");
        return;
    }
    super.withdraw(amount);
}
```

### 🔐 3. Encapsulation
Sensitive data is protected using access modifiers and getter methods.

```java
protected String accountNumber;
protected double balance;
protected List<Transaction> transactionHistory;

public double getBalance() {
    return balance;
}
```

### 🧱 4. Abstraction
The `Transaction` class encapsulates transaction logic with timestamps.

---

## 🧪 Testing Scenarios

### ✅ Test Case 1 — Savings Account with Interest
- Create Account: ACC001 (John Doe)
- Deposit $1000  
- Withdraw $500  
- Apply 3.5% interest  
- View history  

### ✅ Test Case 2 — Current Account with Overdraft
- Create Account: ACC002 (Jane Smith)  
- Withdraw $2500 (Overdraft active)  
- Balance = -$500  
- Deposit $1000 → Balance = $500  

### ✅ Test Case 3 — Error Handling
- Withdraw beyond overdraft → Fails  
- Violate min balance in savings → Fails  
- Negative amounts → Fails  
- Invalid account access → Error  

---

## 🎓 Interview Questions & Answers

**1️⃣ What is Inheritance in Java?**  
Inheritance allows one class to derive from another, reusing code and extending functionality.

**2️⃣ Why Use the `this` Keyword?**  
To reference the current object instance and avoid naming conflicts.

**3️⃣ Method Overriding vs Overloading?**  
- *Overriding:* Redefining a parent method in a subclass.  
- *Overloading:* Same method name, different parameters.

**4️⃣ What is Object Instantiation?**  
Creating an instance of a class using `new`, giving it its own state and behavior.

**5️⃣ Single vs Multiple Inheritance?**  
- *Single:* One parent class (used here)  
- *Multiple:* Multiple parents (not supported in Java).

**6️⃣ What is Encapsulation?**  
Bundling data and behavior together while hiding internal details.

**7️⃣ Constructor Overloading?**  
Defining multiple constructors with different parameter lists.

**8️⃣ Can Static Methods Be Overridden?**  
No — they can only be *hidden*, not overridden.

**9️⃣ What is Runtime Polymorphism?**  
The method called depends on the actual object type at runtime.

```java
Account acc1 = new SavingsAccount(...);
Account acc2 = new CurrentAccount(...);
acc1.withdraw(500);  // Savings logic
acc2.withdraw(2500); // Current logic
```

**🔟 Difference Between Class and Object?**  
- *Class:* Blueprint or template.  
- *Object:* Actual instance created from the class.

---

## 🧰 Technologies Used

| Category | Tool / Technology |
|-----------|------------------|
| Language | **Java** |
| IDE | **VS Code**, IntelliJ IDEA |
| Build Tool | `javac` (Java Compiler) |
| Version Control | **Git & GitHub** |
| JDK Version | **8 or higher** |

---

> 💡 **Tip:**  
> This project is ideal for demonstrating OOP understanding in Java during interviews, internships, or portfolio showcases.

---

**👤 Author:** [Upetha Laksiluni](https://github.com/upethalaksiluni)  
📂 **Repository:** [bank-account-simulation](https://github.com/upethalaksiluni/bank-account-simulation)

---
