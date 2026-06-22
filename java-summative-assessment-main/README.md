# 🚗 Toll Plaza Vehicle System — Java OOP Assessment

## Overview

In this assessment you will design and implement a toll plaza vehicle management system in Java. The system manages two distinct categories of vehicles — **Light Vehicles** and **Heavy Vehicles** — through a shared class hierarchy rooted at `Vehicle`.

Your task is to implement all classes described below, demonstrating the four core OOP principles:

| Principle | Where you'll apply it |
|---|---|
| **Encapsulation** | Private fields, controlled getters/setters, immutable fields |
| **Inheritance** | Two-level hierarchy: `Vehicle` → `LightVehicle`/`HeavyVehicle` → concrete types |
| **Polymorphism** | `getVehicleClass()`, `getTollFee()`, `getTollRate()` behave differently per type |
| **Abstraction** | `Vehicle`, `LightVehicle`, and `HeavyVehicle` are all abstract; concrete types must fulfil the contract |

## Assessment Structure

| Component | Weight | Recommended Time |
|---|---|---|
| Implementation | **50%** | 2 hours |
| Comprehensive Long Question | **50%** | 1 hour |

### Scoring

```
Coding Score  = (tests passed / total tests) × 50%
Long Q Score  = (marks earned / total marks) × 50%

Final Score   = Coding Score + Long Q Score
```

---

## Class Hierarchy

```
Vehicle  (abstract)
├── LightVehicle  (abstract)
│   ├── Motorcycle
│   ├── Car
│   └── Minibus
└── HeavyVehicle  (abstract)
    ├── Truck
    └── Bus
```

---

## Project Structure

```
toll-plaza/
  pom.xml
  src/
    main/java/za/co/wethinkcode/
      Main.java
      model/
        Vehicle.java
        LightVehicle.java
        Motorcycle.java
        Car.java
        Minibus.java
        HeavyVehicle.java
        Truck.java
        Bus.java
      service/
        TollPlaza.java
    test/java/za/co/wethinkcode/
      VehicleTest.java
      LightVehicleTest.java
      HeavyVehicleTest.java
      TollPlazaTest.java
```

> **Do NOT modify any test files or `Main.java`.** All your work goes in `model` and `service`.

---

## Getting Started

```bash
mvn compile
```

Run the test suite at any point to check your progress:

```bash
mvn test
```

---

## Implementation Steps

Work through the steps **in order** — each class builds on the ones before it.

---

### Step 1 — Implement `Vehicle` (Abstract)

**File:** `src/main/java/za/co/wethinkcode/model/Vehicle.java`

`Vehicle` is the root of the entire hierarchy. Every vehicle in the system — whether light or heavy — is a `Vehicle`.

#### Fields

| Field          | Type     | Details                   |
|----------------|----------|---------------------------|
| `licensePlate` | `String` | Private and **immutable** |
| `ownerName`    | `String` | Private and **immutable** |
| `color`        | `String` | Private                   |
| `province`     | `String` | Private                   |

#### Constructor

Accepts `licensePlate`, `ownerName`, `color`, `province`.

#### Methods

| Method                                         | Details                                                                      |
|------------------------------------------------|------------------------------------------------------------------------------|
| `getLicensePlate()`                            | Returns license plate. No setter.                                            |
| `getOwnerName()`                               | Returns owner name. No setter.                                               |
| `getColor()` <br/> `updateColor(String)`       | Getter and setter.                                                           |
| `getProvince()` <br/> `updateProvince(String)` | Getter and setter.                                                           |
| `getFullId()`                                  | Returns `ownerName + " [" + licensePlate + "]"`.                             |
| `toString()`                                   | Returns a summary including owner name and license plate.                    |
| `getVehicleClass()`                            | **Abstract.** Every subclass must provide its own vehicle class description. |

---

### Step 2 — Implement `LightVehicle` (Abstract)

**File:** `src/main/java/za/co/wethinkcode/model/LightVehicle.java`

`LightVehicle` extends `Vehicle` and adds e-tag registration state. It stays abstract because the toll fee and lane access vary by vehicle type.

#### Additional Fields

| Field    | Type      | Details                      |
|----------|-----------|------------------------------|
| `eTagId` | `String`  | Private and **immutable**.   |
| `active` | `boolean` | Private; defaults to `true`. |

#### Constructor

Accepts `licensePlate`, `ownerName`, `color`, `province`, `eTagId`. Calls `super()`. Sets `active` to `true`.

#### Methods

| Method                                  | Details                                                             |
|-----------------------------------------|---------------------------------------------------------------------|
| `getETagId()`                           | Returns e-tag ID. No setter.                                        |
| `isActive()` <br/> `setActive(boolean)` | Getter and setter.                                                  |
| `toString()`                            | Extends parent summary with `eTagId` and active status.             |
| `getTollFee()`                          | **Abstract.** Returns the toll fee in Rands.                        |
| `getLaneAccess()`                       | **Abstract.** Returns a description of lanes this vehicle may use.  |

---

### Step 3 — Implement `Motorcycle`, `Car`, `Minibus`

All three extend `LightVehicle` and implement every abstract method.

> In all three: use the `@Override` annotation on every overridden method.

---

#### `Motorcycle`

|                     | Details                                           |
|---------------------|---------------------------------------------------|
| Extends             | `LightVehicle`                                    |
| Extra fields        | None                                              |
| `TOLL_FEE`          | `public static final double TOLL_FEE = 15.00`     |
| `getTollFee()`      | Returns `TOLL_FEE`                                |
| `getLaneAccess()`   | Returns `"e-Tag lane and cash lane"`              |
| `getVehicleClass()` | Returns `"Motorcycle"`                            |
| `toString()`        | Includes `"Motorcycle"` and parent summary        |

---

#### `Car`

|                     | Details                                                                            |
|---------------------|------------------------------------------------------------------------------------|
| Extends             | `LightVehicle`                                                                     |
| Extra field         | `discountApplied (boolean)` — private, defaults to `false`. Getter and setter.     |
| `TOLL_FEE`          | `public static final double TOLL_FEE = 30.00`                                      |
| `getTollFee()`      | Returns `TOLL_FEE`                                                                 |
| `getLaneAccess()`   | Returns `"e-Tag lane and cash lane"`                                               |
| `getVehicleClass()` | Returns `"Private Car"`                                                            |
| `toString()`        | Includes `"Private Car"` and whether a discount is applied                         |

> Getter: `isDiscountApplied()`. Setter: `applyDiscount(boolean)`.

---

#### `Minibus`

|                     | Details                                                                           |
|---------------------|-----------------------------------------------------------------------------------|
| Extends             | `LightVehicle`                                                                    |
| Extra field         | `taxiAssociation (String)` — private and **immutable**. Getter only, no setter.   |
| Constructor         | Accepts all `LightVehicle` params plus `taxiAssociation`                          |
| `TOLL_FEE`          | `public static final double TOLL_FEE = 45.00`                                     |
| `getTollFee()`      | Returns `TOLL_FEE`                                                                |
| `getLaneAccess()`   | Returns `"Cash lane only"`                                                        |
| `getVehicleClass()` | Returns `"Minibus Taxi"`                                                          |
| `toString()`        | Includes `"Minibus Taxi"` and the taxi association                                |

> **Design Hint — Polymorphism:** Because `Motorcycle`, `Car`, and `Minibus` all extend `LightVehicle`, you can store any of them in a `LightVehicle` variable and call `getTollFee()` or `getLaneAccess()`. Java will automatically call the right version at runtime. This is polymorphism in action.

---

### Step 4 — Implement `HeavyVehicle` (Abstract)

**File:** `src/main/java/za/co/wethinkcode/model/HeavyVehicle.java`

`HeavyVehicle` extends `Vehicle` and adds commercial operator state. Like `LightVehicle`, it stays abstract because the toll rate and freight class differ per type.

#### Additional Fields

| Field        | Type     | Details                    |
|--------------|----------|----------------------------|
| `operatorId` | `String` | Private and **immutable**. |
| `axleCount`  | `int`    | Private                    |

#### Constructor

Accepts `licensePlate`, `ownerName`, `color`, `province`, `operatorId`, `axleCount`. Calls `super()`.

#### Methods

| Method                                              | Details                                                                                    |
|-----------------------------------------------------|--------------------------------------------------------------------------------------------|
| `getOperatorId()`                                   | Returns operator ID. No setter.                                                            |
| `getAxleCount()` <br/> `updateAxleCount(int)`       | Getter and setter. Setter throws `IllegalArgumentException` if value is less than `2`.     |
| `toString()`                                        | Extends parent summary with `operatorId` and `axleCount`.                                  |
| `getTollRate()`                                     | **Abstract.** Returns the toll rate in Rands.                                              |
| `getFreightClass()`                                 | **Abstract.** Returns a description of the freight or transport class.                     |

---

### Step 5 — Implement `Truck` and `Bus`

Both extend `HeavyVehicle` and implement every abstract method.

---

#### `Truck`

|                     | Details                                                                      |
|---------------------|------------------------------------------------------------------------------|
| Extends             | `HeavyVehicle`                                                               |
| Extra fields        | `freightType (String)` — mutable. `permitNumber (String)` — **immutable**.   |
| `BASE_RATE`         | `public static final double BASE_RATE = 120.00`                              |
| `RATE_PER_AXLE`     | `public static final double RATE_PER_AXLE = 30.00`                           |
| `getTollRate()`     | Returns `BASE_RATE + (axleCount × RATE_PER_AXLE)`                            |
| `getFreightClass()` | Returns `"General and bulk freight"`                                         |
| `getVehicleClass()` | Returns `"Truck (" + freightType + ")"`                                      |
| `toString()`        | Includes freight type and permit number                                      |

> Getter: `getFreightType()`. Setter: `updateFreightType(String)`. Getter for permit: `getPermitNumber()`.

---

#### `Bus`

|                     | Details                                                        |
|---------------------|----------------------------------------------------------------|
| Extends             | `HeavyVehicle`                                                 |
| Extra field         | `route (String)` — mutable.                                    |
| `FLAT_RATE`         | `public static final double FLAT_RATE = 80.00`                 |
| `getTollRate()`     | Returns `FLAT_RATE` — fixed, regardless of axle count          |
| `getFreightClass()` | Returns `"Passenger transport"`                                |
| `getVehicleClass()` | Returns `"Bus (" + route + ")"`                                |
| `toString()`        | Includes route information                                     |

> Getter: `getRoute()`. Setter: `updateRoute(String)`.

---

### Step 6 — Implement `TollPlaza`

**File:** `src/main/java/za/co/wethinkcode/service/TollPlaza.java`

`TollPlaza` ties the system together. The reporting methods here are where **polymorphism is most visible** — they work with `LightVehicle` and `HeavyVehicle` references, calling overridden methods without knowing the concrete type.

#### Fields

| Field           | Type                 | Details                                  |
|-----------------|----------------------|------------------------------------------|
| `plazaName`     | `String`             | Private and immutable.                   |
| `lightVehicles` | `List<LightVehicle>` | Private. All registered light vehicles.  |
| `heavyVehicles` | `List<HeavyVehicle>` | Private. All registered heavy vehicles.  |

#### Constructor

Accepts `plazaName`. Initialises both lists as empty `ArrayList`s.

#### Methods

| Method                                   | Details                                                                                       |
|------------------------------------------|-----------------------------------------------------------------------------------------------|
| `addLightVehicle(LightVehicle)`          | Adds a light vehicle to the list.                                                             |
| `removeLightVehicle(String eTagId)`      | Removes by e-tag ID. Throws `IllegalArgumentException` if not found.                          |
| `findLightVehicle(String eTagId)`        | Returns the `LightVehicle` or `null` if not found.                                            |
| `getLightVehicles()`                     | Returns `Collections.unmodifiableList(lightVehicles)`.                                        |
| `getActiveLightVehicles()`               | Returns a **new** list of light vehicles where `isActive()` is `true`.                        |
| `addHeavyVehicle(HeavyVehicle)`          | Adds a heavy vehicle.                                                                         |
| `findHeavyVehicle(String operatorId)`    | Returns the `HeavyVehicle` or `null` if not found.                                            |
| `getHeavyVehicles()`                     | Returns `Collections.unmodifiableList(heavyVehicles)`.                                        |
| `getTotalTollRevenue()`                  | Sums `getTollFee()` for all **active** light vehicles. Returns `0.0` if none.                 |
| `getTotalHeavyVehicleRevenue()`          | Sums `getTollRate()` for all heavy vehicles. Returns `0.0` if none.                           |
| `printAllVehicleClasses()`               | Calls `getVehicleClass()` on every `Vehicle` (light + heavy) and prints each to `System.out`. |
| `getPlazaName()`                         | Returns the plaza name.                                                                       |

---

## Comprehension Questions

Answer all five questions in the `answers.txt` file provided in your repository. Write in full sentences. Where questions ask for code examples, keep them short and focused.

---

### Question 1 — Object-Oriented Programming **(10 marks)**

A colleague reviews your streaming platform code and says: *"Why did you split this into so many classes? One big class would have been simpler."* Using specific examples from the code you implemented, push back on this claim. For each of the four OOP principles — Encapsulation, Abstraction, Inheritance, and Polymorphism — explain what it contributes to the design and what would concretely break or become harder if you removed it.

---

### Question 2 — Problem Statements **(10 marks)**

A product manager hands you the following brief: *"Build something that lets people subscribe and watch content."* As a developer, explain why this brief is not enough to begin writing code. Rewrite it as a proper problem statement covering the context, who the users are, what problem is being solved, what the system must do, and what constraints apply. Then explain how two specific decisions in your implementation were shaped by having a clear problem statement.

---

### Question 3 — Test-Driven Development **(8 marks)**

Your classmate says: *"I don't write tests — if my code compiles and the output looks right when I run it manually, that's enough."* Respond to this. Explain what unit testing is and why compilation and manual checks are not sufficient. Give two specific examples of bugs in a streaming platform system that tests would catch but a quick visual check would miss. Then explain what TDD is, how it differs from testing after the fact, and what advantage it would have given your classmate on this assessment.

---

### Question 4 — Abstract Classes and the Inheritance Contract **(5 marks)**

A teammate suggests a change to your code: instead of declaring `getMonthlyFee()` and `getContentAccess()` as abstract methods on `Subscriber`, they want to make them concrete methods that return `-1` and `""` as defaults — so subclasses can override them if they want to. Explain what problem this creates. What guarantee does an abstract method provide that a concrete default method does not? What could go wrong at runtime if a developer forgets to override one of these methods? Support your answer with a short code example.

---

### Question 5 — Robot Worlds: Technical Reflection **(10 marks)**

You worked on a Greenfield project called Robot Worlds during this programme. Describe the project from a technical perspective. Your answer should address the key concepts and decisions that governed the system — such as the architecture, communication between components, how OOP principles were applied, and how correctness was ensured through testing.

Do not describe minor robot behaviours. Focus on the technical foundations that held the system together.

*Keep moving! 🚦*
