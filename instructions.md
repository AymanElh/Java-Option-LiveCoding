# Java Optional

## 🎯 Challenge Overview
You will build an **E-Commerce Customer and Order Management System** that demonstrates all Optional concepts, focusing on chaining, transformations, and best practices.

---

## 📋 Part 1: Create the Models 

### - Create the Customer Class
Create a `Customer` class with these fields:
- `id` (int) - customer ID
- `name` (String) - customer name
- `email` (String) - customer email
- `address` (Address) - **can be null** (some customers don't have addresses)
- `isPremium` (boolean) - whether customer is premium

**Requirements:**
- Create a constructor that accepts: id, name, email, isPremium
- Create getters for all fields
- For the `address` field, create a `getAddress()` method that **returns Optional<Address>** instead of Address
- Create a `setAddress(Address address)` method

---

### - Create the Address Class
Create an `Address` class with these fields:
- `street` (String)
- `city` (String)
- `zipCode` (String)

**Requirements:**
- Create a constructor that accepts all three fields
- Create getters for all fields

---

### - Create the Order Class
Create an `Order` class with these fields:
- `orderId` (int)
- `customerId` (int)
- `total` (double) - order total amount
- `status` (String) - order status (PENDING, SHIPPED, DELIVERED)

**Requirements:**
- Create a constructor that accepts all four fields
- Create getters for all fields

---

## 📋 Part 2: Create Data Simulation 

### - Create the Data Class
Create a `Data` class with:
- A static `Map<Integer, Customer>` to store customers (key = customer ID)
- A static `List<Order>` to store orders

---

### - Populate Test Data
In a static block, create this test data:

**Customer 1:**
- ID: 1, Name: "Alice Johnson", Email: "alice@example.com", Premium: true
- Address: "123 Main St", "New York", "10001"

**Customer 2:**
- ID: 2, Name: "Bob Smith", Email: "bob@example.com", Premium: false
- **No address** (to test null cases)

**Customer 3:**
- ID: 3, Name: "Charlie Brown", Email: "charlie@example.com", Premium: true
- Address: "456 Oak Ave", "Los Angeles", "90001"

**Orders:**
- Order 101: Customer 1, Total: $150.00, Status: "DELIVERED"
- Order 102: Customer 2, Total: $75.50, Status: "PENDING"
- Order 103: Customer 1, Total: $200.00, Status: "SHIPPED"
- Order 104: Customer 3, Total: $50.00, Status: "DELIVERED"

---

### - Create Query Methods
Create these methods in the Database class:

**Method 1: findCustomerById**
- Parameter: `int id`
- Return: `Optional<Customer>`
- Logic: Look up customer in the map and return as Optional
- **Use `Optional.ofNullable()`** because the map might return null

**Method 2: findOrderById**
- Parameter: `int orderId`
- Return: `Optional<Order>`
- Logic: Search through the orders list and return the first match
- **Hint:** Use stream().filter().findFirst()

---

## 📋 Part 3: Create CustomerService 

### Challenge 3.1: Basic Transformation - getCustomerEmailUppercase
**Goal:** Get a customer's email in UPPERCASE

**Instructions:**
1. Find the customer by ID using the database
2. If customer exists, get their email
3. Transform the email to uppercase
4. If customer doesn't exist, return "NO EMAIL"

**Required methods to use:**
- `map()` - to transform Customer to email
- `map()` again - to transform email to uppercase
- `orElse()` - for default value

**Expected behavior:**
- Input: Customer ID 1 → Output: "ALICE@EXAMPLE.COM"
- Input: Customer ID 999 → Output: "NO EMAIL"

---

### Challenge 3.2: Chaining with flatMap - getCustomerCity
**Goal:** Get the customer's city from their address

**Instructions:**
1. Find the customer by ID
2. Get the customer's address (which returns Optional<Address>)
3. Get the city from the address
4. If anything is missing, return "Unknown City"

**Required methods to use:**
- `flatMap()` - because getAddress() returns Optional<Address>
- `map()` - to get the city from Address
- `orElse()` - for default value

**Expected behavior:**
- Input: Customer ID 1 → Output: "New York"
- Input: Customer ID 2 → Output: "Unknown City" (no address)
- Input: Customer ID 999 → Output: "Unknown City" (customer not found)
x
---

### Challenge 3.3: Filtering - getPremiumCustomerShippingInfo
**Goal:** Get shipping address but ONLY for premium customers

**Instructions:**
1. Find the customer by ID
2. **Filter** to keep only premium customers
3. Get their address
4. Format the address as: "street, city zipCode"
5. If not premium or no address, return "Not available for non-premium customers"

**Required methods to use:**
- `filter()` - to check if customer is premium
- `flatMap()` - to get the address
- `map()` - to format the address string
- `orElse()` - for default message

**Expected behavior:**
- Input: Customer ID 1 (premium with address) → Output: "123 Main St, New York 10001"
- Input: Customer ID 2 (not premium) → Output: "Not available for non-premium customers"

---

### Challenge 3.4: Complex Chaining - getShippingLabel
**Goal:** Create a formatted shipping label with customer name and full address

**Instructions:**
1. Find the customer by ID
2. Filter to keep only customers who have an address
3. Build a multi-line shipping label:
   ```
   SHIP TO:
   [NAME IN UPPERCASE]
   [street]
   [city], [zipCode]
   ```
4. If customer not found or no address, return "⚠️ Cannot create shipping label: Address missing"

**Required methods to use:**
- `filter()` - to check if address exists
- `map()` - to build the formatted string
- `orElse()` - for error message

**Expected behavior:**
- Customer 1 →
  ```
  SHIP TO:
  ALICE JOHNSON
  123 Main St
  New York, 10001
  ```
- Customer 2 → "⚠️ Cannot create shipping label: Address missing"

---


### Challenge 3.5: Performance Demo - getCustomerNameOrDefault
**Goal:** Demonstrate the difference between orElse() and orElseGet()

**Instructions:**
1. Create a helper method `expensiveDefaultName()` that:
    - Prints "⚠️ Running expensive operation..."
    - Returns "Guest User"

2. Create two versions:

**Version 1 (BAD with orElse):**
- Find customer by ID
- Get name using `map()`
- Use `orElse(expensiveDefaultName())`
- Print label "Using orElse:"

**Version 2 (GOOD with orElseGet):**
- Find customer by ID
- Get name using `map()`
- Use `orElseGet(() -> expensiveDefaultName())`
- Print label "Using orElseGet:"

**Test with existing customer (ID 1):**
- orElse version: You'll see "expensive operation" printed (BAD!)
- orElseGet version: You won't see it printed (GOOD!)

**💡 Key learning:** `orElse()` ALWAYS executes, `orElseGet()` only executes when needed!

---

## 📋 Part 4: Create OrderService

### Challenge 4.1: Real-World Scenario - calculateFinalPrice
**Goal:** Calculate final price with discount based on customer type

**Business Rules:**
- Only process PENDING orders
- Premium customers get 10% discount
- Non-premium customers get 0% discount
- If order not found or not pending, return 0.0

**Instructions:**
1. Find the order by ID
2. Filter to keep only PENDING orders
3. Inside `map()`:
    - Print original price
    - Find the customer for this order
    - Check if customer is premium (use Optional methods)
    - Calculate discount (10% if premium, 0% otherwise)
    - Print discount amount
    - Return final price (total - discount)
4. Use `orElseGet()` to return 0.0 if order not found or not pending

**Required methods to use:**
- `filter()` - for order status
- `map()` - for calculations
- Nested Optional handling for customer lookup
- `orElseGet()` - for default value

**Expected behavior:**
- Order 102 (Customer 2, $75.50, PENDING, not premium):
    - Original: $75.50
    - Discount: $0.00
    - Final: $75.50

- Order 101 (Customer 1, $150, DELIVERED, premium):
    - Message: "Order not found or not pending"
    - Final: $0.0

**💡 This combines everything:** filtering, transformation, nested Optionals, and real business logic!

---

## 📋 Part 5: Create Main 

### - Create Main Class
Create the main class `Main` with a `main` method.

### - Test All Methods
Call each method you created and observe the output:

1. Test `getCustomerEmailUppercase` with ID 1
2. Test `getCustomerCity` with ID 1 (has address) and ID 2 (no address)
3. Test `getPremiumCustomerShippingInfo` with ID 1 (premium) and ID 2 (not premium)
4. Test `getShippingLabel` with ID 1 (has address) and ID 2 (no address)
5. Test `calculateFinalPrice` with order 102 (pending) and 101 (delivered)

---


