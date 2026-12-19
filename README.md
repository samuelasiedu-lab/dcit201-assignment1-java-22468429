# DCIT 201 Assignment 1: Object-Oriented Programming in Java

- Name: Asiedu Samuel
- Student ID: 22468429
- Repository: https://github.com/samuelasiedu-lab/dcit201-assignment1-java-22468429

## How to Run Each Question
- Q1: `cd q1-encapsulation && javac *.java && java WalletTest`
- Q2: `cd q2-inheritance && javac *.java && java VehicleTest`
- Q3: `cd q3-polymorphism && javac *.java && java PayrollTest`
- Q4: `cd q4-abstraction && javac *.java && java NotificationTest`

## Outputs
# Question 1 (Encapsulation)
'''
Deposit 6200: true
Deposit -20: false
Wrong PIN withdraw: false
Withdraw 450: true
Transfer 350 to Nana: true
Withdraw > balance: false
Exceed daily limit: false
Change PIN: true
Rejected phone: Invalid phone
Akosua Mensah (024****234): GHS 5400.00
Nana Osei (055****987): GHS 350.00
'''
# Question 2 (Inheritance)
```
2023 Toyota Corolla | GHS 380.00/day | Car (4 doors) -> 3d: GHS 1275.00, 8d: GHS 3400.00
2024 Haojue Lucky | GHS 140.00/day | Moto (150cc) -> 3d: GHS 420.00, 8d: GHS 952.00
2022 DAF XF | GHS 920.00/day | Truck (12.0t) -> 3d: GHS 5820.00, 8d: GHS 15520.00
2025 BYD Atto 3 | GHS 460.00/day | Car (4 doors) | EV (60kWh) -> 3d: GHS 1363.50, 8d: GHS 3636.00
Direct Car check: 2023 Toyota Corolla
```
# Question 3 (Polymorphism)
```
Kwame Boateng [EMP-101] (Full-Time): GHS 5150.00
Ama Serwaa [EMP-102] (Part-Time): GHS 3380.00
Kojo Appiah [EMP-103] (Contract): GHS 4300.00
Efua Darko [EMP-104] (Full-Time): GHS 6300.00
Total Payroll: GHS 19130.00
```
# Question 4 (Abstraction)
```
Preview: [EMAIL -> asiedu@ug.edu.gh] Assignment 1 rubric posted.
Sent EMAIL to asiedu@ug.edu.gh | Subject: DCIT 201 Grades | Body: Assignment 1 rubric posted.
Preview: [SMS -> 0245511234] MoMo alert: GHS 350.00 received.
Sent SMS to 0245511234: MoMo alert: GHS 350.00 received.
Preview: [PUSH -> Samuel] New message on Sakai.
Sent PUSH to Samuel (dev-accra-01): New message on Sakai.
```
## Notes
- Question 1 (Encapsulation):
 Private fields (`balance`, `pin`, `dailyWithdrawn`) prevent direct tampering. All updates pass through validated methods (`deposit`, `withdraw`, `transfer`, `changePin`), enforcing the GHS 5,000.00 daily withdrawal cap and masking phone digits in `toString()`.
- Question 2 (Inheritance):
 Subclasses (`Car`, `Motorcycle`, `Truck`, `ElectricCar`) extend `Vehicle` and reuse `super` constructors and cost calculations. Attempting to override the `final` method `getVehicleInfo()` in a subclass causes a `javac` compile-time error (`overridden method is final`).
- Question 3 (Polymorphism):
Storing `FullTimeEmployee`, `PartTimeEmployee`, and `ContractEmployee` objects inside a single `List<Employee>` allows `Payroll` to compute salaries dynamically at runtime without type checks.
- Question 4 (Abstraction):
 `Notification` defines the shared template and abstract `send()` contract implemented by `EmailNotification`, `SMSNotification`, and `PushNotification`. Attempting direct instantiation via `new Notification(...)` causes a `javac` compile-time error (`Notification is abstract; cannot be instantiated`).
## AI Usage
I used an AI assistant for (Gemini) troubleshooting code and giving me guides while structuring the four OOP modules (`q1-encapsulation` through `q4-abstraction`), configuring `.gitignore` and `README.md`, and resolving Git workflow steps. Every Java class was manually implemented, compiled with `javac`, tested locally in VS Code, and verified against all assignment requirements before pushing to GitHub. setup guidance and drafting; will verify and test all code myself.
