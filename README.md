# Java Optional - Complete Documentation

## Table of Contents
1. [Introduction](#introduction)
2. [The Null Problem](#the-null-problem)
3. [What is Optional?](#what-is-optional)
4. [Creating Optional Objects](#creating-optional-objects)
5. [Checking for Values](#checking-for-values)
6. [Retrieving Values](#retrieving-values)
7. [Providing Default Values](#providing-default-values)
8. [Transforming Values](#transforming-values)
9. [Filtering Values](#filtering-values)
10. [Chaining Operations](#chaining-operations)
11. [Best Practices](#best-practices)
12. [Common Pitfalls](#common-pitfalls)
13. [Real-World Examples](#real-world-examples)

---

## Introduction

`Optional` is a container class introduced in Java 8 to handle the absence of values explicitly. Instead of using `null` to represent "no value", Optional provides a type-safe way to express that a value might be absent.

**Package**: `java.util.Optional`

**Purpose**:
- Eliminate `NullPointerException`
- Make code more readable and expressive
- Force developers to handle absent values explicitly

---

## The Null Problem

### Without Optional - Traditional Approach

```java
public class UserService {
    public String getUserEmail(User user) {
        if (user != null) {
            if (user.getEmail() != null) {
                return user.getEmail().toLowerCase();
            }
        }
        return "no-email@example.com";
    }
}
```

**Problems:**
- Easy to forget null checks
- Code becomes nested and hard to read
- `NullPointerException` at runtime
- No clear indication that a value might be missing

### The Billion Dollar Mistake

```java
User user = findUser(123);  // Returns null
String email = user.getEmail();  // 💥 NullPointerException!
```

Tony Hoare, who invented null references, called it his "billion-dollar mistake" because of the countless bugs and crashes it has caused.

---

## What is Optional?

Optional is a **container object** that may or may not contain a non-null value.

```java
// Think of Optional as a box
Optional<String> box = Optional.of("Hello");  // Box with value
Optional<String> emptyBox = Optional.empty(); // Empty box
```

**Key Characteristics:**
- Immutable (once created, cannot be changed)
- Can contain at most one value
- Forces explicit handling of absent values
- Provides functional-style methods for transformation

---

## Creating Optional Objects

### Method 1: `Optional.of(value)`

Creates an Optional with a **non-null** value. Throws `NullPointerException` if value is null.

```java
// ✅ Correct usage
Optional<String> name = Optional.of("John");
System.out.println(name.get()); // Output: John

// ❌ This will throw NullPointerException
String nullValue = null;
Optional<String> invalid = Optional.of(nullValue); // 💥 Error!
```

**Use when:** You're **absolutely sure** the value is not null.

---

### Method 2: `Optional.ofNullable(value)`

Creates an Optional that **may contain null**. If null, returns `Optional.empty()`.

```java
String email = getUserEmailFromDatabase(); // Might return null

// ✅ Safe way
Optional<String> optionalEmail = Optional.ofNullable(email);

// Example outputs:
// If email = "user@example.com" → Optional[user@example.com]
// If email = null → Optional.empty
```

**Use when:** You're **not sure** if the value is null (most common case).

---

### Method 3: `Optional.empty()`

Creates an **empty** Optional (no value present).

```java
Optional<String> emptyOptional = Optional.empty();
System.out.println(emptyOptional); // Output: Optional.empty
```

**Use when:** You **know** there's no value to represent.

---

### Comparison Table

| Method | Input | Result | Throws Exception? |
|--------|-------|--------|-------------------|
| `of(value)` | Non-null value | Optional with value | Yes, if value is null |
| `ofNullable(value)` | Any value | Optional with value or empty | No |
| `empty()` | None | Empty Optional | No |

---

## Checking for Values

### Method: `isPresent()`

Returns `true` if a value is present, `false` otherwise.

```java
Optional<String> name = Optional.of("Alice");
Optional<String> emptyName = Optional.empty();

if (name.isPresent()) {
    System.out.println("Name exists!");  // This prints
}

if (emptyName.isPresent()) {
    System.out.println("This won't print");
}
```

---

### Method: `isEmpty()` (Java 11+)

Returns `true` if no value is present, `false` otherwise.

```java
Optional<String> empty = Optional.empty();

if (empty.isEmpty()) {
    System.out.println("No value present");  // This prints
}
```

**Note:** `isEmpty()` is the opposite of `isPresent()`.

---

### Method: `ifPresent(Consumer)`

Executes the given action **only if** a value is present.

```java
Optional<String> name = Optional.of("Bob");

// Traditional way (avoid this)
if (name.isPresent()) {
    System.out.println(name.get());
}

// ✅ Better way - functional style
name.ifPresent(n -> System.out.println(n));
// Or using method reference
name.ifPresent(System.out::println);
```

**Real-world example:**
```java
Optional<User> user = findUserById(123);

// Send email only if user exists
user.ifPresent(u -> sendEmail(u.getEmail()));
```

---

### Method: `ifPresentOrElse(Consumer, Runnable)` (Java 9+)

Executes first action if value is present, otherwise executes second action.

```java
Optional<String> name = Optional.ofNullable(getUserName());

name.ifPresentOrElse(
    n -> System.out.println("Hello, " + n),     // If present
    () -> System.out.println("Hello, Guest")    // If empty
);
```

---

## Retrieving Values

### Method: `get()`

Returns the value if present, otherwise throws `NoSuchElementException`.

```java
Optional<String> name = Optional.of("Charlie");
String value = name.get(); // "Charlie"

Optional<String> empty = Optional.empty();
String error = empty.get(); // 💥 NoSuchElementException!
```

**⚠️ WARNING:** Using `get()` without checking is considered **bad practice**. It defeats the purpose of Optional!

```java
// ❌ BAD - This is just like using null!
if (optional.isPresent()) {
    String value = optional.get();
}

// ✅ GOOD - Use orElse or other methods instead
String value = optional.orElse("default");
```

---

## Providing Default Values

### Method: `orElse(defaultValue)`

Returns the value if present, otherwise returns the **default value**.

```java
Optional<String> name = Optional.empty();
String result = name.orElse("Unknown");
System.out.println(result); // Output: Unknown

Optional<String> existingName = Optional.of("David");
String result2 = existingName.orElse("Unknown");
System.out.println(result2); // Output: David
```

**Real-world example:**
```java
public String getUserDisplayName(int userId) {
    Optional<User> user = findUserById(userId);
    return user.map(User::getName)
               .orElse("Anonymous User");
}
```

**⚠️ Important:** The default value is **always evaluated**, even if not needed!

```java
// This ALWAYS calls generateDefault(), even if value exists!
optional.orElse(generateDefault());
```

---

### Method: `orElseGet(Supplier)`

Returns the value if present, otherwise **calls the supplier** to get default value.

```java
Optional<String> name = Optional.empty();
String result = name.orElseGet(() -> "Generated: " + System.currentTimeMillis());
```

**Key difference from `orElse`:**
```java
// orElse - ALWAYS executes (bad for expensive operations)
String result1 = optional.orElse(expensiveOperation());

// orElseGet - ONLY executes if empty (better performance)
String result2 = optional.orElseGet(() -> expensiveOperation());
```

**Performance comparison:**
```java
Optional<String> name = Optional.of("Existing");

// This ALWAYS runs expensiveDatabaseCall()
name.orElse(expensiveDatabaseCall());

// This NEVER runs expensiveDatabaseCall() (value exists)
name.orElseGet(() -> expensiveDatabaseCall());
```

**Rule of thumb:**
- Use `orElse()` for simple values: `orElse("default")`
- Use `orElseGet()` for computed values: `orElseGet(() -> compute())`

---

### Method: `orElseThrow()`

Returns the value if present, otherwise **throws exception**.

```java
// Java 10+ - throws NoSuchElementException
Optional<String> empty = Optional.empty();
String value = empty.orElseThrow();

// Custom exception
Optional<User> user = findUserById(123);
User u = user.orElseThrow(() -> 
    new UserNotFoundException("User not found: " + 123)
);
```

**Real-world example:**
```java
public User getMandatoryUser(int userId) {
    return findUserById(userId)
        .orElseThrow(() -> new IllegalArgumentException(
            "User ID " + userId + " is required but not found"
        ));
}
```

---

### Comparison Table

| Method | When to Use | Performance |
|--------|-------------|-------------|
| `orElse(value)` | Simple, pre-computed defaults | Always evaluates default |
| `orElseGet(supplier)` | Expensive or computed defaults | Lazy evaluation |
| `orElseThrow()` | Value must exist (mandatory) | Throws exception |

---

## Transforming Values

### Method: `map(Function)`

Transforms the value inside Optional **if present**. Returns new Optional.

```java
Optional<String> name = Optional.of("john");

// Transform to uppercase
Optional<String> upperName = name.map(String::toUpperCase);
System.out.println(upperName.get()); // Output: JOHN

// If empty, map returns empty Optional
Optional<String> empty = Optional.empty();
Optional<String> result = empty.map(String::toUpperCase);
System.out.println(result); // Output: Optional.empty
```

**Chaining transformations:**
```java
Optional<String> email = Optional.of("  USER@EXAMPLE.COM  ");

String cleaned = email
    .map(String::trim)              // Remove spaces
    .map(String::toLowerCase)       // Convert to lowercase
    .orElse("no-email");

System.out.println(cleaned); // Output: user@example.com
```

**Real-world example:**
```java
public Optional<Integer> getUserAge(int userId) {
    return findUserById(userId)
        .map(User::getBirthDate)
        .map(birthDate -> calculateAge(birthDate));
}
```

---

### Method: `flatMap(Function)`

Similar to `map()`, but used when the function **returns an Optional**.

**The Problem with `map()`:**
```java
class User {
    private Optional<Address> address;
    public Optional<Address> getAddress() { return address; }
}

class Address {
    private Optional<String> city;
    public Optional<String> getCity() { return city; }
}

Optional<User> user = findUser(123);

// Using map() - returns Optional<Optional<String>> 😱
Optional<Optional<String>> nestedCity = user.map(User::getAddress)
                                            .map(addr -> addr.map(Address::getCity));
```

**The Solution with `flatMap()`:**
```java
// Using flatMap() - returns Optional<String> ✅
Optional<String> city = user
    .flatMap(User::getAddress)      // Optional<Address>
    .flatMap(Address::getCity);     // Optional<String>

String cityName = city.orElse("Unknown City");
```

**Rule of thumb:**
- Use `map()` when function returns **regular value**: `T → R`
- Use `flatMap()` when function returns **Optional**: `T → Optional<R>`

**Another example:**
```java
public Optional<String> getUserCountry(int userId) {
    return findUserById(userId)           // Optional<User>
        .flatMap(User::getAddress)        // Optional<Address>
        .flatMap(Address::getCountry)     // Optional<String>
        .map(String::toUpperCase);        // Optional<String>
}
```

---

### Visual Comparison: map vs flatMap

```java
// map: transforms value
Optional.of("hello")
    .map(s -> s.toUpperCase())     // Function returns String
    // Result: Optional["HELLO"]

// flatMap: flattens nested Optional
Optional.of("hello")
    .flatMap(s -> Optional.of(s.toUpperCase()))  // Function returns Optional<String>
    // Result: Optional["HELLO"] (not Optional<Optional<String>>)
```

---

## Filtering Values

### Method: `filter(Predicate)`

Keeps the value **only if** it matches the condition. Otherwise returns `Optional.empty()`.

```java
Optional<Integer> age = Optional.of(25);

// Keep only if age >= 18
Optional<Integer> adult = age.filter(a -> a >= 18);
System.out.println(adult); // Output: Optional[25]

Optional<Integer> child = age.filter(a -> a < 18);
System.out.println(child); // Output: Optional.empty
```

**Real-world examples:**

**1. Validate email format:**
```java
Optional<String> email = Optional.of("user@example.com");

Optional<String> validEmail = email.filter(e -> e.contains("@"));
String result = validEmail.orElse("Invalid email");
```

**2. Filter active users:**
```java
public Optional<User> getActiveUser(int userId) {
    return findUserById(userId)
        .filter(User::isActive)
        .filter(u -> !u.isBanned());
}
```

**3. Validate age range:**
```java
Optional<User> user = findUser(123);

Optional<User> eligibleUser = user
    .filter(u -> u.getAge() >= 18)
    .filter(u -> u.getAge() <= 65);

eligibleUser.ifPresentOrElse(
    u -> System.out.println("Eligible: " + u.getName()),
    () -> System.out.println("Not eligible")
);
```

**4. Password strength validation:**
```java
public Optional<String> validatePassword(String password) {
    return Optional.ofNullable(password)
        .filter(p -> p.length() >= 8)
        .filter(p -> p.matches(".*[A-Z].*"))     // Has uppercase
        .filter(p -> p.matches(".*[0-9].*"));    // Has digit
}
```

---

## Chaining Operations

The real power of Optional comes from **chaining** multiple operations together.

### Example 1: User Profile Processing

```java
public String getUserCityDisplay(int userId) {
    return findUserById(userId)                    // Optional<User>
        .filter(User::isActive)                    // Keep only active
        .flatMap(User::getProfile)                 // Optional<Profile>
        .flatMap(Profile::getAddress)              // Optional<Address>
        .map(Address::getCity)                     // Optional<String>
        .map(String::toUpperCase)                  // Transform
        .orElse("NO CITY");                        // Default
}
```

### Example 2: Order Processing

```java
public double calculateDiscount(int orderId) {
    return findOrderById(orderId)                  // Optional<Order>
        .filter(order -> order.getTotal() > 100)   // Minimum order value
        .flatMap(Order::getCustomer)               // Optional<Customer>
        .filter(Customer::isPremium)               // Premium only
        .map(Customer::getDiscountRate)            // Optional<Double>
        .orElse(0.0);                              // No discount
}
```

### Example 3: Configuration Loading

```java
public String getConfigValue(String key) {
    return Optional.ofNullable(System.getProperty(key))  // Check system property
        .or(() -> Optional.ofNullable(                   // Java 9+: fallback
            System.getenv(key)))                          // Check environment
        .or(() -> loadFromConfigFile(key))               // Check config file
        .orElse("default-value");                        // Final default
}
```

---

## Best Practices

### ✅ DO: Use Optional as Return Type

```java
// ✅ Good - clearly indicates value might be absent
public Optional<User> findUserById(int id) {
    User user = database.query(id);
    return Optional.ofNullable(user);
}
```

### ❌ DON'T: Use Optional as Method Parameter

```java
// ❌ Bad - forces caller to wrap value
public void updateUser(Optional<String> email) {
    email.ifPresent(e -> saveEmail(e));
}

// ✅ Good - use method overloading or nullable parameter
public void updateUser(String email) {
    if (email != null) {
        saveEmail(email);
    }
}
```

### ❌ DON'T: Use Optional for Fields

```java
// ❌ Bad - wastes memory, breaks serialization
public class User {
    private Optional<String> email;
}

// ✅ Good - use null for absent fields
public class User {
    private String email;  // Can be null
    
    public Optional<String> getEmail() {
        return Optional.ofNullable(email);
    }
}
```

### ❌ DON'T: Use Optional for Collections

```java
// ❌ Bad - empty collection already represents "no values"
public Optional<List<User>> getUsers() {
    return Optional.of(new ArrayList<>());
}

// ✅ Good - return empty collection
public List<User> getUsers() {
    return new ArrayList<>();  // or Collections.emptyList()
}
```

### ✅ DO: Use Functional Style

```java
// ❌ Bad - defeats the purpose of Optional
Optional<String> name = getName();
if (name.isPresent()) {
    System.out.println(name.get());
}

// ✅ Good - functional style
getName().ifPresent(System.out::println);
```

### ✅ DO: Chain Operations

```java
// ❌ Bad - nested if statements
Optional<User> user = findUser(123);
if (user.isPresent()) {
    Optional<Address> address = user.get().getAddress();
    if (address.isPresent()) {
        String city = address.get().getCity();
    }
}

// ✅ Good - clean chain
String city = findUser(123)
    .flatMap(User::getAddress)
    .map(Address::getCity)
    .orElse("Unknown");
```

---

## Common Pitfalls

### Pitfall 1: Using `get()` Without Checking

```java
// ❌ Dangerous - can throw NoSuchElementException
Optional<String> name = Optional.empty();
String value = name.get();  // 💥 Exception!

// ✅ Safe alternatives
String value1 = name.orElse("default");
String value2 = name.orElseGet(() -> "default");
name.ifPresent(n -> System.out.println(n));
```

### Pitfall 2: `orElse()` Always Executes

```java
// ❌ Inefficient - method always runs
Optional<String> name = Optional.of("Exists");
String result = name.orElse(expensiveDatabaseCall());  // Runs even though not needed!

// ✅ Efficient - method only runs if empty
String result = name.orElseGet(() -> expensiveDatabaseCall());
```

### Pitfall 3: Creating Nested Optionals

```java
// ❌ Wrong - Optional<Optional<String>>
Optional<Optional<String>> nested = Optional.of(Optional.of("value"));

// ✅ Correct - use flatMap
Optional<String> flat = someOptional.flatMap(this::methodReturningOptional);
```

### Pitfall 4: Returning Null from Optional Method

```java
// ❌ Very bad - defeats the purpose!
public Optional<User> findUser(int id) {
    return null;  // 💥 Defeats the purpose of Optional!
}

// ✅ Correct
public Optional<User> findUser(int id) {
    return Optional.empty();
}
```

### Pitfall 5: Using `of()` with Nullable Values

```java
String maybeNull = getUserInput();

// ❌ Dangerous - throws NullPointerException if null
Optional<String> opt = Optional.of(maybeNull);

// ✅ Safe
Optional<String> opt = Optional.ofNullable(maybeNull);
```

---

## Real-World Examples

### Example 1: REST API Response Handler

```java
public class UserController {
    
    public ResponseEntity<UserDTO> getUser(@PathVariable int id) {
        return userService.findById(id)
            .map(user -> ResponseEntity.ok(toDTO(user)))
            .orElse(ResponseEntity.notFound().build());
    }
    
    public String getUserDisplayName(@PathVariable int id) {
        return userService.findById(id)
            .map(User::getName)
            .filter(name -> !name.isEmpty())
            .orElse("Anonymous");
    }
}
```

### Example 2: Configuration Service

```java
public class ConfigService {
    
    public String getConfig(String key) {
        return Optional.ofNullable(cache.get(key))              // Try cache
            .or(() -> Optional.ofNullable(database.get(key)))   // Try database
            .or(() -> loadDefault(key))                         // Try defaults
            .filter(value -> !value.isEmpty())                  // Validate
            .orElseThrow(() -> new ConfigNotFoundException(key));
    }
}
```

### Example 3: Shopping Cart Discount Calculator

```java
public class DiscountService {
    
    public double calculateDiscount(Cart cart) {
        return Optional.ofNullable(cart)
            .filter(c -> c.getTotal() > 50)           // Minimum purchase
            .flatMap(Cart::getCoupon)                 // Get coupon if exists
            .filter(Coupon::isValid)                  // Check validity
            .map(Coupon::getDiscountPercent)          // Get discount
            .map(discount -> cart.getTotal() * discount / 100)
            .orElse(0.0);
    }
}
```

### Example 4: User Authentication

```java
public class AuthService {
    
    public Optional<User> authenticate(String username, String password) {
        return findUserByUsername(username)
            .filter(user -> user.isActive())
            .filter(user -> passwordMatches(user, password))
            .filter(user -> !user.isLocked());
    }
    
    public void login(String username, String password) {
        authenticate(username, password)
            .ifPresentOrElse(
                user -> createSession(user),
                () -> throw new AuthenticationException("Invalid credentials")
            );
    }
}
```

### Example 5: Data Processing Pipeline

```java
public class DataProcessor {
    
    public Optional<ProcessedData> process(RawData data) {
        return Optional.ofNullable(data)
            .filter(this::validate)                    // Validate input
            .map(this::clean)                          // Clean data
            .map(this::transform)                      // Transform
            .filter(this::qualityCheck)                // Quality check
            .map(this::enrich);                        // Enrich with metadata
    }
}
```

---

## Quick Reference

### Creation Methods
```java
Optional.of(value)              // Non-null value
Optional.ofNullable(value)      // Possibly null value
Optional.empty()                // Empty Optional
```

### Checking Methods
```java
optional.isPresent()            // true if value exists
optional.isEmpty()              // true if no value (Java 11+)
optional.ifPresent(consumer)    // Execute if present
optional.ifPresentOrElse(consumer, runnable)  // Execute with fallback (Java 9+)
```

### Retrieval Methods
```java
optional.get()                  // Get value (unsafe)
optional.orElse(default)        // Get or default
optional.orElseGet(supplier)    // Get or compute
optional.orElseThrow()          // Get or throw
optional.orElseThrow(supplier)  // Get or throw custom
```

### Transformation Methods
```java
optional.map(function)          // Transform value
optional.flatMap(function)      // Transform and flatten
optional.filter(predicate)      // Keep if matches
optional.or(supplier)           // Alternative Optional (Java 9+)
```

---

## Summary

**Optional is NOT a replacement for null**, but a **tool to express optionality** in your API.

**Key Takeaways:**
1. Use `Optional` as return type to indicate a value might be absent
2. Prefer `ofNullable()` over `of()` when unsure about null
3. Use functional methods (`map`, `flatMap`, `filter`) instead of `isPresent()` + `get()`
4. Use `orElseGet()` for expensive operations instead of `orElse()`
5. Never use `Optional` for fields, parameters, or collections
6. Avoid calling `get()` without checking - use `orElse()` or `orElseThrow()`

**The Golden Rule:** If you find yourself using `isPresent()` and `get()`, you're probably doing it wrong!

---

## Additional Resources

- **Java Documentation**: [java.util.Optional](https://docs.oracle.com/en/java/javase/11/docs/api/java.base/java/util/Optional.html)
- **Best Practices**: [Oracle Java Optional Best Practices](https://www.oracle.com/technical-resources/articles/java/java8-optional.html)

---

*Last Updated: 2025*