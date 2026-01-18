# Singleton Design Pattern – Complete Guide (Java)

> **Exam-ready + Interview-ready notes** on the **Singleton Design Pattern**, explained step by step with code examples, internals, thread-safety concerns, pros/cons, and real-world usage.

---

## 1. What is Singleton Design Pattern?

**Singleton** is a **Creational Design Pattern** that ensures:

- Only **one instance** of a class exists in the entire application
- That instance is **globally accessible**

---

## 2. Why do we need Singleton?

We use Singleton when:

- Only **one shared object** is required
- Creating multiple objects causes **data inconsistency**
- Resource usage should be **controlled**

### Common use cases

- Database connection
- Configuration manager
- Logger
- Cache manager
- Thread pool
- Spring Beans (default scope)

---

## 3. Core Rules of Singleton

To make a class Singleton:

1. **Private constructor** – prevents `new` keyword usage
2. **Private static instance** – stores the single object
3. **Public static method** – provides global access

---

## 4. Thread-Safe Singleton (Synchronized Method)

```java
public class Singleton {

    private static Singleton instance;

    private Singleton() {
    }

    public static synchronized Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

### How it works internally

- `instance` is static → belongs to class
- `synchronized` ensures only one thread executes the method
- Instance created only once

### Pros

- Thread-safe
- Simple implementation

### Cons

- Performance overhead due to synchronization

---

## 5. Non Thread-Safe Singleton

```java
public class Singleton {

    private static Singleton instance;

    private Singleton() {
    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}
```

### Problem

In a multi-threaded environment, multiple instances can be created.

### Use only when

- Application is strictly single-threaded

---

## 6. Best Practice – Double Checked Locking

```java
public class Singleton {

    private static volatile Singleton instance;

    private Singleton() {}

    public static Singleton getInstance() {
        if (instance == null) {
            synchronized (Singleton.class) {
                if (instance == null) {
                    instance = new Singleton();
                }
            }
        }
        return instance;
    }
}
```

### Why recommended?

- Thread-safe
- High performance
- Synchronization used only once

---

## 7. Eager Initialization

```java
public class Singleton {

    private static final Singleton INSTANCE = new Singleton();

    private Singleton() {}

    public static Singleton getInstance() {
        return INSTANCE;
    }
}
```

### Pros
- Simple
- Thread-safe

### Cons
- Instance created even if unused

---

## 8. Enum Singleton (Best Ever)

```java
public enum Singleton {
    INSTANCE;
}
```

### Why enum is best?

- Thread-safe by default
- Handles serialization automatically
- Prevents reflection attacks
- Recommended by Joshua Bloch

---

## 9. Real-World Example – Database Connection

```java
public class DatabaseConnection {

    private static DatabaseConnection connection;

    private DatabaseConnection() {
        System.out.println("Database Connected");
    }

    public static synchronized DatabaseConnection getInstance() {
        if (connection == null) {
            connection = new DatabaseConnection();
        }
        return connection;
    }
}
```

---

## 10. Advantages

- Controlled access
- Reduced memory usage
- Global access point
- Suitable for shared resources

---

## 11. Disadvantages

- Hard to unit test
- Global state
- Tight coupling
- Can hide dependencies

---

## 12. Singleton vs Static Class

| Feature | Singleton | Static |
|-------|----------|--------|
| Lazy loading | Yes | No |
| Interface support | Yes | No |
| OOP principles | Yes | No |

---

## 13. When NOT to Use Singleton

- Multiple configurations required
- Heavy unit testing
- Dependency Injection preferred

---

## 14. Interview One-Liner

> Singleton is a creational design pattern that ensures a class has only one instance and provides a global access point to it.

---

## 15. Final Recommendation

- ✅ Use **Enum Singleton** where possible
- ✅ Use **Double-Checked Locking** for classic Java
- ❌ Avoid non-thread-safe implementations

---

⭐ If this helped you, consider starring the repository!
