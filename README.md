# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

- **Name:** Chantelle Rockson
- **Student ID:** 22473234
- **Repository:** https://github.com/rocktelle-source/dcit201-assignment1-java-22473234

## Project Structure

- `q1-encapsulation/` — `MoMoWallet.java`, `WalletTest.java`
- `q2-inheritance/` — `Vehicle.java`, `Trotro.java`, `Taxi.java`, `IntercityBus.java`, `VipBus.java`, `VehicleTest.java`
- `q3-polymorphism/` — `Employee.java`, `HourlyEmployee.java`, `CommissionEmployee.java`, `Intern.java`, `Payroll.java`, `PayrollTest.java`
- `q4-abstraction/` — `Notification.java`, `Schedulable.java`, `SmsNotification.java`, `EmailNotification.java`, `PushNotification.java`, `NotificationService.java`, `NotificationTest.java`

## How to Compile and Run

Run each question from its folder (no `package` statements; `.class` files are ignored via `.gitignore`):


### Question 1: Encapsulation
```powershell
cd q1-encapsulation
javac *.java
java WalletTest
cd .. 
```


### Question 2: Inheritance
```powershell
cd q2-inheritance
javac *.java
java VehicleTest
cd ..
```

### Question 3: Polymorphism
```powershell
cd q3-polymorphism
javac *.java
java PayrollTest
cd ..
```

### Question 4: Abstraction
```powershell
cd q4-abstraction
javac *.java
java NotificationTest
cd ..
```

## Outputs
### Question 1 (WalletTest)
``` Valid deposit: true
Invalid deposit (-50): false
Wrong PIN withdraw: false
Valid withdraw: true
Transfer to wallet2: true
Withdraw > balance: false
Exceed daily limit: false
Change PIN: true
Caught invalid phone: Phone number must be 10 digits starting with 0.
Ama Mensah (024****567): GHS 800.00 | tx=2
Kwame Boateng (055****543): GHS 400.00 | tx=1
```

### Question 2 (VehicleTest)
``` Reg: GR-1234-24 | Capacity: 15 | Route: Circle - Madina | 20km Fare: GHS 21.00
Reg: GW-4321-24 | Capacity: 4 | A/C: Yes | 20km Fare: GHS 45.60
Reg: GT-8821-23 | Capacity: 45 | Company: STC | 20km Fare: GHS 55.00
Reg: GE-9012-25 | Capacity: 35 | Company: VIP Jeoun | Wi-Fi: Yes | 20km Fare: GHS 97.50
```

### Question 3 (PayrollTest)
```[STF-001] Akua Mensah | Role: Salaried | Pay: GHS 4500.00
[STF-002] Kofi Boateng | Role: Hourly | Pay: GHS 6387.50
[STF-003] Efua Owusu | Role: Commission | Pay: GHS 3200.00
[STF-004] Yaw Agyeman | Role: Intern | Pay: GHS 1200.00
Total Payroll: GHS 15287.50
Bonus (10%) for Efua Owusu: GHS 320.00
Bonus (15%) for Efua Owusu: GHS 480.00
Akua Mensah is on a fixed monthly salary of GHS 4500.00.
Kofi Boateng worked 175.0 hours.
Efua Owusu made GHS 15000.00 in sales.
Yaw Agyeman is on a fixed stipend of GHS 1200.00
```

### Question 4 (NotificationTest)
``` [SMS] To: 0241234567 | Msg: "Dear student, please note that..." | Cost: GHS 0.10
[Email] To: student@ug.edu.gh | Msg: "Lab schedule for next week." | Cost: GHS 0.00
[Push] To: tok_9876543210 | Msg: "New announcement from CS dept." | Cost: GHS 0.00
[SMS] FAILED: Invalid recipient '12345'
Total valid notification cost: GHS 0.10
Scheduled SMS to 0241234567 for 2026-12-28 08:00
Scheduled Email to student@ug.edu.gh for 2026-12-28 08:00
```


## Question Notes
### Q1: Encapsulation
MoMoWallet omits setBalance() and getPin() so external callers cannot bypass validation rules (DAILY_LIMIT, PIN checks, non-negative amounts, and transaction counts) or expose sensitive credentials. Making balance public would allow arbitrary mutations, negative balances, or silent skips of daily-limit and audit tracking.

### Q2: Inheritance
``` Vehicle
 ├── Trotro
 ├── Taxi
 └── IntercityBus
      └── VipBus
  Attempting to override getRegistrationNumber() in Taxi fails at compile time because Vehicle.getRegistrationNumber() is declared final (overridden method is final / cannot override final method), protecting the vehicle's registration identifier from being altered by subclasses.
  ```

### Q3: Polymorphism
Compile-time polymorphism (overloading): Payroll.calculateBonus(Employee e) and Payroll.calculateBonus(Employee e, double percent) are resolved at compile time based on argument types/counts.

Run-time polymorphism (overriding): Calling calculatePay(), getRole(), and toString() through Employee[] uses dynamic dispatch so each object runs its actual subclass implementation (e.g., Employee.toString() calls getRole() and calculatePay() on the runtime instance).

### Q4: Abstraction
Attempting new Notification(...) fails at compile time because Notification is abstract and cannot be instantiated directly (Notification is abstract; cannot be instantiated). Notification is an abstract class because it shares state (recipient, message), constructor/getters, and the final send() template method; Schedulable is an interface because scheduling is an optional capability shared across specific channels (SmsNotification, EmailNotification) without forcing PushNotification into that contract.

## AI Usage Statement
AI tools were used to review requirements, explain compiler/IDE behavior, and structure documentation and verification steps; code was compiled and verified locally with javac and java.