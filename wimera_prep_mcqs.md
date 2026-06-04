# Technical Interview Prep Guide: SQL, Java, & JavaScript
### Tailored for Wimera Solutions Recruitment Test

Wimera Solutions is an industrial IoT (IIoT) and enterprise software solutions provider. Their technical assessments evaluate robust problem-solving skills across the full stack:
* **Java**: Standard OOP design patterns, concurrency/multithreading, memory management, exception control, and the Collections Framework.
* **JavaScript**: Asynchronous paradigms (Promises, async/await), variables hoisting, closure mechanics, scoping boundaries, and event loop execution.
* **SQL**: Analytical queries, joining strategies, grouping operations, subqueries, and system performance components (indexes, transaction isolations).

This guide contains **60 highly targeted multiple-choice questions (MCQs)** (20 Java, 20 JavaScript, 20 SQL) designed to cover the core concepts you will face in tomorrow's test.

---

## Part 1: Core & Advanced Java (Questions 1 - 20)

### Q1. Static Method Overriding
**What is the output of the following Java program?**
```java
class Parent {
    public static void display() {
        System.out.println("Parent");
    }
}
class Child extends Parent {
    public static void display() {
        System.out.println("Child");
    }
}
public class Test {
    public static void main(String[] args) {
        Parent p = new Child();
        p.display();
    }
}
```
* **A.** `Child`
* **B.** `Parent`
* **C.** Runtime Exception
* **D.** Compilation Error

**Correct Answer:** **B**  
**Explanation:** In Java, static methods cannot be overridden (polymorphism does not apply to static methods). Instead, they are hidden. Static methods are bound at compile time based on the reference type of the variable (`Parent`), not the actual object type (`Child`) at runtime. This is called **compile-time resolution** or **static binding**.

---

### Q2. String Pool & Object Creation
**How many objects are created in the memory (Heap and String Pool) after executing this code snippet?**
```java
String s1 = "Wimera";
String s2 = new String("Wimera");
String s3 = "Wimera";
```
* **A.** 3 objects
* **B.** 1 object
* **C.** 2 objects
* **D.** 4 objects

**Correct Answer:** **C**  
**Explanation:** 
1. `"Wimera"` is a literal; Java creates one String object in the **String Constant Pool (SCP)**.
2. `new String("Wimera")` explicitly forces Java to create a new String object in the regular **Heap** memory.
3. `"Wimera"` (s3) points directly to the already existing pool object.  
Thus, exactly two objects are created: one in the SCP and one in the general Heap.

---

### Q3. Exception Handling with Return Value
**What is the output of the following Java method when executed?**
```java
public static int getValue() {
    try {
        return 10;
    } catch (Exception e) {
        return 20;
    } finally {
        return 30;
    }
}
```
* **A.** `10`
* **B.** `20`
* **C.** `30`
* **D.** Compilation Error (duplicate return statements)

**Correct Answer:** **C**  
**Explanation:** The `finally` block is guaranteed to execute even after a `return` statement in the `try` or `catch` block. If the `finally` block contains a `return` statement, it overrides any previous `return` statements from the `try` or `catch` blocks.

---

### Q4. Default Methods in Interfaces (Java 8+)
**Since Java 8, interfaces can contain concrete methods using the `default` keyword. What happens if a class implements two interfaces that contain default methods with the exact same signature?**
```java
interface A { default void show() { System.out.println("A"); } }
interface B { default void show() { System.out.println("B"); } }
class Demo implements A, B { }
```
* **A.** The class inherits the method from interface A because it was declared first.
* **B.** The program compiles successfully, and calling `show()` prints "A".
* **C.** The compiler throws a compilation error due to the diamond problem (unresolved method conflict).
* **D.** The code compiles, but throws a runtime exception when `show()` is called.

**Correct Answer:** **C**  
**Explanation:** When a class implements two interfaces containing default methods with identical signatures, Java cannot resolve which method to inherit. To resolve this, the compiler requires the implementing class to explicitly override the conflicting method (e.g., calling `A.super.show();` inside the class's overridden `show()` method).

---

### Q5. HashMap Internals & Java 8 Improvements
**How does a Java `HashMap` handle bucket collisons starting from Java 8?**
* **A.** It uses open addressing and shifts colliding elements to the next empty array index.
* **B.** It maintains a linked list of elements in each bucket, but converts it into a Balanced Tree (Red-Black Tree) if the number of elements in a bucket exceeds a threshold (8).
* **C.** It throws a `ConcurrentModificationException` if a collision occurs.
* **D.** It automatically doubles the size of the underlying array for every individual collision.

**Correct Answer:** **B**  
**Explanation:** Prior to Java 8, `HashMap` used a singly linked list to resolve collisions (separate chaining), giving a worst-case retrieval time of $O(N)$. Starting from Java 8, when a bucket's linked list size exceeds 8 (the treeify threshold) and the total table capacity is at least 64, the linked list is converted into a Red-Black Tree. This improves worst-case retrieval performance to $O(\log N)$.

---

### Q6. Thread Execution Lifecycle
**What is the behavior of the following thread instantiation in Java?**
```java
Thread t = new Thread(() -> System.out.println("Running"));
t.run();
```
* **A.** It compiles and runs in a separate, parallel thread of execution.
* **B.** It throws an `IllegalThreadStateException`.
* **C.** It compiles and executes the `run` method in the context of the calling thread, without spawning a new thread.
* **D.** It fails to compile because lambda expressions are not allowed in Thread constructors.

**Correct Answer:** **C**  
**Explanation:** To spawn a new operating system thread, you must call the `start()` method on the Thread object. Calling `run()` directly bypasses thread creation and executes the runnable code synchronously within the current call stack (just like a normal method call).

---

### Q7. Garbage Collection & System.gc()
**Which of the following statements is TRUE regarding the garbage collection call `System.gc()`?**
* **A.** It forces the Java Virtual Machine (JVM) to immediately run garbage collection.
* **B.** It is a suggestion to the JVM that it should run garbage collection, but the JVM can choose to ignore it.
* **C.** It clears the Thread Stack memory but leaves the Heap memory unchanged.
* **D.** It guarantees that all unreferenced objects are deleted before the next instruction runs.

**Correct Answer:** **B**  
**Explanation:** `System.gc()` is merely a hint or recommendation to the JVM to trigger garbage collection. The JVM makes its own determination based on resource utilization and does not guarantee immediate or eventual execution of the garbage collector in response to this call.

---

### Q8. Polymorphism and Binding
**Consider the following code:**
```java
class Vehicle {
    void move() { System.out.println("Moving"); }
}
class Car extends Vehicle {
    void move() { System.out.println("Driving"); }
    void turbo() { System.out.println("Turbo Boost"); }
}
public class Test {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.move();
        v.turbo();
    }
}
```
**What is the result of attempting to compile and run this code?**
* **A.** Prints "Driving" followed by "Turbo Boost".
* **B.** Prints "Moving" followed by "Turbo Boost".
* **C.** Compilation error at line `v.turbo();`.
* **D.** Runtime exception at line `v.turbo();`.

**Correct Answer:** **C**  
**Explanation:** Java is a statically typed language. Even though the actual object instantiated at runtime is a `Car`, the reference type of `v` is `Vehicle`. The compiler only allows calls to methods declared in the reference class (`Vehicle`). Since `Vehicle` does not declare a `turbo()` method, compilation fails.

---

### Q9. Synchronization Locks
**If a thread enters an instance-level synchronized method of an object, can another thread enter a different instance-level synchronized method of the exact same object at the same time?**
* **A.** Yes, because the lock is acquired on the method, not the object.
* **B.** No, because a thread acquires an exclusive object-level lock (monitor) on the entire object when entering any instance-level synchronized method.
* **C.** Yes, if both threads have the same execution priority.
* **D.** It depends on the number of processor cores available on the system.

**Correct Answer:** **B**  
**Explanation:** Instance-level synchronization uses the object's intrinsic lock (monitor). When a thread enters any synchronized instance method, it acquires the lock for that entire object instance. No other thread can enter *any* synchronized instance method on that same object until the lock is released. Non-synchronized methods, however, can still be accessed.

---

### Q10. The `equals()` and `hashCode()` Contract
**What happens if you override `equals()` in a class but fail to override `hashCode()`, and use instances of that class as keys in a `HashSet` or `HashMap`?**
* **A.** It will cause a compile-time error.
* **B.** The collections will work perfectly because Java handles hash codes automatically.
* **C.** Equal objects (according to your `equals` logic) might be treated as different, allowing duplicate keys to be inserted into the set/map.
* **D.** The collection will throw a `NullPointerException` on insertion.

**Correct Answer:** **C**  
**Explanation:** The contract states that **if two objects are equal (according to `equals()`), they must return the same hash code**. If you don't override `hashCode()`, two logically identical objects will use the default `Object.hashCode()` implementation, which returns different values for different instances. Consequently, a `HashSet` or `HashMap` will place them into different buckets and fail to recognize them as duplicates.

---

### Q11. Exception Types
**Which of the following is a Checked Exception in Java?**
* **A.** `NullPointerException`
* **B.** `ArithmeticException`
* **C.** `IOException`
* **D.** `ArrayIndexOutOfBoundsException`

**Correct Answer:** **C**  
**Explanation:** Checked exceptions inherit from `Exception` but not from `RuntimeException`. They must be declared in a method's `throws` clause or handled using `try-catch` blocks at compile time. `IOException` is a checked exception, while the other three inherit from `RuntimeException` and are unchecked.

---

### Q12. Generics and Type Erasure
**What is the primary mechanism by which Java implements generics in the compiled bytecode?**
* **A.** C++ style templates, where a new class is generated for every type parameter.
* **B.** Type Erasure, where type parameters are replaced by their bounds (or `Object` if unbounded) during compilation, and casting is handled automatically.
* **C.** Dynamic binding at runtime by the JVM.
* **D.** Automatic reflection mapping.

**Correct Answer:** **B**  
**Explanation:** Java uses **Type Erasure** to maintain backward compatibility with older, non-generic code. The compiler validates types during compilation and then discards (erases) the type parameters, replacing them with `Object` (or the upper bound) and inserting implicit casts where necessary.

---

### Q13. JVM Memory Allocation
**Where are local variables (including primitive types and references to objects) and the actual objects themselves stored in JVM memory?**
* **A.** Local variables are stored on the Stack; actual objects are stored on the Heap.
* **B.** Local variables are stored on the Heap; actual objects are stored on the Stack.
* **C.** Both are stored exclusively on the Stack.
* **D.** Both are stored exclusively on the Heap.

**Correct Answer:** **A**  
**Explanation:** Method execution stacks hold local variables (primitives like `int x = 5` and references to objects). The actual instances of objects (e.g., `new Car()`) are physically created and stored in the **Heap** memory, which is shared among all threads.

---

### Q14. Volatile Keyword
**What does the `volatile` keyword guarantee when applied to a class member variable in Java?**
* **A.** It makes all operations on the variable completely atomic.
* **B.** It prevents multiple threads from accessing the variable concurrently.
* **C.** It guarantees that reads and writes to the variable are written directly to and read directly from the main memory, bypasses CPU caches, ensuring thread visibility.
* **D.** It automatically marks the variable as read-only.

**Correct Answer:** **C**  
**Explanation:** The `volatile` keyword ensures **visibility** of changes to variables across threads. Without `volatile`, thread executions might cache variable values in CPU registers or local caches. `volatile` guarantees that writes are immediately visible to other threads and prevents instruction reordering around that variable. It does **not** guarantee atomicity (e.g., `volatileCount++` is still not thread-safe).

---

### Q15. Functional Interfaces
**Which of the following interfaces is a functional interface introduced in Java 8 that takes a single input argument and returns a boolean value?**
* **A.** `Consumer<T>`
* **B.** `Supplier<T>`
* **C.** `Function<T, R>`
* **D.** `Predicate<T>`

**Correct Answer:** **D**  
**Explanation:** 
- `Consumer<T>`: Takes one argument, returns `void`.
- `Supplier<T>`: Takes no arguments, returns a value.
- `Function<T, R>`: Takes one argument, returns a different type.
- `Predicate<T>`: Takes one argument, returns a `boolean` (via the `test(T t)` method).

---

### Q16. ArrayList vs. LinkedList Complexity
**What are the average time complexities for inserting an element at the beginning of an `ArrayList` vs. a `LinkedList`?**
* **A.** `ArrayList`: $O(1)$, `LinkedList`: $O(1)$
* **B.** `ArrayList`: $O(N)$, `LinkedList`: $O(1)$
* **C.** `ArrayList`: $O(1)$, `LinkedList`: $O(N)$
* **D.** `ArrayList`: $O(N)$, `LinkedList`: $O(N)$

**Correct Answer:** **B**  
**Explanation:** An `ArrayList` is backed by an array. Inserting an element at the very beginning requires shifting all existing elements one position to the right, which takes $O(N)$ time. A `LinkedList` simply requires updating the pointers of the head node, which is an $O(1)$ operation.

---

### Q17. Final vs. Finally vs. Finalize
**Which of the following statements is CORRECT regarding Java keywords?**
* **A.** `final` is a block used in exception handling.
* **B.** `finally` is a method used to perform cleanups on an object before garbage collection.
* **C.** `final` can be applied to classes to prevent inheritance, to methods to prevent overriding, and to variables to prevent modification.
* **D.** `finalize` is a keyword used to terminate a loop.

**Correct Answer:** **C**  
**Explanation:** 
- `final` is a modifier (prevents subclassing, overriding, or variable re-assignment).
- `finally` is the exception handling block.
- `finalize()` is a deprecated method in the `Object` class invoked by the garbage collector.

---

### Q18. Constructor Chaining Rules
**Which statement is TRUE regarding the use of `this()` and `super()` inside a class constructor?**
* **A.** Both `this()` and `super()` can be used in the same constructor.
* **B.** If used, `this()` or `super()` must be the very first statement in the constructor.
* **C.** `super()` is used to call a sibling constructor in the same class.
* **D.** Constructors can call themselves recursively using `this()`.

**Correct Answer:** **B**  
**Explanation:** Java requires that any call to parent constructors (`super()`) or sibling constructors (`this()`) must be the **first line** of the constructor. Consequently, you cannot use both in the same constructor block, as only one can occupy the first line.

---

### Q19. Stream API Operations
**Which of the following is considered a Terminal Operation in the Java Stream API?**
* **A.** `map()`
* **B.** `filter()`
* **C.** `sorted()`
* **D.** `collect()`

**Correct Answer:** **D**  
**Explanation:** Intermediate operations (like `map`, `filter`, `sorted`) return a new Stream and are lazily evaluated. Terminal operations (like `collect`, `forEach`, `reduce`, `count`) consume the stream, trigger the pipeline calculations, and return a concrete value or side-effect.

---

### Q20. Shallow vs. Deep Copying
**What is the default behavior of the `clone()` method inherited from `java.lang.Object`?**
* **A.** It performs a deep copy of the object.
* **B.** It throws a `CloneNotSupportedException` unless the class implements the `Cloneable` interface and performs a shallow copy of the object.
* **C.** It serializes the object to disk.
* **D.** It creates a new object and sets all fields to their default values.

**Correct Answer:** **B**  
**Explanation:** The default `Object.clone()` implementation performs a **shallow copy** (it copies the fields of the object. If fields are object references, it copies the reference address, meaning both original and cloned objects share the same nested objects). If a class does not implement the marker interface `Cloneable`, calling `clone()` will throw a `CloneNotSupportedException`.

---

## Part 2: JavaScript & Modern Web Concepts (Questions 21 - 40)

### Q21. Hoisting Mechanics
**What is the output of the following JavaScript code?**
```javascript
console.log(a);
console.log(b);
var a = 5;
let b = 10;
```
* **A.** `undefined` followed by `undefined`
* **B.** `undefined` followed by a `ReferenceError`
* **C.** `5` followed by `10`
* **D.** `ReferenceError` for both variables

**Correct Answer:** **B**  
**Explanation:** Variables declared with `var` are hoisted and initialized with `undefined`. Variables declared with `let` and `const` are hoisted as well, but they are **not initialized**. They reside in the **Temporal Dead Zone (TDZ)** from the start of the block until their actual declaration line is executed. Accessing them in this zone throws a `ReferenceError`.

---

### Q22. Closures in Loop Scopes
**What is the output of the following code snippet?**
```javascript
for (var i = 0; i < 3; i++) {
  setTimeout(() => {
    console.log(i);
  }, 1000);
}
```
* **A.** `0 1 2` (one second apart)
* **B.** `3 3 3` (printed after one second)
* **C.** `0 0 0`
* **D.** `undefined undefined undefined`

**Correct Answer:** **B**  
**Explanation:** Because `i` is declared with `var`, it is function-scoped (or globally scoped here) rather than block-scoped. There is only a single binding of `i` shared across all three iterations. By the time the asynchronous `setTimeout` callbacks execute (1000ms later), the loop has fully completed, and the shared variable `i` has reached the value `3`. If `let` were used, a new block-scoped variable `i` would be created for each iteration, correctly outputting `0 1 2`.

---

### Q23. Arrow Functions and `this` Context
**What is the output when `user.sayHi()` and `user.sayHiArrow()` are executed?**
```javascript
const user = {
  name: "Chandan",
  sayHi() {
    console.log(this.name);
  },
  sayHiArrow: () => {
    console.log(this.name);
  }
};
user.sayHi();
user.sayHiArrow();
```
* **A.** `"Chandan"` followed by `"Chandan"`
* **B.** `"Chandan"` followed by `undefined` (or empty string/global context property)
* **C.** `undefined` followed by `"Chandan"`
* **D.** Throws a TypeError

**Correct Answer:** **B**  
**Explanation:** Regular functions have dynamic `this` bindings determined by how they are called (here, `user.sayHi()` binds `this` to the `user` object). Arrow functions do **not** have their own `this` binding; they inherit `this` **lexically** from their enclosing outer scope. The enclosing scope of the `user` object literal is the global/window context, where `name` is undefined.

---

### Q24. Coercion and Equality Operators
**What are the evaluation results of `[] == false` and `[] === false` in JavaScript?**
* **A.** `true` and `true`
* **B.** `false` and `false`
* **C.** `true` and `false`
* **D.** `false` and `true`

**Correct Answer:** **C**  
**Explanation:** 
- The abstract equality operator (`==`) performs **type coercion**. An empty array `[]` is coerced to an empty string `""` when compared to a primitive, and `""` is coerced to numeric `0`. Likewise, `false` is coerced to `0`. Since `0 == 0`, the expression evaluates to `true`.
- The strict equality operator (`===`) checks both value and type without coercion. Since `[]` is of type `object` and `false` is of type `boolean`, it immediately evaluates to `false`.

---

### Q25. Event Loop & Tasks Queue Order
**What is the chronological console output of this script?**
```javascript
console.log("Start");
setTimeout(() => console.log("Timeout"), 0);
Promise.resolve().then(() => console.log("Promise"));
console.log("End");
```
* **A.** `Start` -> `Timeout` -> `Promise` -> `End`
* **B.** `Start` -> `End` -> `Timeout` -> `Promise`
* **C.** `Start` -> `End` -> `Promise` -> `Timeout`
* **D.** `Promise` -> `Timeout` -> `Start` -> `End`

**Correct Answer:** **C**  
**Explanation:** 
1. Synchronous code runs first: prints `Start` and `End`.
2. Asynchronous tasks are queued:
   - `setTimeout` goes to the **Macrotask Queue** (or Callback Queue).
   - `Promise.resolve().then()` goes to the **Microtask Queue** (Job Queue).
3. The Event Loop prioritizes the entire Microtask Queue before moving on to execute tasks from the Macrotask Queue. Therefore, `Promise` prints before `Timeout`.

---

### Q26. Prototypal Inheritance
**How does JavaScript look up a property on an object?**
* **A.** It scans the class definition file on disk.
* **B.** It searches the object itself first. If not found, it traverses up the chain of prototypes via `__proto__` until it either finds the property or reaches the end of the chain (`null`).
* **C.** It searches the global `Object.prototype` first, then narrows down to the object.
* **D.** It compiles the object property access static addresses at run time.

**Correct Answer:** **B**  
**Explanation:** This is the core mechanism of prototypal inheritance. Every object has an internal link (`__proto__`) to its prototype. If a requested property is missing from the local object, the engine recursively searches the prototype chain until it either resolves the property or hits `null`.

---

### Q27. Promise Chain Handling
**What is the output of this Promise chain?**
```javascript
Promise.resolve(5)
  .then((val) => {
    console.log(val);
    return val * 2;
  })
  .then((val) => {
    console.log(val);
    throw new Error("Err");
  })
  .catch((err) => {
    return 15;
  })
  .then((val) => {
    console.log(val);
  });
```
* **A.** `5` -> `10` -> `Error: Err`
* **B.** `5` -> `10` -> `15`
* **C.** `5` -> `10` followed by program crash
* **D.** `5` -> `15`

**Correct Answer:** **B**  
**Explanation:** 
1. `Promise.resolve(5)` prints `5` and returns `10`.
2. The second `.then` receives `10`, prints `10`, and throws an error.
3. The `.catch` block intercepts the error, handles it, and returns `15`. Returning a value from a catch block resolves the promise chain.
4. The final `.then` receives the resolved value `15` and prints it.

---

### Q28. Async / Await Execution Suspension
**What is printed to the console by the following code?**
```javascript
async function foo() {
  console.log(1);
  await Promise.resolve();
  console.log(2);
}
foo();
console.log(3);
```
* **A.** `1` -> `2` -> `3`
* **B.** `1` -> `3` -> `2`
* **C.** `3` -> `1` -> `2`
* **D.** `2` -> `1` -> `3`

**Correct Answer:** **B**  
**Explanation:** Inside an `async` function, the execution runs synchronously until it encounters the `await` keyword.
1. `foo()` is called, printing `1` immediately.
2. It hits `await Promise.resolve()`. This suspends execution of the rest of the `foo` function, packaging it as a microtask to be completed later.
3. The main call stack continues, executing `console.log(3)` which prints `3`.
4. Once the call stack is empty, the microtask containing the remainder of `foo()` runs, printing `2`.

---

### Q29. Object Pass-By-Reference
**What is the console output of this code snippet?**
```javascript
let user1 = { name: "Arjun", details: { age: 25 } };
let user2 = { ...user1 };
user2.name = "Vikram";
user2.details.age = 30;
console.log(user1.name, user1.details.age);
```
* **A.** `Arjun 25`
* **B.** `Vikram 30`
* **C.** `Arjun 30`
* **D.** `Vikram 25`

**Correct Answer:** **C**  
**Explanation:** The spread operator (`...`) creates a **shallow copy** of the object. Primitive properties (like `name`) are copied by value, so modifying `user2.name` has no effect on `user1`. However, nested objects (like `details`) are copied by reference. Therefore, `user1.details` and `user2.details` point to the exact same object in memory, and changing the age to 30 on one reflects on both.

---

### Q30. `call()`, `apply()`, and `bind()` differences
**Which of the following correctly describes the difference between `call()`, `apply()`, and `bind()`?**
* **A.** `call` takes arguments as an array; `apply` takes them comma-separated; `bind` executes the function immediately.
* **B.** `call` takes comma-separated arguments; `apply` takes arguments as an array; `bind` returns a new function with bound context for execution later.
* **C.** Both `call` and `apply` return a new bound function without executing it.
* **D.** `bind` takes arguments as an array and runs the function immediately.

**Correct Answer:** **B**  
**Explanation:** 
- `func.call(context, arg1, arg2)`: Executes immediately, takes arguments comma-separated.
- `func.apply(context, [arg1, arg2])`: Executes immediately, takes arguments as an array.
- `func.bind(context)`: Does not execute immediately; returns a new copy of the function with `this` locked to `context`.

---

### Q31. JavaScript Strict Mode
**What is the behavior of the `this` keyword inside a regular, non-method function in JavaScript "Strict Mode" (`"use strict"`)?**
* **A.** It refers to the global `window` object.
* **B.** It is `undefined`.
* **C.** It refers to the function itself.
* **D.** It throws a reference error on execution.

**Correct Answer:** **B**  
**Explanation:** In standard JavaScript, if a function is called without a context (e.g., `foo()`), `this` defaults to the global object (`window` in browsers, `global` in Node.js). In Strict Mode, to prevent accidental modifications to the global scope, the default binding of `this` is set to `undefined`.

---

### Q32. Immediately Invoked Function Expressions (IIFE)
**Why are IIFEs frequently used in traditional JavaScript code bases?**
* **A.** To speed up execution of mathematical formulas.
* **B.** To enforce compile-time type validation.
* **C.** To create a private scope, preventing variables from polluting the global namespace.
* **D.** To establish websocket connections automatically.

**Correct Answer:** **C**  
**Explanation:** Because JavaScript historically only supported function-scoping (prior to `let`/`const`), an IIFE `(function(){ ... })()` was the primary pattern used to isolate variable declarations inside a function block, ensuring they could not accidentally conflict with other global scripts.

---

### Q33. Array Mutation Methods
**Which of the following JavaScript array methods does NOT mutate (modify) the original array?**
* **A.** `push()`
* **B.** `splice()`
* **C.** `reverse()`
* **D.** `concat()`

**Correct Answer:** **D**  
**Explanation:** 
- `push()` appends elements to the existing array.
- `splice()` deletes/inserts elements in the existing array.
- `reverse()` sorts the existing array in-place.
- `concat()` merges arrays by returning a **brand new array** without altering any of the source arrays.

---

### Q34. Garbage Collection Algorithms
**What is the primary algorithm used by modern JavaScript engines (like V8) to perform garbage collection?**
* **A.** Reference Counting
* **B.** Mark-and-Sweep
* **C.** Stop-and-Copy
* **D.** Generational Compaction

**Correct Answer:** **B**  
**Explanation:** Early engines used reference counting, which suffered from memory leaks due to circular references. Modern engines use **Mark-and-Sweep**. It identifies objects as garbage by determining if they are unreachable from the root object (the global execution environment). If an object is not reachable via any chain of references, it is swept from memory, resolving the circular reference issue.

---

### Q35. JavaScript Datatypes
**What is the return value of `typeof null` in JavaScript?**
* **A.** `"null"`
* **B.** `"undefined"`
* **C.** `"object"`
* **D.** `"function"`

**Correct Answer:** **C**  
**Explanation:** This is a well-known legacy bug in JavaScript. In the first implementation of JavaScript, values were represented as a type tag and a value. The type tag for objects was 0, and `null` was represented as the null pointer (0x00). Consequently, `typeof null` erroneously returns `"object"`.

---

### Q36. null vs. undefined comparison
**What is the behavior of the operations `null + 1` and `undefined + 1`?**
* **A.** Both evaluate to `1`.
* **B.** Both evaluate to `NaN`.
* **C.** `1` and `NaN` respectively.
* **D.** `NaN` and `1` respectively.

**Correct Answer:** **C**  
**Explanation:** 
- When converted to a number, `null` coerces to `0`. Thus, `0 + 1 = 1`.
- When converted to a number, `undefined` coerces to `NaN`. Any mathematical operation on `NaN` (such as `NaN + 1`) results in `NaN` (Not a Number).

---

### Q37. Debouncing vs. Throttling
**In web page event handling, what is the main conceptual difference between Debouncing and Throttling?**
* **A.** Debouncing runs a function on every pixel scroll; Throttling runs it only at the end.
* **B.** Debouncing delays the function execution until a certain amount of time has elapsed since the *last* call. Throttling limits the execution of the function to a maximum of once in a specified *interval*.
* **C.** Debouncing is used for databases, while Throttling is used for CSS.
* **D.** There is no functional difference.

**Correct Answer:** **B**  
**Explanation:** 
- **Debouncing** groups multiple rapid events together and fires the callback only *after* the user has stopped triggering the event for a specified duration (e.g., search autocomplete inputs).
- **Throttling** rate-limits events, ensuring the callback is fired at a controlled, regular interval (e.g., window resizing or scroll tracking).

---

### Q38. Dynamic Type Coercion
**What are the outputs of `"5" - 3` and `"5" + 3` in JavaScript?**
* **A.** `2` and `8`
* **B.** `2` and `"53"`
* **C.** `NaN` and `"53"`
* **D.** `NaN` and `8`

**Correct Answer:** **B**  
**Explanation:** 
- For the subtraction operator (`-`), JavaScript tries to perform numeric subtraction. It coerces the string `"5"` to the number `5`, resulting in `5 - 3 = 2`.
- For the addition operator (`+`), if either operand is a string, JavaScript performs string concatenation. It coerces the number `3` to `"3"`, resulting in `"5" + "3" = "53"`.

---

### Q39. Object.freeze() vs. Object.seal()
**What is a key difference between `Object.freeze()` and `Object.seal()`?**
* **A.** `Object.freeze()` prevents adding new properties, but existing properties can be changed. `Object.seal()` prevents all changes.
* **B.** `Object.freeze()` makes an object completely immutable (prevents adding, deleting, or modifying properties). `Object.seal()` prevents adding or deleting properties but allows modifying existing property values.
* **C.** `Object.seal()` can only be applied to arrays, whereas `Object.freeze()` works on all objects.
* **D.** `Object.freeze()` operates asynchronously, while `Object.seal()` is synchronous.

**Correct Answer:** **B**  
**Explanation:** 
- `freeze()`: Makes the object read-only. Configurable, writable, and enumerable flags are set to false.
- `seal()`: Prevents adding/deleting properties (configurable is set to false), but properties that are currently writable can still be updated.

---

### Q40. Event Bubbling vs. Capturing
**What is "Event Bubbling" in the DOM?**
* **A.** When an event is triggered on a parent element, it trickles down to its children.
* **B.** When an event is triggered on a nested child element, the event propagates upwards through its ancestors in the DOM tree.
* **C.** A technique to speed up layout rendering using shadows.
* **D.** The process of unloading scripts when a tab is closed.

**Correct Answer:** **B**  
**Explanation:** In standard DOM event propagation, the event first goes through the **capturing phase** (travels down from the window to the target element), and then the **bubbling phase** (propagates back up from the target element to the parent elements, window). By default, event listeners listen to the bubbling phase.

---

## Part 3: Databases & SQL Query Logic (Questions 41 - 60)

### Q41. Left Join vs. Inner Join Rows
**Consider two tables, `Customers` (10 rows) and `Orders` (5 rows). Some customers have multiple orders, and some have none. Which join statement will ALWAYS return at least as many rows as the other, if not more?**
* **A.** `Customers INNER JOIN Orders`
* **B.** `Customers LEFT JOIN Orders`
* **C.** Both will always return exactly the same number of rows.
* **D.** `Customers CROSS JOIN Orders` will return fewer rows than `LEFT JOIN`.

**Correct Answer:** **B**  
**Explanation:** An `INNER JOIN` only returns matching rows between both tables (filtering out unmatched elements). A `LEFT JOIN` returns all matching rows **plus** all unmatched rows from the left table (`Customers`), padding the missing columns with `NULL`. Therefore, `LEFT JOIN` will always return greater than or equal to the number of rows returned by an `INNER JOIN`.

---

### Q42. Aggregate Field Ambiguity
**Why will the following SQL query fail or produce undefined behavior in standard SQL databases?**
```sql
SELECT DepartmentID, EmployeeName, SUM(Salary) 
FROM Employees 
GROUP BY DepartmentID;
```
* **A.** You cannot sum salaries.
* **B.** The `EmployeeName` column is in the `SELECT` list but is neither aggregated nor listed in the `GROUP BY` clause.
* **C.** The `SUM` function requires a `HAVING` clause.
* **D.** You cannot group by `DepartmentID` if it is a numeric ID.

**Correct Answer:** **B**  
**Explanation:** When using a `GROUP BY` clause, every column in the `SELECT` list must either be part of an aggregate function (e.g., `SUM()`, `COUNT()`) or be explicitly listed in the `GROUP BY` clause. Since `EmployeeName` is not grouped or aggregated, the database does not know which employee name to display for each department bucket, resulting in an error.

---

### Q43. Self-Join Implementation
**Which of the following queries correctly joins a table `Employees` with itself to find the names of employees and their respective managers?**
* **A.** 
  ```sql
  SELECT e.Name, e.Name FROM Employees e;
  ```
* **B.** 
  ```sql
  SELECT e.Name AS Employee, m.Name AS Manager 
  FROM Employees e 
  JOIN Employees m ON e.ManagerID = m.EmployeeID;
  ```
* **C.** 
  ```sql
  SELECT Name FROM Employees WHERE ManagerID = EmployeeID;
  ```
* **D.** 
  ```sql
  SELECT e.Name, m.Name FROM Employees e CROSS JOIN Employees m;
  ```

**Correct Answer:** **B**  
**Explanation:** To perform a self-join, you must reference the same table twice and distinguish them by providing two different aliases (`e` for employee rows, `m` for manager rows). The join condition matches the employee's `ManagerID` to the manager's `EmployeeID`.

---

### Q44. UNION vs. UNION ALL Duplicates
**What is the behavior of the `UNION` operator compared to `UNION ALL`?**
* **A.** `UNION` retains all duplicates, whereas `UNION ALL` removes them.
* **B.** `UNION` removes duplicate rows between datasets, whereas `UNION ALL` retains all duplicates.
* **C.** `UNION` only works on numbers, while `UNION ALL` works on all data types.
* **D.** `UNION` is faster than `UNION ALL`.

**Correct Answer:** **B**  
**Explanation:** `UNION` performs a sort and distinct check to eliminate duplicate rows, making it more computationally expensive. `UNION ALL` simply concatenates/appends the result sets without checking for duplicates, making it faster.

---

### Q45. WHERE vs. HAVING filters
**Which clause is used to filter rows *after* the `GROUP BY` aggregations have been calculated?**
* **A.** `WHERE`
* **B.** `HAVING`
* **C.** `ORDER BY`
* **D.** `SELECT`

**Correct Answer:** **B**  
**Explanation:** The `WHERE` clause filters individual rows before grouping or aggregation occurs. The `HAVING` clause is specifically designed to filter the aggregated group results (e.g., `HAVING COUNT(*) > 5`).

---

### Q46. Correlated Subqueries
**What is a key performance characteristic of a Correlated Subquery?**
* **A.** It is computed once and cached, making it extremely fast.
* **B.** It references columns from the outer query, meaning it must be executed repeatedly (conceptually once for every row processed by the outer query), which can make it slower for large datasets.
* **C.** It must always return a boolean value.
* **D.** It automatically indexes the target tables.

**Correct Answer:** **B**  
**Explanation:** Because a correlated subquery depends on values from the outer query's current row, the query processor must evaluate the subquery repeatedly. For large tables, this $O(N^2)$ execution logic can cause significant performance bottlenecks compared to standard joins.

---

### Q47. NULL handling with constraints
**Which of the following statements is TRUE regarding primary key and unique key constraints?**
* **A.** A table can have multiple primary keys, but only one unique key.
* **B.** A primary key column absolutely cannot contain any `NULL` values, whereas a column with a unique constraint can typically accept `NULL` values (often restricted to one `NULL` to maintain uniqueness depending on the database).
* **C.** Both constraints allow unlimited `NULL` values.
* **D.** Unique keys must be indexed, but primary keys cannot be indexed.

**Correct Answer:** **B**  
**Explanation:** Primary keys are strictly defined as `NOT NULL` and must uniquely identify each row. Unique keys also enforce uniqueness, but allow `NULL` values (SQL Server allows exactly one `NULL` per unique column; PostgreSQL and Oracle allow multiple `NULL`s because they treat `NULL` as an unknown value, meaning `NULL != NULL`).

---

### Q48. Coalesce Function
**What does the SQL function `COALESCE(col1, col2, 'N/A')` return?**
* **A.** The string value if all columns contain data.
* **B.** An array of all values.
* **C.** The first non-null value among the arguments evaluated from left to right.
* **D.** The concatenation of all three inputs.

**Correct Answer:** **C**  
**Explanation:** `COALESCE()` is a standard SQL function that evaluates its input arguments sequentially and returns the very first argument that is not `NULL`. If all arguments are `NULL`, it returns `NULL`.

---

### Q49. Indexes and Performance
**How do indexes affect database performance?**
* **A.** They speed up both reads (SELECTs) and writes (INSERTs/UPDATEs).
* **B.** They speed up reads (SELECTs) but can slow down writes (INSERTs/UPDATEs/DELETEs) because the database must update the index structures alongside the data.
* **C.** They slow down reads but speed up writes.
* **D.** They only affect storage space on disk and have no impact on execution speed.

**Correct Answer:** **B**  
**Explanation:** Indexes (such as B-trees) provide rapid access to rows, significantly accelerating search performance. However, whenever a row is inserted, updated, or deleted, the database must physically update the corresponding index structures, which adds locking and I/O overhead to write operations.

---

### Q50. Window Functions
**What is the difference between `RANK()` and `DENSE_RANK()` window functions?**
* **A.** `RANK()` does not skip values after a tie, while `DENSE_RANK()` does.
* **B.** `RANK()` skips rank values if there are ties, leaving gaps in the ranking sequence, whereas `DENSE_RANK()` maintains a continuous rank sequence without skipping values.
* **C.** `DENSE_RANK()` only works with decimal values.
* **D.** There is no difference; they are synonymous.

**Correct Answer:** **B**  
**Explanation:** If two rows tie for 1st place:
- `RANK()` assigns ranks `1, 1, 3` (skipping rank 2).
- `DENSE_RANK()` assigns ranks `1, 1, 2` (no ranks are skipped).

---

### Q51. Transaction Isolation
**Which transaction isolation anomaly occurs when a transaction reads data that has been modified by another concurrent transaction but has not yet been committed?**
* **A.** Non-Repeatable Read
* **B.** Phantom Read
* **C.** Dirty Read
* **D.** Serialization Lock

**Correct Answer:** **C**  
**Explanation:** A **Dirty Read** happens when a transaction reads uncommitted changes. If Transaction A updates a row but does not commit, and Transaction B reads it, Transaction B is reading "dirty" data. If Transaction A then rolls back, the data read by Transaction B never officially existed in the database.

---

### Q52. Database Normalization (3NF)
**To achieve Third Normal Form (3NF), a table must first be in Second Normal Form (2NF) and satisfy which of the following requirements?**
* **A.** It must contain zero duplicate rows.
* **B.** It must have no partial dependencies.
* **C.** It must have no transitive dependencies (i.e., non-key columns must not depend on other non-key columns).
* **D.** It must be split into at least five tables.

**Correct Answer:** **C**  
**Explanation:** 
- **1NF**: Atomic values, no repeating groups.
- **2NF**: In 1NF and no partial dependencies (non-key columns must depend on the *entire* primary key, not just part of a composite key).
- **3NF**: In 2NF and no transitive dependencies (columns must not depend on other non-key columns). Or, "every non-key attribute must depend on the key, the whole key, and nothing but the key."

---

### Q53. Truncate vs. Delete
**Which of the following is true regarding `TRUNCATE TABLE`?**
* **A.** It deletes rows one by one and triggers any configured `DELETE` triggers on the table.
* **B.** It is a DDL operation that is generally faster than `DELETE` because it deallocates data pages and does not log individual row deletions.
* **C.** It requires a `WHERE` clause to select which rows to remove.
* **D.** It cannot be executed if the table contains a primary key.

**Correct Answer:** **B**  
**Explanation:** `TRUNCATE` is a Data Definition Language (DDL) command. Instead of searching and deleting rows individually (which generates high logging overhead), it deallocates the database pages occupied by the table. This makes it extremely fast. It does not trigger table delete triggers and cannot use a `WHERE` clause.

---

### Q54. Subquery operators: IN vs. EXISTS
**Which statement is true regarding the evaluation behavior of `EXISTS` compared to `IN`?**
* **A.** `EXISTS` is always slower because it must scan all records in the subquery.
* **B.** `EXISTS` stops processing the subquery as soon as it finds a single matching record (semi-join logic), whereas standard `IN` scans the entire list of subquery values unless highly optimized.
* **C.** `IN` automatically handles nested `NULL` values perfectly, while `EXISTS` throws an error.
* **D.** `EXISTS` is only compatible with Oracle databases.

**Correct Answer:** **B**  
**Explanation:** `EXISTS` utilizes **semi-join** optimization. Once the subquery resolves a single matching row, the engine immediately yields `TRUE` and stops searching, making it highly efficient. `IN` fetches the entire list of values from the subquery first before performing the comparison, which can be less efficient on large datasets (especially if nullable).

---

### Q55. LIKE Wildcards
**Which SQL `LIKE` pattern matches any string that starts with the letter 'W' and is at least 3 characters in length?**
* **A.** `'W%'`
* **B.** `'W__%'`
* **C.** `'W*'`
* **D.** `'W_?'`

**Correct Answer:** **B**  
**Explanation:** 
- `_` represents exactly **one** wildcard character.
- `%` represents **zero or more** characters.  
Therefore, `'W__%'` matches 'W' + two mandatory characters (specified by the two underscores `__`) + zero or more characters (specified by `%`), enforcing a minimum length of 3.

---

### Q56. Foreign Key Cascades
**If a foreign key constraint is configured with `ON DELETE CASCADE`, what happens when a parent row is deleted?**
* **A.** The database throws a referential integrity error and blocks the deletion.
* **B.** The database deletes the parent row and sets the child table's foreign key columns to `NULL`.
* **C.** The database automatically deletes all matching child rows in the referencing table.
* **D.** The parent row is deleted, but the child rows remain unchanged, creating orphaned records.

**Correct Answer:** **C**  
**Explanation:** `ON DELETE CASCADE` automatically propagates deletion down the relationship chain. Deleting a row in the parent table automatically triggers the immediate deletion of any associated rows in the child table.

---

### Q57. ACID Properties (Atomicity)
**What does "Atomicity" guarantee in a database transaction?**
* **A.** It guarantees that data is secure from external cyber attacks.
* **B.** It guarantees that a transaction is treated as a single "all-or-nothing" unit of work. If any part of the transaction fails, the entire transaction is rolled back, leaving the database unchanged.
* **C.** It guarantees that concurrent queries return identical results.
* **D.** It ensures that transactions are written to multiple disks.

**Correct Answer:** **B**  
**Explanation:** **Atomicity** ensures that a transaction is completely indivisible. All database modifications within a transaction must complete successfully and commit together. If even a single statement fails, the database rolls back all modifications to maintain system state integrity.

---

### Q58. Clustered Index Limit
**How many clustered indexes can you create on a single SQL database table?**
* **A.** Unlimited
* **B.** Exactly 1
* **C.** Up to 256
* **D.** None, indexes are only non-clustered.

**Correct Answer:** **B**  
**Explanation:** A clustered index dictates the physical sorting and storage order of the actual table data rows on the storage disk. Since data rows can only be physically sorted and stored in a single order, **you can have at most one clustered index per table**.

---

### Q59. Query Execution order
**In what order does a SQL engine logically evaluate the following clauses?**
```sql
SELECT (1) | FROM (2) | JOIN (3) | WHERE (4) | HAVING (5)
```
* **A.** 1 -> 2 -> 3 -> 4 -> 5
* **B.** 2 -> 3 -> 4 -> 5 -> 1
* **C.** 2 -> 4 -> 3 -> 1 -> 5
* **D.** 4 -> 2 -> 3 -> 5 -> 1

**Correct Answer:** **B**  
**Explanation:** The logical query execution sequence is:
1. `FROM` & `JOIN` (collect and link the target tables).
2. `WHERE` (filter the raw source rows).
3. `GROUP BY` & `HAVING` (group rows and filter the aggregates).
4. `SELECT` (project final columns and compute functions).

---

### Q60. Common Table Expressions (CTEs)
**What is a Common Table Expression (CTE) in SQL?**
* **A.** A permanent table stored on disk for global access.
* **B.** A temporary named result set defined within the execution scope of a single `SELECT`, `INSERT`, `UPDATE`, or `DELETE` statement using the `WITH` keyword.
* **C.** A type of index used to speed up string queries.
* **D.** An external database link.

**Correct Answer:** **B**  
**Explanation:** A CTE is a temporary, named result set. It is defined using the `WITH query_name AS (SELECT ...)` syntax. It acts like a temporary view that exists only during the execution of that specific query, improving query readability and enabling recursive execution paths.
