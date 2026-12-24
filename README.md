DCIT 201 – Assignment 1

Object-Oriented Programming Principles in Java

Student Name: Amponsah Dennis

Student ID: 22454570

GitHub Repository: https://github.com/Amponsah544/dcit201-assignment1-java-22454570

---

Question 1 – Encapsulation

How to run
1. Open the q1-encapsulation folder.
2. Open the terminal in that folder.
3. Compile the program using:
   javac MoMoWallet.java WalletTest.java
4. Run the program using:
   java WalletTest

Program Output
true
false

false
true

true
true

false
Additional withdrawal test:
false
PIN change test:
true
false
true
Invalid phone number test:
Invalid phone number
Final wallet details:
Ama (054****567): GHS 500.00
Kofi (054****543): GHS 0.00
Ama's transaction count: 5
Kofi's transaction count: 2
false
false
Daily limit test:
true
true
false
John (024****567): GHS 2000.00

(Answers to the question provided in the assignment.)

1. Why did you not provide setBalance() and getPin() methods?
I did not provide a setBalance() method because the balance should only change through valid wallet operations such as deposits, withdrawals and transfers. This protects the wallet from unauthorized or incorrect balance changes. I also did not provide a getPin() method because the PIN is confidential information. Allowing other classes to access it could compromise the security of the wallet.

2. What could go wrong if balance were public?
If the balance were public, other classes or users could directly modify it without following the wallet's rules. For example, someone could increase the balance without making a deposit or reduce it without performing a withdrawal. This would compromise the accuracy, security and reliability of the wallet. Therefore, the balance is declared private and accessed through controlled methods.



---

Question 2 – Inheritance
The Vehicle class serves as the parent class. Trotro, Taxi and IntercityBus inherit from Vehicle. VipBus extends IntercityBus and inherits its properties and methods.

      Vehicle
      /   |    \
Trotro  Taxi  IntercityBus
                  |
               VipBus

How to run
Run java Vehicle.java in the terminal

Program Output
Reg: GR12347 | Capacity: 16 Route: Madina
Fare for 20 km: GHS 316.0
--------------------------------
Reg: GA1467 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 60.0
--------------------------------
Reg: AD 236788 | Capacity: 81 | Company: STC
Fare for 20 km: GHS 130.0
--------------------------------
Reg: BA 3671 | Capacity: 90 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 225.0
--------------------------------

Answers to the questions

The getRegistrationNumber() method in the Vehicle class is declared using the final keyword. This prevents subclasses such as Taxi from overriding the method. When I attempted to override it, the compiler produced the error "overridden method is final". This demonstrates that the final keyword prevents method overriding.

---

Question 3 – Polymorphism

How to run
java PayrollTest.java

Program Output

Staff ID: UG001 Name: Kwame Mensah Role: Salaried Pay: 5000.0
Salaried employee
-----------------------
Staff ID: UG002 Name: Ama Boateng Role: Hourly Pay: 3800.0
Hours worked: 180.0
-----------------------
Staff ID: UG003 Name: Kofi Asare Role: Commission Pay: 4000.0
Sales total: GHS 10000.0
-----------------------
Staff ID: UG004 Name: Akosua Owusu Role: Intern Pay: 1200.0
Fixed stipend: GHS 1200.00
-----------------------
Total Payroll: GHS 14000.0
Default Bonus: GHS 500.0
15% Bonus: GHS 750.0

In Your README
Answers to  the question provided in the assignment.
1. Where is compile-time polymorphism demonstrated?

Compile-time polymorphism is demonstrated through method overloading in the Payroll class. The calculateBonus() method has two versions: one accepts an Employee object, while the other accepts an Employee object and a percentage.

2. Where is runtime polymorphism demonstrated?

Runtime polymorphism is demonstrated through method overriding in the employee subclasses. The HourlyEmployee and CommissionEmployee classes override calculatePay() and getRole().

3. Why does each employee display the correct role when stored in an Employee[] array?

Although the array reference type is Employee, each element refers to an actual employee object. Java uses runtime polymorphism to execute the overridden methods belonging to the actual object.

---

Question 4 – Abstraction

How to run
javac *.java
java NotificationTest

Program Output
Channel: SMS | Recipient: 0241234567 | Message: Your registration was successf... | Cost: GHS 0.05
Failure: Invalid recipient
Channel: SMS | Recipient: 0551234567 | Message: This is a long student notific... | Cost: GHS 0.1
Channel: Email | Recipient: student@example.com | Message: Your examination timetable is ... | Cost: GHS 0.0
Channel: Push | Recipient: tok_12345678 | Message: You have a new announcement. | Cost: GHS 0.0

Total Cost: GHS 0.15

Scheduling Notifications:
SMS scheduled for 2027-01-05 09:00
SMS scheduled for 2027-01-05 09:00
Email scheduled for 2027-01-05 09:00

In Your README
Why is Notification an Abstract Class?

Notification is an abstract class because it represents the general idea of a notification rather than a specific notification channel.
It contains shared fields such as recipient and message, a constructor, getters and a final send() method.It also declares abstract methods that subclasses must implement according to their notification channels.An abstract class cannot be instantiated directly. It must be extended by a concrete subclass.

Why is Schedulable an Interface?

Schedulable is an interface because it defines a capability or contract that a class can implement.
It declares the schedule() method without providing the notification-specific implementation.SMS and Email implement Schedulable because they support scheduling, while PushNotification does not.

 Attempting to Instantiate Notification

Attempting to create an object directly from the abstract Notification class produces a compilation error.

compilation error message
NotificationTest.java:59: error: Notification is abstract; cannot be instantiated
    Notification test = new Notification("0241234567", "Hello");



---

AI Usage Declaration

AI tools used: ChatGPT.

Purpose: ChatGPT was used to explain Object-Oriented Programming concepts, clarify assignment requirements, provide guidance on Java syntax, and help identify and understand programming errors.

Student Contribution: All assignment code was written, tested, and understood by me. I used AI assistance for learning and guidance, not to replace my own understanding or implementation.