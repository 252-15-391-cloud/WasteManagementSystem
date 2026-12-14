# Waste Management & Reward System

This is our Java OOP project for CSE 214. The program simulates a simple recycling reward system where users enter waste details (Plastic or Aluminum), checks if the waste quality is good enough, calculates the deposit reward, updates the wallet balance, and prints a receipt.

## Team Members

* *Member 1:* [ Supto Ariyan ] |      ID: [252-15-391] |    Contact: [01784242131]
* *Member 2:* [Abdullah Al Jubayer] | ID: [252-15-662] |    Contact: [ 01971681449]
* *Member 3:* [Md Rakib] |            ID:  [252-15-530] |  Contact: [01302777480]
* *Member 4:* [Anonno Khisha]    |    ID: [252-15-420] |    Contact: [01816135529]



## Who Did What

* *[Supto Ariyan]:*
  * Built the main driver class (WasteManagementSystem.java) and handled all user inputs using Scanner.
  * Implemented the complete exception handling system (try-catch-finally, NumberFormatException, IllegalArgumentException) across the project so invalid inputs don't crash the program.
  * Worked on DepositRewardProcessor.java, implementing the deposit rate logic, method overloading (getReward), method overriding (process), wallet balance updates, and receipt generation.

* *[Abdullah Al Jubayer]:*
  * Created the abstract parent class WasteProcessor.java.
  * Set up the basic variables (customerId, wasteType, weight), encapsulation with getters/setters, and waste type checking (Plastic and Aluminum).

* *[Md Rakib]:*
  * Implemented RecyclableWasteProcessor.java by extending WasteProcessor.
  * Added quality score validation (0-100), minimum quality check (>= 50), and the base reward calculation formula.

* *[Anonno Khisha]:*
  * Helped with testing different input cases, debugging constructor parameters, and organizing the project structure and documentation.

## How to Compile and Run

1. Open terminal or command prompt inside the project folder.
2. Go to the src folder:
   ```bash
   cd src