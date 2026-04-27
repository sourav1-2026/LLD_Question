package LLD_question.E_Commerce;

//https://www.youtube.com/watch?v=lm0rC-ohbCU&list=PLiYeo4BkK8jGTHoLKFVw2DuGeINlytv-0

public class Notes {

//    funtional requirements:
//    1) Seller can list products
//    2) Buyer can search products
//    3) View Item Details
//    4) Add to cart
//    5) Checkout/place order(Inventory management, payment integration, order confirmation)
//    6) View Order History
//    7) User Management (Registration, Login, Profile Management)
//    8) Reviews and Ratings

//    Non functional requirements:
//    1) low latency for search and browsing
//    2) high availability for search
    // 3) High consistency for inventory management
    // 4) Eventually consistent for item onBoarding search


//    Entities that can be identified:
//    1) User (Buyer, Seller)
//    2) Product
//    3) Order
//    4) Cart
//    5) Payment
//    6) Review


//    API Design:
//    1)Post call --->AddProduct( send as payload sellerId, productDetails) : return productId

//    Knowledge about search an item:
    /*
     * Pagination Comparison: Cursor vs. Page-Based
     * ------------------------------------------------------------------------------------------------------------------------------------
     * Feature         | Cursor Pagination (e.g., &after=token)                         | Page-Based Pagination (e.g., &page=2)
     * ------------------------------------------------------------------------------------------------------------------------------------
     * Performance     | Very High. Consistent query time, jumps directly to cursor point. | Degrades. Slower as page number increases (must scan and skip prior records)---> Due to high offset
     * ------------------------------------------------------------------------------------------------------------------------------------
     * Consistency     | High. Prevents gaps or duplicates when new data is inserted.       | Low. New records inserted can shift results, causing gaps or duplicates.
     * ------------------------------------------------------------------------------------------------------------------------------------
     * User Experience | Ideal for Infinite Scroll and sequential "Load More."            | Ideal for traditional "Go to page 5" navigation with page numbers.
     * ------------------------------------------------------------------------------------------------------------------------------------
     */

//    2)  Serach endpoint-->/items?item={}&cursor={}&size={}----> return List<Product>, nextCursor

//    “This endpoint supports search and cursor-based pagination.
//    item specifies the search keyword.
//    cursor helps fetch the next batch of results efficiently without expensive OFFSET queries.
//    size controls how many items are returned per call.
//    This design is scalable, avoids shifted results, and is used by large systems like Amazon.

//    3) Add item to cart --> /cart/add (POST) payload: userId, productId, quantity ---> return cartId
//    4) Checkout --> /order/checkout (POST) payload: userId, cartId, paymentDetails ---> return orderId, orderStatus

//    Scale:
//    ------------

//    Daily Active Users: 50 million to 200 million Requests per Second: 100,000 to 500,000 during peak hours
//    product Catalog Size: 100 million + SKU across categories
//    odere Volumne/day 5M orders/day
//    concurrent session--> 1M active session during majoe events
//    data Stored: petaBytes of data including user profiles, product info, order history, reviews

//    Since the data is huge and system is large so we are following the Microservice architecture





//    For a User Service in an e-commerce microservice architecture, I would choose a strongly consistent relational database like MySQL or PostgreSQL.
//    User data such as email, password, phone, address, and roles needs
//    strict accuracy, unique constraints, and ACID transactions.
//    These operations must be transactionally safe, meaning either all updates succeed or none do. Strong consistency is crucial because user updates—like changing an address or password—must
//    be instantly visible across services.
//    Otherwise, with an eventually consistent NoSQL system, different components might read stale data, which can lead to issues
//    like wrong deliveries or security risks. Since user identity and authentication form the backbone of the platform, a relational database that guarantees
//    immediate consistency and data correctness is the most reliable and industry-standard choice for the UserDB.


//    Each of the service has it's own cached so the request can be served from the cache itself.


//    ----------------------------------------------------------------------------
//    recommended Service
//

}
