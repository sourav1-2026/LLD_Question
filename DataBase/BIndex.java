package LLD_question.DataBase;

public class BIndex {
}


//B-Tree indexes work when the database can predict the starting point of the values in the index.
//Indexes are sorted structures → so searching is fast only when the left side (prefix) is known.
//
//        ✔ Works with:
//        1. Exact match
//WHERE name = 'Ritu'
//WHERE id = 101
//
//
//Index can directly jump to the exact value.
//
//        2. Prefix-based LIKE
//WHERE name LIKE 'Sam%'
//
//
//Why it works?
//        ✓ The prefix ‘Sam’ is known → database jumps to index section where values start with “Sam”.
//
//        3. Range queries
//WHERE age BETWEEN 20 AND 30
//WHERE created_at >= '2024-01-01'
//
//
//Indexes are sorted → so DB quickly finds the starting point and scans forward.
//
//        4. Sorting & ORDER BY
//ORDER BY price
//
//
//If the column is indexed, DB avoids full sort.
//
//        5. Joins on indexed columns
//SELECT * FROM orders
//JOIN users ON orders.user_id = users.id;
//
//
//Indexes speed up join matching.
//
//6. UNIQUE constraints
//
//B-tree index is used automatically for:
//
//PRIMARY KEY
//
//UNIQUE KEY
//
//❌ When B-Tree Indexes DO NOT WORK
//
//Indexes fail when the DB cannot guess the prefix or when the condition must scan every row anyway.
//
//        1. LIKE with leading wildcard (most common mistake)
//WHERE name LIKE '%phone'
//WHERE description LIKE '%cover%'
//
//
//Reason:
//        ❌ Prefix not known
//❌ Index cannot be used
//❌ Full table scan required
//SQL must check every row.
//
//2. Functions applied on indexed columns
//
//If you wrap the index column inside a function, index breaks:
//
//WHERE LOWER(name) = 'rohit'
//WHERE DATE(created_at) = '2024-01-01'
//WHERE SUBSTRING(name, 2) = 'abc'
//
//
//Because DB sees:
//
//function(index_column)
//
//
//❌ Can't use B-Tree
//        ❌ Full scan
//
//3. Arithmetic on indexed columns
//WHERE price + 10 = 100
//
//
//Same issue as above.
//
//        4. Searching inside text (not prefix, but substring)
//WHERE notes LIKE '%pain%'
//WHERE address LIKE '%street%'
//
//
//String contains… ❌ index cannot work.
//
//This is why Elasticsearch exists.
//
//5. OR conditions (sometimes)
//WHERE age = 25 OR name LIKE '%ro%'
//
//
//If one condition is non-indexable → DB may choose full scan.
//
//6. Very low-cardinality columns
//
//Example: gender, status, boolean fields
//
//Even if indexed:
//
//WHERE gender = 'M'
//
//
//Index is useless because:
//
//Almost 50% rows match
//
//Scanning index + table is slower than a full scan