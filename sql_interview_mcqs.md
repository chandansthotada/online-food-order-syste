# SQL Interview MCQs: Comprehensive Study Guide

This document is a highly curated collection of **60 SQL Multiple-Choice Questions (MCQs)** commonly asked in technical interviews at top-tier companies (such as FAANG, fintech startups, and major enterprise systems). 

The questions are organized into four progressive categories:
1. **Fundamentals, DDL, DML, and Constraints** (Questions 1 - 15)
2. **Intermediate SQL, Joins, and Grouping** (Questions 16 - 30)
3. **Advanced SQL, Window Functions, and CTEs** (Questions 31 - 45)
4. **Database Design, Transactions, Tuning, and Optimization** (Questions 46 - 60)

---

## Category 1: Fundamentals, DDL, DML, and Constraints

### Q1. TRUNCATE vs. DELETE
**Which of the following statements is TRUE regarding the difference between `TRUNCATE` and `DELETE` commands in SQL?**
* **A.** `DELETE` is a DDL command, whereas `TRUNCATE` is a DML command.
* **B.** `TRUNCATE` can be rolled back in all database systems, but `DELETE` cannot.
* **C.** `TRUNCATE` resets the identity column counter, whereas `DELETE` does not.
* **D.** `DELETE` is faster than `TRUNCATE` because it releases the storage space immediately.

**Correct Answer:** **C**  
**Asked at:** *Infosys, TCS, Wipro*  
**Explanation:** `TRUNCATE` is a DDL (Data Definition Language) operation that removes all rows from a table by deallocating the data pages used to store the table data, which resets any auto-incrementing identity values. `DELETE` is a DML (Data Manipulation Language) operation that deletes rows one by one and logs each row deletion in the transaction log, meaning it does not reset the identity/auto-increment counter.

---

### Q2. Handling NULLs with `NOT IN`
**Consider a table `Employees` where some rows have `ManagerID` as `NULL`. What is the result of the following query?**
```sql
SELECT EmployeeID 
FROM Employees 
WHERE EmployeeID NOT IN (SELECT ManagerID FROM Employees);
```
* **A.** It returns all employees who are not managers.
* **B.** It returns an empty set (no rows).
* **C.** It returns only the employees who have a `ManagerID` of `NULL`.
* **D.** It throws a syntax error.

**Correct Answer:** **B**  
**Asked at:** *Amazon, Microsoft*  
**Explanation:** In SQL, `NOT IN (val1, val2, ... NULL)` evaluates to `UNKNOWN` for all comparisons. Because the subquery returns at least one `NULL` value (the CEO's manager is NULL, for example), the entire `WHERE` clause evaluates to `UNKNOWN` or `FALSE` for every single row. Consequently, the query returns no rows. To fix this, a `WHERE ManagerID IS NOT NULL` filter must be added inside the subquery.

---

### Q3. Behavior of `COUNT(*)` vs. `COUNT(column)`
**What is the difference between `SELECT COUNT(*)` and `SELECT COUNT(column_name)`?**
* **A.** `COUNT(*)` counts all rows including duplicate and `NULL` values; `COUNT(column_name)` counts all rows except those where the specified column is `NULL`.
* **B.** `COUNT(*)` only counts rows that contain no `NULL` values at all.
* **C.** Both return exactly the same value under all conditions.
* **D.** `COUNT(column_name)` is always faster than `COUNT(*)` because it checks only one column.

**Correct Answer:** **A**  
**Asked at:** *Walmart, Cognizant*  
**Explanation:** `COUNT(*)` counts every row in the table or group, regardless of whether individual columns contain `NULL`s. `COUNT(column_name)` explicitly ignores any rows where `column_name` is `NULL`.

---

### Q4. Primary Key vs. Unique Key
**Which of the following is a key difference between a `PRIMARY KEY` constraint and a `UNIQUE` constraint?**
* **A.** A table can have multiple `PRIMARY KEY` constraints but only one `UNIQUE` constraint.
* **B.** A `PRIMARY KEY` constraint automatically creates a non-clustered index, while a `UNIQUE` constraint creates a clustered index.
* **C.** A `PRIMARY KEY` column cannot contain `NULL` values, whereas a `UNIQUE` constraint column can allow one (or sometimes more, depending on the DBMS) `NULL` value.
* **D.** Only `PRIMARY KEY` columns can be referenced by foreign keys.

**Correct Answer:** **C**  
**Asked at:** *Capgemini, Accenture*  
**Explanation:** By definition, `PRIMARY KEY` columns are strictly `NOT NULL`. A `UNIQUE` constraint enforces uniqueness but allows `NULL` values (most RDBMSs like SQL Server allow exactly one `NULL` to maintain uniqueness, whereas PostgreSQL and Oracle allow multiple `NULL` values because `NULL <> NULL` in SQL).

---

### Q5. Referential Integrity Actions
**A foreign key is defined with `ON DELETE SET NULL`. If a parent row is deleted, what happens to the matching rows in the child table?**
* **A.** The child rows are deleted automatically.
* **B.** The query fails and throws a referential integrity violation error.
* **C.** The foreign key column values in the child rows are set to `NULL`.
* **D.** The child rows remain completely unchanged.

**Correct Answer:** **C**  
**Asked at:** *Oracle, IBM*  
**Explanation:** The `ON DELETE SET NULL` referential action updates the foreign key columns in the referencing (child) rows to `NULL` when the referenced row in the parent table is deleted.

---

### Q6. `WHERE` vs. `HAVING` Clause
**When filtering grouped data, what is the primary difference between `WHERE` and `HAVING`?**
* **A.** `WHERE` filters rows before any groupings/aggregations are performed, while `HAVING` filters grouped rows after aggregation.
* **B.** `HAVING` can filter rows based on individual values, whereas `WHERE` can only filter groups.
* **C.** `WHERE` can use aggregate functions like `SUM()` and `AVG()`, while `HAVING` cannot.
* **D.** There is no functional difference; they are interchangeable.

**Correct Answer:** **A**  
**Asked at:** *Deloitte, EY*  
**Explanation:** The SQL engine applies the `WHERE` clause to individual rows *before* performing `GROUP BY` operations. The `HAVING` clause is applied *after* grouping to filter out aggregated values (e.g., `HAVING SUM(sales) > 1000`).

---

### Q7. `COALESCE` Function Behavior
**What is the return value of `COALESCE(NULL, NULL, 'Antigravity', 'Google', NULL)`?**
* **A.** `NULL`
* **B.** `'Antigravity'`
* **C.** `'Google'`
* **D.** An array containing all non-null values.

**Correct Answer:** **B**  
**Asked at:** *Amazon, Flipkart*  
**Explanation:** The `COALESCE()` function evaluates its arguments in order and returns the **first non-null value** in the list. Here, the first two values are `NULL`, and the third is `'Antigravity'`, which is returned.

---

### Q8. Pattern Matching Wildcards
**In a SQL `LIKE` clause, which character represents a wildcard that matches exactly one single character?**
* **A.** `%` (Percent sign)
* **B.** `*` (Asterisk)
* **C.** `_` (Underscore)
* **D.** `?` (Question mark)

**Correct Answer:** **C**  
**Asked at:** *Wipro, HCL*  
**Explanation:** The percent sign (`%`) matches zero or more characters, whereas the underscore (`_`) matches exactly **one** single character.

---

### Q9. SQL Logical Query Execution Order
**What is the correct logical order of query execution for the following SQL clauses?**
```sql
SELECT ... FROM ... WHERE ... GROUP BY ... HAVING ... ORDER BY ...
```
* **A.** `SELECT` -> `FROM` -> `WHERE` -> `GROUP BY` -> `HAVING` -> `ORDER BY`
* **B.** `FROM` -> `WHERE` -> `GROUP BY` -> `HAVING` -> `SELECT` -> `ORDER BY`
* **C.** `FROM` -> `WHERE` -> `SELECT` -> `GROUP BY` -> `HAVING` -> `ORDER BY`
* **D.** `FROM` -> `GROUP BY` -> `WHERE` -> `HAVING` -> `SELECT` -> `ORDER BY`

**Correct Answer:** **B**  
**Asked at:** *Netflix, Google*  
**Explanation:** The SQL engine executes clauses in this logical order:
1. `FROM` (identify tables and join them)
2. `WHERE` (filter base rows)
3. `GROUP BY` (group rows)
4. `HAVING` (filter grouped/aggregated rows)
5. `SELECT` (project columns and compute expressions)
6. `ORDER BY` (sort final output)
7. `LIMIT` / `OFFSET` (slice output)

---

### Q10. `CHAR` vs. `VARCHAR` Storage
**If a column is defined as `CHAR(10)` and you insert the string `'SQL'`, how many bytes/characters are physically stored (ignoring encoding details)?**
* **A.** 3 characters
* **B.** 10 characters (the string `'SQL'` padded with 7 trailing spaces)
* **C.** 4 characters (the string plus a null terminator)
* **D.** It depends on the size of the database.

**Correct Answer:** **B**  
**Asked at:** *Salesforce, Oracle*  
**Explanation:** `CHAR(N)` is a **fixed-length** data type. If the inserted string is shorter than `N`, the database pads the value with trailing spaces to fill the defined length. `VARCHAR(N)` is a variable-length data type and would only store the 3 characters of `'SQL'` along with a small prefix indicating length.

---

### Q11. `UNION` vs. `UNION ALL`
**What is the primary operational difference between the `UNION` and `UNION ALL` operators?**
* **A.** `UNION ALL` retains duplicate rows, while `UNION` automatically filters out duplicate rows.
* **B.** `UNION` is faster because it does not have to check for duplicate rows.
* **C.** `UNION` can join tables with different numbers of columns, while `UNION ALL` cannot.
* **D.** `UNION ALL` requires the data types of columns to match exactly, whereas `UNION` performs automatic type conversion.

**Correct Answer:** **A**  
**Asked at:** *Accenture, Tech Mahindra*  
**Explanation:** `UNION` performs a de-duplication step (usually using a sort or hash match operator internally), which filters out duplicate rows between the datasets. `UNION ALL` simply appends the datasets together, keeping duplicates. As a result, `UNION ALL` is significantly faster.

---

### Q12. Self-Joins
**What is a "Self-Join" in SQL?**
* **A.** A join that automatically matches a table's primary key with its own primary key.
* **B.** A mechanism to join a table to itself by using table aliases.
* **C.** A join operation that runs without requiring any `ON` condition.
* **D.** A special query that can only be run on temporary tables.

**Correct Answer:** **B**  
**Asked at:** *Uber, Ola*  
**Explanation:** A self-join is a regular join in which a table is joined to itself. This is highly useful for querying hierarchical data (e.g., finding the name of an employee's manager when both are in the same `Employees` table) by using distinct table aliases (e.g., `FROM Employees e JOIN Employees m ON e.ManagerID = m.EmployeeID`).

---

### Q13. `ANY` / `ALL` Operators
**Given a table with values `(10, 20, 30)`, which values will be returned by a query containing `WHERE value > ALL (10, 20)`?**
* **A.** `10`, `20`, and `30`
* **B.** `20` and `30`
* **C.** `30` only
* **D.** No rows will be returned.

**Correct Answer:** **C**  
**Asked at:** *Cisco, Intel*  
**Explanation:** The `> ALL` operator requires the value to be strictly greater than *every* single value returned by the subquery or list. Since 30 is the only value greater than both 10 and 20, only 30 is returned.

---

### Q14. `EXISTS` vs. `IN` Semantics
**When checking for existence of matching records in a subquery, which statement is TRUE regarding `EXISTS` vs. `IN`?**
* **A.** `EXISTS` returns true as soon as it finds a single match, whereas `IN` scans the entire list of values returned by the subquery (unless optimized by the compiler).
* **B.** `IN` is always faster than `EXISTS` regardless of the size of the datasets.
* **C.** `EXISTS` checks values in a comma-separated string, while `IN` checks a table column.
* **D.** `EXISTS` can only evaluate single-column outputs, while `IN` can handle multi-column subqueries.

**Correct Answer:** **A**  
**Asked at:** *SAP, Salesforce*  
**Explanation:** `EXISTS` uses "semi-join" logic. The query engine stops evaluating the subquery for a given row as soon as a single match is found, making it highly efficient for existence checks, especially when dealing with nullable columns or large datasets.

---

### Q15. Conditional Aggregation using `CASE WHEN`
**Which SQL query correctly counts the number of active orders (where `status = 'Active'`) and inactive orders (where `status = 'Inactive'`) as separate columns in a single row?**
* **A.** 
  ```sql
  SELECT COUNT(status = 'Active') AS Active, COUNT(status = 'Inactive') AS Inactive FROM Orders;
  ```
* **B.** 
  ```sql
  SELECT 
    SUM(CASE WHEN status = 'Active' THEN 1 ELSE 0 END) AS Active,
    SUM(CASE WHEN status = 'Inactive' THEN 1 ELSE 0 END) AS Inactive
  FROM Orders;
  ```
* **C.** 
  ```sql
  SELECT status, COUNT(*) FROM Orders GROUP BY status;
  ```
* **D.** 
  ```sql
  SELECT COUNT(*) FROM Orders WHERE status IN ('Active', 'Inactive');
  ```

**Correct Answer:** **B**  
**Asked at:** *eBay, Target*  
**Explanation:** Option B uses **conditional aggregation** with `SUM()` and `CASE WHEN`. For each row, if `status` matches, it yields 1, else 0. Summing these 1s and 0s gives the correct counts in separate columns in a single output row. Option C returns multiple rows (one per status), not a single row with separate columns.

---

## Category 2: Intermediate SQL, Joins, and Grouping

### Q16. Left Join with a `WHERE` Filter
**Consider these two tables:**
* `Customers (CustomerID, CustomerName)`
* `Orders (OrderID, CustomerID, OrderDate)`

**What is the behavior of the following query?**
```sql
SELECT c.CustomerName, o.OrderID 
FROM Customers c 
LEFT JOIN Orders o ON c.CustomerID = o.CustomerID 
WHERE o.OrderDate > '2026-01-01';
```
* **A.** It returns all customers, and their order IDs if they placed an order after Jan 1, 2026, otherwise NULL.
* **B.** It effectively behaves as an `INNER JOIN`, returning only customers who placed an order after Jan 1, 2026.
* **C.** It throws a syntax error because you cannot filter a `LEFT JOIN` using a `WHERE` clause.
* **D.** It returns all orders after Jan 1, 2026, but excludes customers who do not have an order.

**Correct Answer:** **B**  
**Asked at:** *Amazon, Apple*  
**Explanation:** Placing a filter on the matching column of the *right* table in the `WHERE` clause (i.e., `WHERE o.OrderDate > ...`) forces the query engine to filter out any rows where `OrderDate` is `NULL`. Since unmatched customers in a `LEFT JOIN` have `NULL` values for all `Orders` columns, they are discarded. To preserve the `LEFT JOIN` behavior, the filter must be moved to the `ON` clause: `ON c.CustomerID = o.CustomerID AND o.OrderDate > '2026-01-01'`.

---

### Q17. Full Outer Join Simulation in MySQL
**MySQL does not natively support `FULL OUTER JOIN`. How can you simulate a `FULL OUTER JOIN` of two tables `A` and `B`?**
* **A.** Use `A LEFT JOIN B` and intersect it with `A RIGHT JOIN B`.
* **B.** Use `A LEFT JOIN B` and append `A RIGHT JOIN B` using `UNION`.
* **C.** Run a `CROSS JOIN` followed by a `WHERE` clause matching key columns.
* **D.** MySQL cannot simulate a `FULL OUTER JOIN` under any circumstances.

**Correct Answer:** **B**  
**Asked at:** *Facebook, Stripe*  
**Explanation:** A `FULL OUTER JOIN` returns all rows when there is a match in either left or right table. By taking the `LEFT JOIN` (which gets all left rows and matched right rows) and `UNION`ing it with the `RIGHT JOIN` (which gets all right rows and matched left rows), you retrieve the complete outer join set. The `UNION` operator automatically removes the duplicate matched rows.

---

### Q18. Cross Join Behavior
**If Table A has 15 rows and Table B has 10 rows, how many rows will be returned by a `CROSS JOIN` between Table A and Table B?**
* **A.** 25 rows
* **B.** 15 rows
* **C.** 150 rows
* **D.** 5 rows

**Correct Answer:** **C**  
**Asked at:** *Google, Netflix*  
**Explanation:** A `CROSS JOIN` produces the Cartesian product of the two tables. Every row from Table A is matched with every row from Table B. Total rows = `15 * 10 = 150`.

---

### Q19. Grouping by Multiple Columns
**Given a table `Sales (Region, Product, Amount)`. If you run the query `SELECT Region, Product, SUM(Amount) FROM Sales GROUP BY Region, Product;`, how is the result grouped?**
* **A.** The rows are aggregated by `Region` first, and then within each region, further aggregated by `Product`.
* **B.** The query aggregates by `Region`, and the `Product` column shows a random product name.
* **C.** The query fails because you can only group by one column at a time.
* **D.** The query aggregates only by `Product`, ignoring the `Region` column.

**Correct Answer:** **A**  
**Asked at:** *Uber, Lyft*  
**Explanation:** In SQL, you can group by multiple columns. The engine creates a distinct bucket/group for every unique **combination** of values in the listed grouping columns (`Region` + `Product`) and aggregates values within each combination.

---

### Q20. Handling NULLs in `GROUP BY`
**How does the `GROUP BY` clause handle rows that contain `NULL` values in the grouping column?**
* **A.** It filters out and discards all rows containing `NULL` in that column.
* **B.** It throws a runtime error.
* **C.** It groups all `NULL` values together into a single group/row.
* **D.** It places each `NULL` value into its own individual separate row.

**Correct Answer:** **C**  
**Asked at:** *Walmart, Target*  
**Explanation:** The `GROUP BY` clause treats all `NULL` values in a grouping column as equal and groups them together into a single group, displaying `NULL` as the group label in the output.

---

### Q21. Correlated Subqueries
**What defines a "Correlated Subquery" in SQL?**
* **A.** A subquery that runs completely independently of the main outer query.
* **B.** A subquery that references one or more columns of the outer query, executing once for each row evaluated by the outer query.
* **C.** A subquery that contains a `JOIN` clause.
* **D.** A subquery that must return a scalar value.

**Correct Answer:** **B**  
**Asked at:** *Goldman Sachs, Morgan Stanley*  
**Explanation:** A correlated subquery uses values from the outer query. Because its execution depends on the current row being processed by the outer query, it logically runs repeatedly (once for every row in the outer query), which can make it slower than independent subqueries.

---

### Q22. Relational Division (SQL Division)
**Which scenario represents a classic "Relational Division" problem in SQL?**
* **A.** Finding the department with the highest average salary.
* **B.** Finding all customers who bought **all** products listed in a specific catalog.
* **C.** Dividing a budget column by the count of employees in a department.
* **D.** Joining a table with itself to find duplicate accounts.

**Correct Answer:** **B**  
**Asked at:** *Oracle, Microsoft*  
**Explanation:** Relational division is used when you want to identify elements in one table (e.g., `Customers`) that are associated with *all* elements of another table (e.g., `Products`). A typical solution involves checking if the count of distinct products bought by a customer equals the total count of products in the catalog.

---

### Q23. Aggregate Functions without `GROUP BY`
**What happens if you execute the query `SELECT AVG(Salary), Max(Salary) FROM Employees;` on a table with 100 rows?**
* **A.** It throws an error because there is no `GROUP BY` clause.
* **B.** It returns 100 rows, each displaying the average and maximum salary.
* **C.** It returns a single row containing the overall average and maximum salary.
* **D.** It returns 1 row for each distinct salary value.

**Correct Answer:** **C**  
**Asked at:** *Adobe, Autodesk*  
**Explanation:** If you use aggregate functions without a `GROUP BY` clause, the entire table is treated as a single group. The query returns exactly one row containing the calculated aggregates over the whole dataset.

---

### Q24. Evaluation Order of Joins
**In a query joining three tables: `FROM A JOIN B ON A.id = B.id JOIN C ON B.id = C.id`, how are they logically processed?**
* **A.** Table A is joined with Table B first, and the resulting intermediate set is joined with Table C.
* **B.** Table A, B, and C are loaded into memory and joined simultaneously.
* **C.** Table B is joined with Table C first, and Table A is ignored unless explicitly placed first.
* **D.** The order is determined purely by the physical alphabetical names of the tables.

**Correct Answer:** **A**  
**Asked at:** *Visa, Mastercard*  
**Explanation:** Logically, joins are processed from left to right as written in the query. First, `A JOIN B` is evaluated to produce a virtual table, which is then joined with `C`. However, the physical query optimizer may reorder these operations if it finds a more efficient execution path (e.g., using indexes).

---

### Q25. `SELECT DISTINCT` with `ORDER BY`
**Why does the following query fail in standard SQL?**
```sql
SELECT DISTINCT Category 
FROM Products 
ORDER BY Price;
```
* **A.** `DISTINCT` queries cannot be sorted.
* **B.** The `Price` column is not in the `SELECT` list. Since multiple rows with different prices can match a single `Category`, sorting by `Price` becomes ambiguous.
* **C.** You must use `ORDER BY Category` first before sorting by `Price`.
* **D.** `Price` is a numeric column and `Category` is a text column.

**Correct Answer:** **B**  
**Asked at:** *LinkedIn, Twitter*  
**Explanation:** When using `SELECT DISTINCT`, the database groups duplicate records. If multiple products belong to the "Electronics" category but have different prices (e.g., $10 and $1000), sorting the single "Electronics" output row by `Price` is mathematically ambiguous. Thus, standard SQL requires columns in the `ORDER BY` clause of a `DISTINCT` query to be present in the `SELECT` projection.

---

### Q26. Mathematical Operations with NULL
**What is the result of the expression `SELECT 100 + NULL;`?**
* **A.** `100`
* **B.** `0`
* **C.** `NULL`
* **D.** Throws a runtime division error.

**Correct Answer:** **C**  
**Asked at:** *Intuit, Square*  
**Explanation:** Any arithmetic operation (+, -, *, /) involving a `NULL` value evaluates to `NULL` because `NULL` represents an unknown value, and adding an unknown value to a known value results in an unknown value.

---

### Q27. Date Calculations
**Which standard SQL function is used to calculate the number of days between two dates?**
* **A.** `DATE_ADD()`
* **B.** `DATEDIFF()` (or subtraction depending on dialect like `date1 - date2`)
* **C.** `DATE_PART()`
* **D.** `AGE()`

**Correct Answer:** **B**  
**Asked at:** *Home Depot, Lowe's*  
**Explanation:** `DATEDIFF(interval, date1, date2)` (or `DATEDIFF(date1, date2)` in MySQL) returns the difference between two date values. In dialects like PostgreSQL, simple subtraction (`date1 - date2`) returns an interval or integer number of days.

---

### Q28. Substring and Indexing
**What is the 1-based indexing output of `SUBSTRING('Antigravity', 5, 4)` in standard SQL?**
* **A.** `'grav'`
* **B.** `'igra'`
* **C.** `'gravi'`
* **D.** `'anti'`

**Correct Answer:** **A**  
**Asked at:** *PayPal, Stripe*  
**Explanation:** SQL uses **1-based indexing** for strings (unlike 0-based in many programming languages).
- Position 1: 'A'
- Position 5: 'g'
- Extracting 4 characters starting from 'g' (g, r, a, v) yields `'grav'`.

---

### Q29. Deduplication using CTEs
**Which is the cleanest and most standard way to delete duplicate rows from a table while keeping only the row with the lowest `id`?**
* **A.** Write a Python script to download, clean, and re-upload the table.
* **B.** Use a CTE with `ROW_NUMBER()` partitioned by duplicate columns and delete where the row number is greater than 1.
* **C.** Run multiple `DELETE` statements with arbitrary `LIMIT` clauses.
* **D.** Drop the table and re-create it manually.

**Correct Answer:** **B**  
**Asked at:** *Zoom, Slack*  
**Explanation:** By wrapping the table in a Common Table Expression (CTE) and generating row numbers:
```sql
WITH CTE AS (
  SELECT id, ROW_NUMBER() OVER(PARTITION BY email ORDER BY id) as rn
  FROM Users
)
DELETE FROM CTE WHERE rn > 1;
```
This isolates and deletes all duplicate entries (where `rn > 1`), leaving only the first record (`rn = 1`) intact.

---

### Q30. Non-Equi Joins
**What is a "Non-Equi Join"?**
* **A.** A join that connects tables using an inequality operator (such as `<`, `>`, `<=`, `>=`, or `BETWEEN`) instead of the equals (`=`) operator.
* **B.** A join between two tables that have different schemas.
* **C.** A join that returns unmatched rows from the left table.
* **D.** A join where the keys are of different data types.

**Correct Answer:** **A**  
**Asked at:** *Pinterest, Airbnb*  
**Explanation:** While most joins are "Equi-joins" using `=` (e.g., `A.id = B.id`), a non-equi join uses inequality operators. An example is matching employee salaries to salary grade ranges: `FROM Employees e JOIN SalaryGrades g ON e.Salary BETWEEN g.MinSalary AND g.MaxSalary`.

---

## Category 3: Advanced SQL, Window Functions, and CTEs

### Q31. ROW_NUMBER() vs. RANK() vs. DENSE_RANK()
**Suppose you have a dataset of scores: `(100, 90, 90, 80)`. What ranks will be generated for these scores by `RANK()` and `DENSE_RANK()` respectively?**
* **A.** 
  - `RANK()`: `(1, 2, 2, 3)`
  - `DENSE_RANK()`: `(1, 2, 2, 4)`
* **B.** 
  - `RANK()`: `(1, 2, 3, 4)`
  - `DENSE_RANK()`: `(1, 2, 2, 3)`
* **C.** 
  - `RANK()`: `(1, 2, 2, 4)`
  - `DENSE_RANK()`: `(1, 2, 2, 3)`
* **D.** Both will return `(1, 2, 3, 4)`.

**Correct Answer:** **C**  
**Asked at:** *Google, Meta, Amazon*  
**Explanation:** 
- `RANK()` skips rank values if there are ties. The scores get ranks `1`, `2`, `2`, and the next rank is skipped to become `4`.
- `DENSE_RANK()` does not skip ranks. The scores get ranks `1`, `2`, `2`, and the next rank is consecutively `3`.
- `ROW_NUMBER()` would simply assign unique sequential numbers: `1, 2, 3, 4`.

---

### Q32. `LEAD()` and `LAG()` Offset Parameters
**What is the default offset value for the `LEAD(column)` window function if you do not explicitly specify a second argument?**
* **A.** 0
* **B.** 1
* **C.** 2
* **D.** -1

**Correct Answer:** **B**  
**Asked at:** *Uber, Grab*  
**Explanation:** The signature of `LEAD` is `LEAD(expression, offset, default_value)`. If `offset` is omitted, it defaults to `1`, meaning it fetches the value from the immediately following row.

---

### Q33. `FIRST_VALUE()` vs. `LAST_VALUE()` Frame Default
**Consider the query: `SELECT LAST_VALUE(Salary) OVER(ORDER BY HireDate) FROM Employees;`. Why might this query return unexpected results (e.g., the current row's salary instead of the absolute last salary)?**
* **A.** `LAST_VALUE()` is not supported in window functions.
* **B.** The default window frame with `ORDER BY` is `RANGE BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW`. Therefore, `LAST_VALUE` only looks at the rows from the start up to the current row.
* **C.** The function requires an explicit offset parameter.
* **D.** `LAST_VALUE` can only be sorted in descending order.

**Correct Answer:** **B**  
**Asked at:** *Netflix, Spotify*  
**Explanation:** In SQL window functions, if you specify an `ORDER BY` clause without a `ROWS` or `RANGE` frame specification, the default frame is `RANGE BETWEEN UNBOUNDED PRECEDING AND CURRENT ROW`. Since the frame ends at the current row, the "last value" in the current window scope is always the current row's value. To resolve this, specify the frame explicitly: `ROWS BETWEEN UNBOUNDED PRECEDING AND UNBOUNDED FOLLOWING`.

---

### Q34. Running Totals with `SUM() OVER`
**Which query correctly calculates a continuous running total of `sales_amount` ordered by `sale_date`?**
* **A.** `SELECT SUM(sales_amount) OVER(PARTITION BY sale_date) FROM Sales;`
* **B.** `SELECT SUM(sales_amount) OVER(ORDER BY sale_date) FROM Sales;`
* **C.** `SELECT SUM(sales_amount) FROM Sales GROUP BY sale_date;`
* **D.** `SELECT SUM(sales_amount) OVER(ROWS BETWEEN CURRENT ROW AND UNBOUNDED FOLLOWING) FROM Sales;`

**Correct Answer:** **B**  
**Asked at:** *Goldman Sachs, Bloomberg*  
**Explanation:** Including an `ORDER BY` clause inside a `SUM(...) OVER(...)` window definition tells the engine to compute a cumulative sum (running total) from the first row up to the current row's date. Without the `ORDER BY` clause, it would calculate the grand total across all rows in the partition.

---

### Q35. Recursive CTEs
**Which clause is mandatory when writing a recursive Common Table Expression (CTE) to traverse a hierarchy?**
* **A.** `UNION ALL`
* **B.** `INTERSECT`
* **C.** `GROUP BY`
* **D.** `MERGE`

**Correct Answer:** **A**  
**Asked at:** *Microsoft, Oracle*  
**Explanation:** A recursive CTE consists of two parts: the **anchor member** (base query) and the **recursive member** (query referencing the CTE itself). These two parts **must** be combined using the `UNION ALL` operator.

---

### Q36. `NTILE()` Window Function
**What is the primary purpose of the `NTILE(4)` window function?**
* **A.** To multiply a numeric column's value by 4.
* **B.** To divide the rows in a sorted partition into 4 roughly equal groups (quartiles) and assign a group number (1 to 4) to each row.
* **C.** To return the fourth highest value in a dataset.
* **D.** To skip every 4th row in the query result.

**Correct Answer:** **B**  
**Asked at:** *Stripe, Square*  
**Explanation:** `NTILE(N)` divides the ordered rows in a partition into `N` buckets as equally as possible and assigns the bucket number (from 1 to `N`) to each row. `NTILE(4)` is commonly used to calculate quartiles, and `NTILE(100)` for percentiles.

---

### Q37. Window Frame Boundaries: `ROWS` vs. `RANGE`
**What is the structural difference between `ROWS BETWEEN` and `RANGE BETWEEN` in a window frame specification?**
* **A.** `ROWS` treats duplicate values in the `ORDER BY` column as separate rows, whereas `RANGE` treats duplicate values in the `ORDER BY` column as a single logical unit (peers).
* **B.** `RANGE` can only be used with date values, while `ROWS` only works with integer values.
* **C.** `ROWS` is processed in memory, while `RANGE` requires temp disk space.
* **D.** There is no difference; they are synonymous.

**Correct Answer:** **A**  
**Asked at:** *Snowflake, Databricks*  
**Explanation:** `ROWS` operates on physical row offsets relative to the current row (e.g., 2 rows before, 1 row after). `RANGE` operates on value offsets in the ordered column. In a window function with `ORDER BY`, if there are duplicate values in the sorting column, `RANGE` groups these peer duplicates together and processes them simultaneously, whereas `ROWS` distinguishes them individually.

---

### Q38. `PERCENT_RANK()` vs. `CUME_DIST()`
**Which window function calculates the relative rank of a row, defined as `(rank - 1) / (total_rows - 1)`?**
* **A.** `CUME_DIST()`
* **B.** `PERCENT_RANK()`
* **C.** `NTILE(100)`
* **D.** `ROW_NUMBER()`

**Correct Answer:** **B**  
**Asked at:** *Citadel, Jane Street*  
**Explanation:** `PERCENT_RANK()` calculates the relative rank on a scale from 0 to 1 using the formula `(rank - 1) / (total_rows - 1)`. `CUME_DIST()` calculates the cumulative distribution, returning the proportion of rows with values less than or equal to the current row's value (`count of rows <= current / total_rows`).

---

### Q39. Multi-Column Window Partitioning
**What is the behavior of `OVER(PARTITION BY department_id, job_role)`?**
* **A.** It groups rows by `department_id`, and then sorts them by `job_role`.
* **B.** It divides the dataset into window partitions where each partition contains rows that share both the same `department_id` and the same `job_role`.
* **C.** It throws an error because window partitions can only be defined on a single column.
* **D.** It divides rows into two completely separate output frames.

**Correct Answer:** **B**  
**Asked at:** *Tesla, SpaceX*  
**Explanation:** Just like `GROUP BY`, you can partition by multiple columns. The window functions will compute their calculations independently within each unique combination of `department_id` and `job_role`.

---

### Q40. Filtering Window Function Results
**Why can't you use a window function directly in the `WHERE` clause (e.g., `WHERE ROW_NUMBER() OVER(...) = 1`)?**
* **A.** Window functions can only return text, which cannot be filtered.
* **B.** The `WHERE` clause is executed **before** window functions are computed, so the row numbers do not exist yet when filtering occurs.
* **C.** Window functions are DDL operations.
* **D.** Filters must be written using aggregate `HAVING` syntax.

**Correct Answer:** **B**  
**Asked at:** *Apple, Intel*  
**Explanation:** In the SQL query execution order, `WHERE` is processed third, whereas window functions (which are part of the `SELECT` phase) are processed fifth. Since the window values are calculated *after* filtering, you must wrap the query in a subquery or a CTE and filter it on the outside (e.g., `SELECT * FROM (SELECT id, ROW_NUMBER() OVER(...) as rn FROM t) WHERE rn = 1`).

---

### Q41. JSON Queries in SQL
**In modern SQL databases (e.g., PostgreSQL, SQL Server), what operator/function is commonly used to extract a nested value from a JSON column?**
* **A.** `->` or `JSON_VALUE()`
* **B.** `EXTRACT_JSON`
* **C.** `::`
* **D.** `XML_PARSE`

**Correct Answer:** **A**  
**Asked at:** *Shopify, Stripe*  
**Explanation:** PostgreSQL uses operators like `->` (returns JSON object) and `->>` (returns text) to traverse JSON structures. SQL Server uses `JSON_VALUE(json_col, '$.path')` to extract scalar values.

---

### Q42. `PIVOT` and `UNPIVOT`
**What is the primary purpose of the `UNPIVOT` relational operator?**
* **A.** To combine multiple SELECT statements.
* **B.** To transform columns of a table into rows, rotating a wide table into a tall, narrow table.
* **C.** To transform rows of a table into columns, rotating a tall table into a wide table.
* **D.** To reverse the sorting order of a query.

**Correct Answer:** **B**  
**Asked at:** *Microsoft, Epic Systems*  
**Explanation:** `PIVOT` rotates rows into columns (aggregating data in the process). `UNPIVOT` performs the opposite transformation, turning column headers/values into row values (converting wide datasets into thin/tall formats).

---

### Q43. MERGE Statement Logic
**What is the primary function of the SQL `MERGE` statement?**
* **A.** To merge two databases into a single server.
* **B.** To perform insert, update, or delete operations on a target table based on the results of a join with a source table (an "UPSERT" operation).
* **C.** To combine two columns of different data types into one.
* **D.** To speed up read-only transactions.

**Correct Answer:** **B**  
**Asked at:** *IBM, Oracle*  
**Explanation:** The `MERGE` statement (often referred to as an "upsert") allows you to conditionally insert, update, or delete rows in a target table based on whether matching rows are found in a source table, executing complex updates in a single atomic database statement.

---

### Q44. Conditional Window Aggregate
**What is the behavior of: `SUM(CASE WHEN action = 'click' THEN 1 ELSE 0 END) OVER (PARTITION BY user_id)`?**
* **A.** It returns the total count of clicks for each user across all their rows in that partition.
* **B.** It calculates the percentage of clicks.
* **C.** It throws a syntax error because you cannot place `CASE WHEN` inside a window function.
* **D.** It returns a running sum of clicks sorted chronologically.

**Correct Answer:** **A**  
**Asked at:** *Airbnb, Uber*  
**Explanation:** You can place conditional expressions inside aggregate window functions. For each row in the partition, the `CASE` evaluates to 1 if `action` is a click. The `SUM(...) OVER(...)` then adds these up across the entire user partition, returning the total click count for that user on every row.

---

### Q45. Multi-Level Aggregations
**How do `ROLLUP` and `CUBE` differ when used inside a `GROUP BY` clause?**
* **A.** `ROLLUP` generates hierarchical subtotal rows (e.g., for columns A, B, C, it aggregates for (A,B,C), (A,B), (A), and grand total). `CUBE` generates subtotals for **all possible combinations** of the columns.
* **B.** `ROLLUP` only works on numeric data, whereas `CUBE` works on text.
* **C.** `CUBE` is faster than `ROLLUP` because it uses indexing.
* **D.** `ROLLUP` is a PostgreSQL-specific keyword, whereas `CUBE` is specific to Oracle.

**Correct Answer:** **A**  
**Asked at:** *Snowflake, Teradata*  
**Explanation:** `ROLLUP(A, B, C)` assumes a hierarchy: Country > State > City. It creates aggregates representing this top-down path. `CUBE(A, B, C)` generates all $2^N$ grouping combinations (e.g., (A), (B), (C), (A,B), (B,C), (A,C), (A,B,C), and the grand total), making it highly powerful for multi-dimensional data analysis but computationally expensive.

---

## Category 4: Database Design, Transactions, Tuning, and Optimization

### Q46. Clustered vs. Non-Clustered Indexes
**Which of the following statements correctly describes a key difference between a Clustered and a Non-Clustered index?**
* **A.** A table can have up to 249 clustered indexes but only 1 non-clustered index.
* **B.** A clustered index physically reorders and stores the actual data rows of the table in index order, while a non-clustered index maintains a separate structure pointing to the physical data rows.
* **C.** Non-clustered indexes are stored in the main table, whereas clustered indexes are stored in separate files.
* **D.** Reading data using a non-clustered index is always faster than using a clustered index.

**Correct Answer:** **B**  
**Asked at:** *Microsoft, Amazon*  
**Explanation:** Since a clustered index dictates the physical sorting and storage of the actual data pages on disk, **a table can have only one clustered index**. A non-clustered index is a separate structure (B-tree) containing copy columns and bookmarks/pointers (RIDs or clustered index keys) back to the actual data rows.

---

### Q47. Composite Indexes and Left-Prefix Rule
**You have a composite index defined as `idx_user_search (country, city, last_name)`. Which of the following queries will NOT be able to utilize this index efficiently?**
* **A.** `SELECT * FROM Users WHERE country = 'US' AND city = 'Seattle';`
* **B.** `SELECT * FROM Users WHERE country = 'US' AND last_name = 'Smith';`
* **C.** `SELECT * FROM Users WHERE city = 'Seattle' AND last_name = 'Smith';`
* **D.** `SELECT * FROM Users WHERE country = 'US';`

**Correct Answer:** **C**  
**Asked at:** *Google, Uber*  
**Explanation:** Composite indexes in B-tree structures rely on the **Left-Prefix Rule**. To use the index, the query's filter conditions must include the leftmost column in the index definition (`country`). Option C filters by `city` and `last_name`, skipping `country`, meaning the index cannot be traversed efficiently (resulting in an index scan or table scan instead of an index seek).

---

### Q48. Covering Indexes
**What is a "Covering Index"?**
* **A.** An index that includes all columns of a table, protecting it from data corruption.
* **B.** A non-clustered index that contains (covers) all the columns referenced in a specific query (in `SELECT`, `WHERE`, `JOIN`, and `GROUP BY` clauses), allowing the engine to return results purely from the index B-tree without reading the actual table data pages.
* **C.** An index automatically generated on primary key columns.
* **D.** A database-wide security protocol.

**Correct Answer:** **B**  
**Asked at:** *Meta, Netflix*  
**Explanation:** A covering index eliminates the expensive "Key Lookup" or "RID Lookup" phase. Because the index B-tree contains all columns requested by the query, the database engine can fulfill the entire query directly from the index structure, dramatically improving read performance.

---

### Q50. Transaction Isolation Levels
**Which isolation level provides the highest level of concurrency (allowing maximum throughput) but the lowest data consistency protections?**
* **A.** `READ UNCOMMITTED`
* **B.** `READ COMMITTED`
* **C.** `REPEATABLE READ`
* **D.** `SERIALIZABLE`

**Correct Answer:** **A**  
**Asked at:** *Stripe, Adyen*  
**Explanation:** `READ UNCOMMITTED` does not issue shared locks and does not honor exclusive locks, allowing transactions to read data that is currently being modified but has not yet been committed (leading to "dirty reads"). This minimizes locking overhead and maximizes concurrency, but carries significant risk of reading invalid or temporary data.

---

### Q51. Transaction Anomalies
**What is a "Phantom Read"?**
* **A.** When a transaction reads a row that was updated by another transaction but not yet committed.
* **B.** When a transaction reads a row, and a concurrent transaction updates that row, so a subsequent read by the first transaction returns different values for the same row.
* **C.** When a transaction executes a query to retrieve a set of rows satisfying a condition, and a concurrent transaction inserts or deletes rows matching that condition, causing the first transaction to get a different set of rows in a subsequent read.
* **D.** When a query fails to return any results due to database locking.

**Correct Answer:** **C**  
**Asked at:** *PayPal, Visa*  
**Explanation:** 
- **Dirty Read:** Reading uncommitted changes.
- **Non-Repeatable Read:** A single row's *values* change between reads because of a concurrent update.
- **Phantom Read:** The *number of rows* matching a search condition changes (new "phantom" rows appear or disappear) because of concurrent inserts or deletes.

---

### Q52. Locking Mechanisms
**What is the main difference between Optimistic and Pessimistic locking?**
* **A.** Optimistic locking relies on database-level locks, whereas pessimistic locking uses system memory.
* **B.** Optimistic locking assumes conflicts are rare and verifies if data has changed (usually via a version number or timestamp) only at commit time. Pessimistic locking assumes conflicts are common and places locks on records as soon as they are read to prevent others from modifying them.
* **C.** Optimistic locking can only be implemented in Postgres, and Pessimistic in SQL Server.
* **D.** Optimistic locking blocks all readers, while pessimistic locking allows concurrent writing.

**Correct Answer:** **B**  
**Asked at:** *Salesforce, SAP*  
**Explanation:** Pessimistic locking locks the records immediately (e.g., using `SELECT ... FOR UPDATE`), which prevents high-frequency conflicts but can cause severe resource blocking. Optimistic locking does not lock rows on read; instead, it checks if a version column has changed before committing the write. If it has, the transaction fails and is retried.

---

### Q53. Deadlocks
**What is a "Deadlock" in a database?**
* **A.** When a server's hard drive crashes, causing all transactions to stop.
* **B.** A situation where two or more transactions are unable to proceed because each holds a lock on a resource that the other transaction is trying to acquire, creating a circular block.
* **C.** When a query takes more than 10 minutes to execute.
* **D.** A security lock applied when unauthorized access is detected.

**Correct Answer:** **B**  
**Asked at:** *Amazon, Microsoft*  
**Explanation:** A deadlock is a classic circular dependency (Transaction 1 holds Lock A, wants Lock B; Transaction 2 holds Lock B, wants Lock A). The database engine's **Deadlock Detector** regularly scans for circular blocks, chooses one transaction as the "deadlock victim", terminates and rolls it back, allowing the other transaction to successfully proceed.

---

### Q54. Query Optimization
**When analyzing a query execution plan, what does a "Table Scan" or "Clustered Index Scan" typically indicate?**
* **A.** The database successfully utilized a highly specific index to locate target rows.
* **B.** The engine had to physically read every single row in the table/clustered index because there was no suitable index (or the table was extremely small, making a scan cheaper than an index lookup).
* **C.** The database ran out of memory during query execution.
* **D.** The query contains a syntax error.

**Correct Answer:** **B**  
**Asked at:** *Databricks, Snowflake*  
**Explanation:** A **Scan** operator means the engine evaluated all pages/rows. A **Seek** operator means the engine used a B-tree index to jump directly to the matched rows. For large tables, a Scan is highly inefficient and suggests that adding an index or adjusting filtering conditions is needed.

---

### Q55. Index Fragmentation
**What causes B-Tree Index Fragmentation?**
* **A.** High volumes of read-only queries.
* **B.** Frequent `INSERT`, `UPDATE`, and `DELETE` operations causing data pages to split, leaving pages partially empty and out of physical order.
* **C.** Changing the database isolation level to Serializable.
* **D.** Running standard `SELECT COUNT(*)` queries.

**Correct Answer:** **B**  
**Asked at:** *Epic Systems, Cerner*  
**Explanation:** When rows are inserted or updated, index pages can become full. If a new row must be inserted into a full index page, a **Page Split** occurs. Over time, frequent page splits result in physical fragmentation (logical order does not match physical order) and internal fragmentation (pages are mostly empty), requiring index reorganization or rebuilding.

---

### Q56. Views vs. Materialized Views
**What is the physical storage difference between a standard View and a Materialized View?**
* **A.** A standard view stores the query results on disk, while a materialized view is computed on the fly.
* **B.** A standard view is just a saved query definition that runs on the fly when referenced. A materialized view physically computes and stores the query's result set on disk, requiring manual or automatic refreshing when the underlying data changes.
* **C.** Materialized views can only be created on temporary tables.
* **D.** There is no difference; the terms are interchangeable.

**Correct Answer:** **B**  
**Asked at:** *Oracle, PostgreSQL*  
**Explanation:** A standard view is a virtual table containing no physical data; referencing it executes its query definition. A materialized view pre-calculates and persists the results. This significantly speeds up query times for complex calculations at the cost of storage space and the need to refresh the materialized data when base tables update.

---

### Q57. Stored Procedures vs. UDFs
**What is a key difference between Stored Procedures and User-Defined Functions (UDFs) in relational databases?**
* **A.** Stored procedures can perform transaction control (COMMIT/ROLLBACK) and DML writes, whereas UDFs are typically designed to compute a value, cannot control transactions, and are generally restricted from modifying database state.
* **B.** Functions can return multiple result sets, but stored procedures can only return scalar integers.
* **C.** Stored procedures are executed inside queries (e.g., `SELECT * FROM ProcedureName`), while UDFs can only be run via command line.
* **D.** Stored procedures are compiled, whereas UDFs are interpreted on every execution.

**Correct Answer:** **A**  
**Asked at:** *HP, Dell*  
**Explanation:** Stored procedures are designed for procedural execution of business logic and can perform transaction management and table updates. User-Defined Functions (UDFs) are mathematical in nature (designed to return a value/table) and must not modify database state, allowing them to be safely embedded directly inside standard SQL queries (e.g., `SELECT dbo.CalculateTax(salary) FROM Employees`).

---

### Q58. Database Normalization
**A table is in Second Normal Form (2NF) if it is in First Normal Form (1NF) and which of the following conditions is met?**
* **A.** There are no transitive dependencies.
* **B.** Every non-prime attribute is fully functionally dependent on the primary key, meaning there are no partial dependencies (where a column depends on only part of a composite primary key).
* **C.** All columns contain atomic, non-repeating values.
* **D.** The table has a foreign key pointing to a lookup table.

**Correct Answer:** **B**  
**Asked at:** *Cisco, Juniper*  
**Explanation:** 
- **1NF:** Atomic values, no repeating groups.
- **2NF:** In 1NF and **no partial dependencies** (every non-key column must depend on the *entire* primary key). This is only relevant for composite primary keys.
- **3NF:** In 2NF and **no transitive dependencies** (non-key columns must not depend on other non-key columns).

---

### Q59. Table Partitioning
**What is the primary benefit of table partitioning in very large databases (VLDBs)?**
* **A.** To compress the data so it fits in CPU caches.
* **B.** To physically split a huge table into smaller, more manageable pieces (partitions) based on a key (e.g., range of years), enabling "Partition Pruning" where the query engine skips scanning partitions that do not contain the target data.
* **C.** To automatically normalize the database schema.
* **D.** To prevent the use of indexes.

**Correct Answer:** **B**  
**Asked at:** *Yahoo, eBay*  
**Explanation:** Table partitioning divides a massive table into smaller physical units based on a partition column (e.g., `OrderDate`). When a query filters by this column (e.g., `WHERE OrderDate >= '2026-01-01'`), the database engine uses **Partition Pruning** to read *only* the matching partition, completely ignoring partitions containing older years. This vastly increases performance and simplifies index maintenance.

---

### Q60. The N+1 Query Problem
**What is the "N+1 Query Problem" in database applications, and how is it resolved in raw SQL?**
* **A.** It occurs when a query has $N$ tables joined, requiring $N+1$ indexes to resolve.
* **B.** It occurs when an application executes one query to fetch $N$ parent records, and then executes $N$ separate queries to fetch children/related records for each parent. It is resolved in SQL by using a single query with an `INNER JOIN` or `LEFT JOIN`.
* **C.** It refers to dividing a number by zero in an aggregate loop.
* **D.** It is an index seek failure that is fixed by rebuilding the index.

**Correct Answer:** **B**  
**Asked at:** *GitHub, GitLab*  
**Explanation:** In ORMs (like Hibernate, ActiveRecord, or Prisma), fetching a list of parent rows (e.g., `Users`) and then looping over them to fetch their children (e.g., `Posts`) results in 1 initial query + $N$ additional queries, generating huge database overhead. The solution is to eagerly load the relationship using a single consolidated SQL query with a `JOIN` (e.g., `SELECT * FROM Users JOIN Posts ON Users.id = Posts.user_id`).
