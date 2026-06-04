# Node.js Interview Roadmap & Comprehensive Point-by-Point Study Notes

Node.js is one of the most widely used technologies for building scalable, high-performance back-end systems. This document serves as a structured preparation roadmap and a highly detailed, point-by-point interview reference guide.

---

## 🗺️ The Node.js Master Roadmap

To become proficient in Node.js for production-grade roles, structure your study path as follows:

```mermaid
graph TD
    A[Phase 1: Foundations] --> B[Phase 2: Core Modules & APIs]
    B --> C[Phase 3: Web Server Development]
    C --> D[Phase 4: Scaling & Concurrency]
    D --> E[Phase 5: Production & Security]

    subgraph Phase 1: Foundations
        A1[JavaScript Runtime V8]
        A2[Event Loop & libuv]
        A3[Single-Threaded Model]
        A4[Asynchronous Paradigms]
    end

    subgraph Phase 2: Core Modules & APIs
        B1[Streams & Buffers]
        B2[Event Emitter]
        B3[File System fs]
        B4[CJS vs ESM Module Systems]
    end

    subgraph Phase 3: Web Server Development
        C1[HTTP/HTTPS Protocols]
        C2[Express.js & Middleware]
        C3[REST APIs Design]
        C4[Database Integrations]
    end

    subgraph Phase 4: Scaling & Concurrency
        D1[Cluster Module]
        D2[Child Processes]
        D3[Worker Threads]
        D4[PM2 & Load Balancing]
    end

    subgraph Phase 5: Production & Security
        E1[Memory Leak Profiling]
        E2[Security Headers & CORS]
        E3[Error Handling Policies]
        E4[Docker & Deployment]
    end
```

---

## 📝 Section-by-Section Interview Study Notes

---

### 1. Node.js Core Architecture & Runtime

* **What is Node.js?**  
  Node.js is an open-source, cross-platform JavaScript runtime environment built on Google's **V8 Engine** that allows developers to execute JavaScript code server-side. It is **not** a programming language or a framework; it is a runtime environment.
* **The Single-Threaded Event Loop Model:**  
  * Node.js executes JavaScript code on a **single main thread**, which makes it highly memory-efficient because it does not incur the overhead of thread-creation and context-switching for every incoming request.
  * To handle concurrency, Node.js delegates all blocking, heavy, or I/O operations (such as reading from disk, database queries, or network requests) to the operating system or a pool of background threads.
* **What is `libuv`?**  
  `libuv` is a multi-platform C library that Node.js uses to manage asynchronous I/O operations. It provides:
  * The **Event Loop** mechanism.
  * A default **Thread Pool** (containing 4 threads by default, configurable up to 128 using `process.env.UV_THREADPOOL_SIZE`).
  * Cross-platform abstractions for file systems, DNS, TCP sockets, and child processes.
* **The Phases of the Event Loop (Crucial Interview Topic):**  
  The Event Loop executes continuously in a specific sequence of phases:
  ```
  [Start] ──> 1. Timers (setTimeout, setInterval)
            ──> 2. Pending Callbacks (Deferred I/O errors)
            ──> 3. Idle, Prepare (Internal engine loops)
            ──> 4. Poll (Retrieve new I/O events)
            ──> 5. Check (setImmediate callbacks)
            ──> 6. Close Callbacks (socket.on('close')) ──> [Loop Ends/Restarts]
  ```
  * **Timers Phase:** Executes callbacks scheduled by `setTimeout()` and `setInterval()`.
  * **Pending Callbacks Phase:** Executes system-level I/O callbacks (e.g., TCP socket errors).
  * **Poll Phase:** Retrieves new I/O events; executes I/O-related callbacks (almost all callbacks except timers, close, and `setImmediate`).
  * **Check Phase:** Executes callbacks scheduled explicitly by `setImmediate()`.
  * **Close Callbacks Phase:** Executes socket cleanup or destruction callbacks (e.g., `socket.on('close', ...)`).
* **`process.nextTick()` vs. `setImmediate()`:**  
  * `process.nextTick()` is **not** part of the libuv event loop. It executes callbacks immediately after the current operation completes, *before* the Event Loop transitions to the next phase. Overusing `process.nextTick()` can starve the event loop by preventing it from reaching the next phase.
  * `setImmediate()` schedules callbacks to run explicitly in the **Check Phase** of the Event Loop.

---

### 2. Modules & Module Resolution System

* **CommonJS (CJS) vs. ES Modules (ESM):**
  | Feature | CommonJS (CJS) | ES Modules (ESM) |
  | :--- | :--- | :--- |
  | **Syntax** | `const module = require('path')` | `import module from 'path'` |
  | **Export** | `module.exports = ...` or `exports.x` | `export default ...` or `export const x` |
  | **Loading** | Synchronous | Asynchronous |
  | **Execution** | Runtime dynamic loading | Static analysis at compile time |
  | **File Extension** | `.js` (default) or `.cjs` | `.mjs` (or `.js` with `"type": "module"`) |
  | **Globals** | Supports `__dirname`, `__filename` | Does not support them directly (must use `import.meta.url`) |
* **Module Caching:**  
  When a module is loaded using `require()` or `import`, Node.js caches it in memory after its first execution. Subsequent calls to import that same module return the cached exports object. If you modify a module's local state, those changes are shared across the application.
* **How `require()` Resolves Modules (Resolution Algorithm):**  
  1. Checks if it is a core module (e.g., `fs`, `path`).
  2. If it begins with `/`, `./`, or `../`, it attempts to locate the file directly.
  3. If not, it searches the current directory's `node_modules/`. If not found, it traverses up the parent folders' `node_modules/` recursively until it reaches the root directory.

---

### 3. Asynchronous Flow & Concurrency Controls

* **Non-Blocking I/O vs. Asynchronous Programming:**  
  Non-blocking refers to the system call returning immediately without waiting for the physical data operation to complete. Asynchronous programming is the application design pattern built on top of this, using callbacks, promises, or async/await to handle the deferred completion.
* **Callback Hell and Remedies:**  
  Excessive nesting of asynchronous callbacks makes code unreadable and hard to maintain. Remedies include:
  * Modularizing code into named helper functions.
  * Wrapping legacy APIs in Promises using `util.promisify()`.
  * Adopting modern `async/await` syntax.
* **Error-First Callbacks:**  
  The standard convention in Node.js for callbacks where the first parameter is reserved for an error object, and the second parameter represents the successful data payload:
  ```javascript
  fs.readFile('file.txt', (err, data) => {
    if (err) {
      // handle error first
      return console.error(err);
    }
    // process data
    console.log(data.toString());
  });
  ```

---

### 4. Buffer, Streams, & File System Operations

* **What is a Buffer?**  
  JavaScript historically did not have a way to read or manipulate raw binary data streams. Node.js introduced the `Buffer` class, which allocates a raw, fixed-size chunk of memory **outside the V8 heap** specifically to store raw binary bytes.
* **What are Streams?**  
  Streams are collection abstractions (like arrays or strings) designed to process data chunk-by-chunk in real-time, rather than loading the entire file into memory at once. This enables handling huge files (gigabytes of video or log files) with minimal memory consumption.
* **The 4 Types of Streams:**
  1. **Readable:** Streams you can read data from (e.g., `fs.createReadStream()`, HTTP incoming request).
  2. **Writable:** Streams you can write data to (e.g., `fs.createWriteStream()`, HTTP outgoing response).
  3. **Duplex:** Streams that are both Readable and Writable (e.g., TCP net sockets).
  4. **Transform:** A type of Duplex stream that modifies or transforms data as it is read and written (e.g., `zlib.createGzip()` compression stream).
* **What is Backpressure?**  
  Backpressure occurs when a Readable stream reads data faster than the target Writable stream can write it. If unmanaged, the incoming data chunks will build up in memory, potentially crashing the application.
  * **Solution:** In Node.js, calling `.pipe()` automatically manages backpressure by pausing the readable stream when the writable stream's internal buffer is full (`highWaterMark`), and resuming it when the writable stream emits the `drain` event.

---

### 5. Event Emitter & Event-Driven Architecture

* **The Publish-Subscribe (Pub-Sub) Pattern:**  
  Node.js core is built entirely on the Event-Driven architecture using the `EventEmitter` class from the `events` module.
* **Basic EventEmitter usage:**
  ```javascript
  const EventEmitter = require('events');
  const myEmitter = new EventEmitter();

  // Register listener
  myEmitter.on('userLoggedIn', (user) => {
    console.log(`Welcome, ${user}`);
  });

  // Emit event
  myEmitter.emit('userLoggedIn', 'Chandan');
  ```
* **Memory Leaks with Event Listeners:**  
  If you register event listeners on long-lived objects (like server processes or global singletons) inside temporary request handlers, those listeners will accumulate in memory. Because the event emitter maintains a reference to the listener, the listener and its enclosing closures cannot be garbage-collected.
  * **Prevention:** Always remove listeners using `.off()` or `.removeListener()`, or use `.once()` for single-use event execution.

---

### 6. Scaling & Concurrency: Process vs. Thread

* **Child Process vs. Worker Threads vs. Cluster:**
  | Feature | Child Process | Worker Threads | Cluster Module |
  | :--- | :--- | :--- | :--- |
  | **Memory Space** | Isolated (separate V8 instance) | Shared memory space | Isolated processes |
  | **Communication** | IPC (Inter-Process Comm) | `parentPort` message / SharedArrayBuffer | IPC |
  | **Overhead** | High (loads entire V8 runtime) | Low (shares same V8 environment) | High |
  | **Primary Use Case** | Executing external shell/system binaries | Computational/CPU-bound tasks in JS | Scaling network servers across CPU cores |
* **`child_process` execution methods:**
  * `exec()`: Spawns a shell and runs a command, buffering the entire output in memory. Ideal for short-running utility commands.
  * `spawn()`: Spawns a process asynchronously and streams the output via stdout/stderr. Ideal for long-running processes or large outputs.
  * `fork()`: A special case of `spawn()` that runs a new Node.js instance and establishes an IPC communication channel between parent and child.
* **The Cluster Module & Load Balancing:**  
  The `cluster` module allows you to easily spawn a pool of worker processes that all share the same network ports. The master process load-balances incoming TCP connections across the workers using a **Round-Robin** algorithm (by default on non-Windows platforms).

---

### 7. Express.js & Middleware Lifecycle

* **What is Middleware?**  
  Middleware functions are functions that have access to the request object (`req`), the response object (`res`), and the next middleware function in the application’s request-response cycle (usually denoted as `next`).
* **Middleware execution chain:**
  ```
  Incoming Request ──> Middleware 1 ──> Middleware 2 ──> Route Handler ──> Outgoing Response
                           │                 │
                      next() ┘          next() ┘
  ```
  If a middleware does not send a response back to the client, it **must** call `next()` to pass control to the subsequent middleware. Otherwise, the request will hang indefinitely.
* **Error-Handling Middleware:**  
  Error-handling middleware functions are defined with **exactly four arguments** instead of three. The presence of the `err` argument tells Express to treat it specifically as an error handler:
  ```javascript
  app.use((err, req, res, next) => {
    console.error(err.stack);
    res.status(500).json({ error: 'Internal Server Error' });
  });
  ```

---

### 8. Robust Error Handling Protocols

* **Operational vs. Programmer Errors:**  
  * **Operational Errors:** Known runtime failures that are expected in a production environment (e.g., database connection timeout, file not found, API rate limit exceeded). These should be handled gracefully using `try-catch` blocks, Promise rejections, or error-first callbacks.
  * **Programmer Errors:** Unexpected bugs in the code (e.g., `ReferenceError: x is not defined`, accessing properties of `undefined`). The best response to programmer errors is to log the error, crash the process immediately, and let a process manager (like PM2 or Kubernetes) restart a clean instance.
* **Uncaught Exceptions & Unhandled Rejections:**  
  * `process.on('uncaughtException', ...)`: Captures synchronous errors that were not caught by any try-catch block.
  * `process.on('unhandledRejection', ...)`: Captures asynchronous Promises that were rejected but did not have a `.catch()` block attached.
  * **Critical Practice:** Once an `uncaughtException` occurs, the application state is considered dirty and unstable. Log the error and execute `process.exit(1)` to restart the server safely.

---

### 9. Web Security Best Practices in Node.js

* **Preventing SQL/NoSQL Injections:**  
  Always use parameterized queries, prepared statements, or ORM/ODM sanitization layer libraries to prevent users from executing malicious script payloads via input fields.
* **Enforcing HTTPS & CORS:**  
  * Use the **Helmet** middleware in Express to automatically configure secure HTTP headers (e.g., Content-Security-Policy, X-Frame-Options to prevent clickjacking).
  * Use the **cors** middleware to restrict domain access to trusted origins.
* **Rate Limiting:**  
  Prevent Denial of Service (DoS) and brute-force attacks by limiting the number of requests a client can make in a given timeframe (using libraries like `express-rate-limit` or Redis-backed tokens).

---

### 10. Package Management & Semantic Versioning

* **`package.json` vs. `package-lock.json`:**  
  * `package.json`: Contains general metadata, scripts, and lists the dependencies with acceptable version ranges.
  * `package-lock.json`: Automatically generated during package installation. It locks down the **exact dependency tree** and versions installed, along with cryptographic integrity hashes (`integrity`), ensuring that all team members and deployment servers run identical environments.
* **Semantic Versioning (SemVer) Operators:**  
  Given a version pattern `MAJOR.MINOR.PATCH` (e.g., `1.4.2`):
  * **Tilde (`~1.4.2`):** Installs updates matching only the **Patch** version (allows `1.4.x`, but not `1.5.0`).
  * **Caret (`^1.4.2`):** Installs updates matching **Minor** and **Patch** versions, but does not allow major breaking changes (allows `1.x.x`, but not `2.0.0`).
  * **Exact (`1.4.2`):** Restricts installation to that exact version only.
