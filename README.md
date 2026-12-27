# DCIT 201 Assignment 1

Name: Sarpong Ernestina

Student ID: 22451011

Repository: https://github.com/Anima513/dcit201-assignment1-java-22451011.git

## Question 1

Run (inside the q1-encapsulation folder): `javac *.java` then `java WalletTest`

Output:

```
Valid deposit: true
Invalid deposit: false
Wrong PIN withdrawal: false
Good withdrawal: true
Transfer: true
More than balance: false
Over daily limit: false
Change PIN: true
Transfer to same wallet: false
Transfer to null: false
Caught: Invalid phone number
Ama Mensah (024****567): GHS 9200.00
Kofi Boateng (020****543): GHS 300.00
```

### Answer

There is no setBalance() so the balance can only change through deposit, withdraw and transfer, which check the rules. There is no getPin() so other code cannot read the PIN. If balance were public, any code could set it to any value, even a negative one, skipping the PIN, the daily limit and the transaction count.

## Question 2

Run (inside the q2-inheritance folder): `javac *.java` then `java VehicleTest`

Output:

```
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
Fare for 20 km: GHS 19.00
Reg: GT-5678-23 | Capacity: 4 | A/C: Yes
Fare for 20 km: GHS 48.00
Reg: AS-4321-22 | Capacity: 45 | Company: STC
Fare for 20 km: GHS 50.00
Reg: GW-8765-25 | Capacity: 30 | Company: VIP | Wi-Fi: Yes
Fare for 20 km: GHS 75.00
```

### Answer

```
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Compiler error:

```
Taxi.java:13: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() { return "x"; }
                  ^
  overridden method is final
1 error
```

getRegistrationNumber() is declared final in Vehicle, so a subclass is not allowed to override it.

## Question 3

Run (inside the q3-polymorphism folder): `javac *.java` then `java PayrollTest`

Output:

```
S001 | Akosua Owusu | Salaried | GHS 4000.00
H002 | Yaw Darko | Hourly | GHS 3500.00
C003 | Efua Sam | Commission | GHS 2500.00
I004 | Kojo Antwi | Intern | GHS 1200.00
Total payroll: GHS 11200.0
Bonus (10%): GHS 400.0
Bonus (15%): GHS 600.0
Akosua Owusu is on a fixed amount
Yaw Darko worked 170.0 hours
Efua Sam sold GHS 20000.0
Kojo Antwi is on a fixed amount
```

### Answer

Compile-time polymorphism: the two calculateBonus methods in Payroll. They have the same name but different parameters, so the compiler picks one.

Run-time polymorphism: the overridden calculatePay() and getRole() methods. Java picks the method using the real object, not the array type, so each employee shows the correct role even in an Employee[] array.

## Question 4

Run (inside the q4-abstraction folder): `javac *.java` then `java NotificationTest`

Output:

```
SMS to 0241234567: Lecture moved to 2pm (GHS 0.05)
SMS to 0209876543: AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA... (GHS 0.10)
Email to ama@st.ug.edu.gh: Your results are ready. Check ... (GHS 0.00)
Push to tok_abc12345: Library closes early (GHS 0.00)
Failed: invalid recipient wrong-address
Total cost: GHS 0.15
SMS to 0241234567 scheduled for 2027-01-15 09:00
SMS to 0209876543 scheduled for 2027-01-15 09:00
Email to ama@st.ug.edu.gh scheduled for 2027-01-15 09:00
```

### Answer

Compiler error:

```
NotificationTest.java:8: error: Notification is abstract; cannot be instantiated
        new Notification("a", "b");
        ^
1 error
```

Notification is abstract, so we cannot create an object of it. It has no code yet for getChannel, isValidRecipient and getCost.

Notification is an abstract class because all channels share fields and the send() code. Schedulable is an interface because it is only an ability that some channels have (SMS and email, not push).

## Use of AI

I used an AI tool through a friend write and explain most of the code. It also helped me draft this README. I am positive I will do well in the examination because of this
