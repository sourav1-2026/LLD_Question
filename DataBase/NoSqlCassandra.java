package LLD_question.DataBase;

public class NoSqlCassandra {
}


// That's an excellent next step! While Graph Databases excel at relationship traversal,
// Wide-Column and Key-Value stores like Apache Cassandra and Amazon DynamoDB excel at massive scale,
// high throughput, and low-latency lookups—making them perfect for storing and serving pre-computed
// recommendations.The fundamental architectural difference is that these databases are Query-Driven,
// not Relationship-Driven.📂 Architecture of Cassandra/DynamoDB (Key-Value/Wide-Column)
// These systems are highly distributed, peer-to-peer (Cassandra), or serverless (DynamoDB) databases designed
// to scale horizontally by partitioning data across many nodes. The core principle is denormalization and optimizing for a single,
// fast lookup based on a unique key.1. The Core Data Model: Key-Value StructureIn its simplest form, every record is a Key-Value pair.Key:
// The identifier used to locate the data (e.g., User_ID).Value: The data itself (which can be a complex document, a list, or many columns).
// ComponentCassandra/DynamoDB RoleRecommendation System ExamplePartition KeyDetermines the physical location (node/partition) of the data.
// Must be chosen carefully for even distribution.User_IDSort/Clustering KeyDefines the ordering of items within a single partition.Timestamp,
// Item_ID, or RankValue (Data)The data blob or the set of columns associated with the key.The list of Recommended_Items2. Data Modeling for
// Recommendations: The Query-Driven Approach 💡Unlike the Graph DB where you model entities and relationships, in Cassandra/DynamoDB, you model
// the query you want to answer. Since you cannot perform joins efficiently, all data needed for a query must be grouped under a single key.
//This leads to denormalization (duplicating data).A. Serving Pre-Computed Recommendations (The Fastest Query)This is the most critical use case
// for low-latency serving. The recommendation engine runs its complex algorithms (often offline), generates a final list, and stores it here.Query:
// "Give me the pre-computed recommendations for User X."Table Design: Recommended_Items_By_UserPartition Key (Key): user_idValue: A JSON document or
// list of item IDs, scores, and titles.user_id (Partition Key)recommended_list (Value)User:456[{"item_id": 101,
// "rank": 1}, {"item_id": 210, "rank": 2}, ...]When a user logs in, the service uses the User_ID to perform a single-partition lookup,
// which is extremely fast (often sub-10ms) and scales linearly with the number of nodes.B. Storing Massive User Interaction History (Wide-Column Pattern)
// Netflix uses Cassandra to store viewing history. This uses the partition key + clustering key design, essentially creating a "wide row" of related data.Query: "Give me the last 100 movies watched by User Y."Table Design: Viewing_History_By_UserPartition Key: user_idClustering Key (Sort Key): timestamp (DESC)Value (Columns): item_id, duration_watched, device_type.user_id (Partition Key)timestamp (Sort Key)item_idduration_watchedUser:7892025-11-20T14:30ZMovie:998120User:7892025-11-18T21:05ZMovie:44145 (partial)This structure ensures all of a single user's viewing data is stored on one or a few partitions and is already sorted by time, making the query very efficient.🚀 Architectural Advantages in a Large-Scale System1. Massive Horizontal ScalabilityPartitioning: Data is automatically hashed across the cluster using the Partition Key. This allows you to scale by simply adding more commodity servers (nodes) to the cluster.Fault Tolerance: Data is replicated across multiple nodes (usually 3 replicas). If a node fails, the service remains available (High Availability).2. High Write ThroughputCassandra and DynamoDB are optimized for writes, which is crucial for capturing billions of user events (clicks, views, hovers) in real-time. Netflix's viewing history data, for example, is heavily write-intensive.3. Predictable Low Latency (Single-Digit Milliseconds)By accessing data via the primary key, the system can go directly to the correct partition, avoiding complex joins or large graph traversals in the critical online serving path. This predictability is why they are perfect for the last step of the recommendation process: Online Serving.