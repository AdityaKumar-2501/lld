# 🔗 Association in OOP (Low-Level Design Notes)

> Source: [AlgoMaster – Association](https://algomaster.io/learn/low-level-design/association)

---

## 📌 Table of Contents
- [🔗 Association in OOP (Low-Level Design Notes)](#-association-in-oop-low-level-design-notes)
  - [📌 Table of Contents](#-table-of-contents)
  - [1. The Problem](#1-the-problem)
  - [2. What Is Association?](#2-what-is-association)
  - [3. Implementing Association](#3-implementing-association)
    - [🧠 What's going on?](#-whats-going-on)
  - [4. Multiplicity](#4-multiplicity)
  - [5. Types of Association](#5-types-of-association)
    - [Many-to-Many in code](#many-to-many-in-code)
  - [6. Unidirectional vs Bidirectional](#6-unidirectional-vs-bidirectional)
    - [➡️ Unidirectional](#️-unidirectional)
    - [↔️ Bidirectional](#️-bidirectional)
    - [🧠 What's going on?](#-whats-going-on-1)
  - [7. Association in UML](#7-association-in-uml)
  - [8. Association and Object Lifecycles](#8-association-and-object-lifecycles)
  - [9. Association in LLD Interviews](#9-association-in-lld-interviews)
    - [✅ Interview approach](#-interview-approach)
  - [🎯 Key Takeaways](#-key-takeaways)
    - [One-line memory trick](#one-line-memory-trick)

---

## 1. The Problem

Say we're building a **movie ticket booking system**. Customers browse movies, pick a show, and book tickets.

A `Booking` has a booking ID, seats, total amount, and a status. A booking always belongs to:
- a **Customer** (who booked it)
- a **Show** (what was booked)

*Example: Alice books 2 tickets for the 7 PM show.*

❓ **How do we connect these objects in code?** → **Association**

---

## 2. What Is Association?

> **Association** is a relationship between classes that describes how their objects are connected.

```mermaid
classDiagram
    class Customer {
        -String customerId
        -String name
    }
    class Booking {
        -String bookingId
        -Customer customer
        -Show show
    }
    class Show {
        -String showId
        -String movie
    }
    Booking --> Customer
    Booking --> Show
```

⚠️ **Association does NOT mean ownership or a shared lifecycle.**
`Customer` and `Show` exist on their own. Deleting a booking does **not** delete the customer or the show.

---

## 3. Implementing Association

`Booking` holds **references** to a `Customer` and a `Show` that **already exist**.

```java
enum BookingStatus { PENDING_PAYMENT, CONFIRMED, CANCELLED }

class Customer {
    private final String customerId;
    private final String name;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }
    public String getName() { return name; }
}

class Show {
    private final String showId;
    private final String movie;

    public Show(String showId, String movie) {
        this.showId = showId;
        this.movie = movie;
    }
    public String getMovie() { return movie; }
}

class Booking {
    private final String bookingId;
    private final double totalAmount;
    private BookingStatus status;

    // 🔗 The associations: references to existing objects
    private final Customer customer;
    private final Show show;

    public Booking(String bookingId, Customer customer, Show show, double totalAmount) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        this.totalAmount = totalAmount;
        this.status = BookingStatus.PENDING_PAYMENT;
    }

    public Customer getCustomer() { return customer; }
    public Show getShow() { return show; }
}

public class Main {
    public static void main(String[] args) {
        Customer alice = new Customer("C1", "Alice");   // exists on its own
        Show show = new Show("S1", "Dune");              // exists on its own

        Booking booking = new Booking("B1", alice, show, 500.0); // connects them

        System.out.println(booking.getCustomer().getName() + " booked " + booking.getShow().getMovie());
        // Output: Alice booked Dune
    }
}
```

### 🧠 What's going on?

```mermaid
flowchart LR
    A[Customer object<br/>Alice] -.reference.- B[Booking object<br/>B1]
    C[Show object<br/>Dune 7PM] -.reference.- B
```

- We **don't create** a new Customer or Show inside `Booking`.
- We **pass in** existing objects, and `Booking` stores a reference to each one.
- From a booking, we can reach its customer and its show.

---

## 4. Multiplicity

> **Multiplicity** = how many objects of one class can be linked to one object of another class.

- A customer can have **0 or more** bookings.
- Every booking belongs to **exactly 1** customer.
- → This is a **one-to-many** relationship.

```mermaid
classDiagram
    Customer "1" -- "0..*" Booking
```

| Symbol | Meaning |
|--------|---------|
| `1` | exactly one |
| `0..1` | zero or one (optional) |
| `*` or `0..*` | zero or more (many) |
| `1..*` | one or more |

---

## 5. Types of Association

| Type | Example | Explanation |
|------|---------|-------------|
| **One-to-One** | `Booking` ↔ `Invoice` | A booking has at most one invoice, and each invoice belongs to one booking |
| **One-to-Many** | `Customer` → `Booking` | One customer, many bookings |
| **Many-to-Many** | `Movie` ↔ `Actor` | A movie has many actors, and an actor is in many movies |

```mermaid
classDiagram
    class Booking {
        -Invoice invoice
    }
    class Invoice {
        -String invoiceId
    }
    class Movie {
        -List~Actor~ actors
    }
    class Actor {
        -List~Movie~ movies
    }
    Booking "1" -- "0..1" Invoice : one-to-one
    Movie "*" -- "*" Actor : many-to-many
```

### Many-to-Many in code

```java
import java.util.*;

class Movie {
    private String title;
    private List<Actor> actors = new ArrayList<>();

    public Movie(String title) { this.title = title; }
    public void addActor(Actor actor) { actors.add(actor); }
}

class Actor {
    private String name;
    private List<Movie> movies = new ArrayList<>();

    public Actor(String name) { this.name = name; }
    public void addMovie(Movie movie) { movies.add(movie); }
}
```

Each side keeps a **collection** of objects from the other side.

---

## 6. Unidirectional vs Bidirectional

```mermaid
classDiagram
    direction LR
    class Booking_Uni["Booking (unidirectional)"] {
        -Customer customer
    }
    class Customer_Uni["Customer"] {
        -String name
    }
    Booking_Uni --> Customer_Uni

    class Booking_Bi["Booking (bidirectional)"] {
        -Customer customer
    }
    class Customer_Bi["Customer"] {
        -List~Booking~ bookings
    }
    Booking_Bi <--> Customer_Bi
```

### ➡️ Unidirectional
- `Booking` knows its `Customer`.
- `Customer` does **not** know its bookings.
- Navigation works in **one direction only**.

### ↔️ Bidirectional
- `Booking` → `Customer` **and** `Customer` → `List<Booking>`.
- Navigation works **both ways**.
- ⚠️ Adds complexity: **both sides must stay consistent.**

```java
import java.util.*;

class Customer {
    private String customerId;
    private List<Booking> bookings = new ArrayList<>();

    public Customer(String customerId) { this.customerId = customerId; }

    public void addBooking(Booking booking) { bookings.add(booking); }

    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings); // read-only view
    }
}

class Booking {
    private String bookingId;
    private Customer customer;

    public Booking(String bookingId, Customer customer) {
        this.bookingId = bookingId;
        this.customer = customer;
        // ✅ Keep both sides consistent
        customer.addBooking(this);
    }

    public Customer getCustomer() { return customer; }
}
```

### 🧠 What's going on?

```mermaid
sequenceDiagram
    participant Main
    participant Booking
    participant Customer
    Main->>Booking: new Booking("B1", alice)
    Booking->>Booking: this.customer = alice
    Booking->>Customer: alice.addBooking(this)
    Customer->>Customer: bookings.add(B1)
    Note over Booking,Customer: Both sides now point to each other
```

> 💡 **Rule of thumb:** use **unidirectional by default**. Add bidirectional only when the app actually needs it.

---

## 7. Association in UML

| UML element | Meaning |
|-------------|---------|
| **Solid line** | An association exists |
| **Multiplicity** (`1`, `0..*`) | How many objects take part at each end |
| **Label** (e.g. "makes") | What the relationship means |
| **Open arrowhead** | Navigability (which way you can navigate) |

```mermaid
classDiagram
    class Customer {
        -String name
    }
    class Booking {
        -Customer customer
    }
    Customer "1" <-- "0..*" Booking : makes
```

*In interviews you don't need perfect UML. You do need to explain the relationships, multiplicity, and direction clearly.*

---

## 8. Association and Object Lifecycles

Association does **not** decide when objects are created or deleted.

```mermaid
flowchart TB
    B[❌ Booking deleted / cancelled]
    B --> C[✅ Customer still exists]
    B --> S[✅ Show still exists]
```

Each object has its **own responsibilities and lifecycle**.

> 🔜 Next topics (*Aggregation* and *Composition*) cover relationships where ownership and lifecycle **do** matter.

---

## 9. Association in LLD Interviews

```mermaid
classDiagram
    Ride --> Rider
    Ride --> Driver
    Loan --> Member
    Loan --> BookCopy
    ParkingTicket --> Vehicle
    ParkingTicket --> ParkingSpot
```

| System | Association |
|--------|-------------|
| 🚗 Ride-sharing | `Ride` → `Rider`, `Driver` |
| 📚 Library | `Loan` → `Member`, `BookCopy` |
| 🅿️ Parking lot | `ParkingTicket` → `Vehicle`, `ParkingSpot` |

### ✅ Interview approach
1. Find which objects **need to interact** or hold references to each other.
2. Decide the **direction** (uni or bi).
3. Decide the **multiplicity** (1:1, 1:N, M:N).
4. **Don't add associations** that have no clear purpose (they add coupling).

---

## 🎯 Key Takeaways

- **Association** = a structural relationship showing how objects are connected.
- **Multiplicity** can be one-to-one, one-to-many, or many-to-many.
- **Navigation** can be unidirectional (preferred) or bidirectional (keep both sides in sync).
- Association does **not** imply ownership or a shared lifecycle.
- In LLD: find meaningful relationships, define their limits, and avoid unnecessary coupling.

---

### One-line memory trick
Composition = `I create and own you` \
Aggregation = `You are given to me`  \
Association = `I just use you`


⭐ *Part of my Low-Level Design notes*