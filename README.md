# DCIT 201 Assignment 1: Object-Oriented Programming Principles in Java

**Full name:** Bawa Damian Ayinbila  
**Student ID:** 22455745  
**Public repository:** https://github.com/<your-github-username>/dcit201-assignment1-java-22455745

> Before submission: replace `<your-github-username>` in the repository link with your actual GitHub username after creating and pushing the public repository.

## Folder structure

```text
dcit201-assignment1-java-22455745/
├── .gitignore
├── README.md
├── q1-encapsulation/
├── q2-inheritance/
├── q3-polymorphism/
└── q4-abstraction/
```

## How to compile and run

Use JDK 17 or later. Open a terminal in the relevant question folder, then compile and run its test class:

| Question | Commands |
|---|---|
| Q1 – Encapsulation | `javac *.java` then `java WalletTest` |
| Q2 – Inheritance | `javac *.java` then `java VehicleTest` |
| Q3 – Polymorphism | `javac *.java` then `java PayrollTest` |
| Q4 – Abstraction | `javac *.java` then `java NotificationTest` |

Each question is independent and has no package statement.

---

## Question 1 – Encapsulation (Mobile Money Wallet)

### Output

```text
Valid deposit: true
Invalid deposit (0): false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer to Kojo: true
Transfer to same wallet: false
Transfer to null wallet: false
Withdrawal above balance: false
Withdrawal above daily limit: false
Change PIN: true
Withdrawal with new PIN: true
Invalid phone caught: Phone number must be 10 digits starting with 0.

Final wallets:
Ama Mensah (024****567): GHS 6400.00
Kojo Asare (055****543): GHS 500.00
Ama transactions: 4
Kojo transactions: 1
```

### In your README

**Why is there no `setBalance()` and no `getPin()`?**  
There is no `setBalance()` because the balance must only change through controlled operations such as `deposit()`, `withdraw()` and `transfer()`. These methods check the rules before changing the balance. There is no `getPin()` because a PIN is secret authentication information and should not be exposed to other classes.

**What could go wrong if balance were public?**  
Any part of the program could change the balance directly without depositing or withdrawing properly. For example, code could set the balance to a negative amount or increase it without a real deposit. This would bypass the wallet's rules and make the balance unreliable.

---

## Question 2 – Inheritance (Transport Fares)

### Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina to Legon
20 km fare: GHS 21.00

Reg: GT-2345-24 | Capacity: 4 | A/C: Yes
20 km fare: GHS 48.00

Reg: AS-3456-24 | Capacity: 50 | Company: STC
20 km fare: GHS 55.00

Reg: BA-4567-24 | Capacity: 36 | Company: VIP Jeoun | Wi-Fi: Yes
20 km fare: GHS 105.00
```

### Class hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

### In your README

**Attempt to override `getRegistrationNumber()` in `Taxi`:**  
The method in `Vehicle` is declared `public final`, so Java does not allow a subclass to override it. If the following method is added to `Taxi`:

```java
@Override
public String getRegistrationNumber() {
    return "Taxi registration";
}
```

The compiler reports an error similar to:

```text
getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

**Explanation:**  
The `final` keyword prevents subclasses from changing the implementation of `getRegistrationNumber()`. This keeps the registration-number behaviour consistent for every vehicle type.

---

## Question 3 – Polymorphism (Staff Payroll)

### Output

```text
ID: ST001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 3500.00
ID: ST002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 3500.00
ID: ST003 | Name: Abena Owusu | Role: Commission | Pay: GHS 2500.00
ID: ST004 | Name: Yaw Boateng | Role: Intern | Pay: GHS 1200.00

Total payroll: GHS 10700.00
Default bonus (10%) for Ama Mensah: GHS 350.00
Bonus (15%) for Ama Mensah: GHS 525.00

Employee descriptions:
Ama Mensah receives a fixed monthly salary.
Kojo Asare worked 170.0 hours.
Abena Owusu sold GHS 10000.00.
Yaw Boateng is on a fixed stipend amount.
```

### In your README

**Compile-time polymorphism:**  
The overloaded `calculateBonus()` methods in `Payroll` demonstrate compile-time polymorphism. The compiler chooses the method based on the arguments: one version accepts an `Employee`, while the other accepts an `Employee` and a percentage.

**Run-time polymorphism:**  
The overridden `calculatePay()` and `getRole()` methods demonstrate run-time polymorphism. The program calls these methods through an `Employee` reference, but Java runs the implementation belonging to the actual object.

**Why does each employee print the correct role even though the array type is `Employee[]`?**  
The array stores references of type `Employee`, but each reference points to an actual object such as `HourlyEmployee`, `CommissionEmployee` or `Intern`. When `toString()` calls `getRole()` and `calculatePay()`, Java selects the overridden methods according to the object's actual class. This is dynamic method dispatch.

---

## Question 4 – Abstraction (Student Notification Service)

### Output

```text
SMS to 0241234567 | Message: Your registration has been con... | Cost: GHS 0.05
SMS to 0559876543 | Message: This SMS is intentionally long... | Cost: GHS 0.10
Email to student@example.com | Message: Your assignment results are no... | Cost: GHS 0.00
App push to tok_1234567890 | Message: You have a new announcement. | Cost: GHS 0.00
FAILED: Invalid recipient for SMS: 12345
FAILED: Invalid recipient for Email: invalid-email

Total cost of valid notifications: GHS 0.15

Scheduling valid notifications:
SMS to 0241234567 scheduled for 2026-12-30 09:00
SMS to 0559876543 scheduled for 2026-12-30 09:00
Email to student@example.com scheduled for 2026-12-30 09:00
```

### In your README

**Attempt to create `new Notification(...)`:**  
If this statement is placed inside a `main()` method:

```java
Notification n = new Notification("0241234567", "Hello");
```

The compiler reports an error similar to:

```text
Notification is abstract; cannot be instantiated
```

**Explanation:**  
`Notification` is an abstract class because it represents the general idea of a notification and declares methods that its subclasses must implement. It also contains shared data and behaviour, such as the recipient, message and `send()` method. An object must be created from a concrete subclass such as `SmsNotification`, `EmailNotification` or `PushNotification`.

`Schedulable` is an interface because it defines a capability that different notification classes can implement. SMS and email notifications can be scheduled, while push notifications in this assignment are not schedulable. An interface allows classes to share this capability without forcing every notification type to support it.

---

## Submission checklist

- [ ] Create a **public** GitHub repository named `dcit201-assignment1-java-22449896`.
- [ ] Replace the placeholder GitHub username in the repository link above.
- [ ] Add and commit the files with at least five meaningful commits.
- [ ] Push the repository to GitHub.
- [ ] Open the repository in a private/incognito browser window to confirm that it is public.
- [ ] Download the repository ZIP using GitHub's **Code → Download ZIP** option.
- [ ] Open the ZIP and confirm it contains this README and all four question folders.
- [ ] Upload the ZIP to Sakai.
