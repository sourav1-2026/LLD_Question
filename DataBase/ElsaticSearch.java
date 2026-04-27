package LLD_question.DataBase;

public class ElsaticSearch {
}


//Inveerted index data structure makes text search very efficient.
//Elasticsearch is distributed by design, allowing it to scale horizontally by adding more nodes to the cluster.
//It provides near real-time search capabilities, making it suitable for applications requiring fast search responses.
// A typical DataBase would need LIKE queries for text search, which are slow and inefficient for large datasets.
// Support fuzzy matching, relevance scoring, and complex querying capabilities out of the box.
// New Data becomes searchable within seconds, making it ideal for applications with rapidly changing data.



//-------------------------------------------------

//How Elasticsearch Supports Fuzzy Matching
//Fuzzy matching = finding results even when the search term has typos, spelling mistakes, or close variations.
//
//How ES does it internally
//
//Elasticsearch uses:
//
//a) Levenshtein Automaton
//
//A data structure that computes “edit distance” extremely fast.
//
//Edit distance = how many changes (insert, delete, replace) are required.
//
//Example:
//
//Searching “iphon”
//
//        “iphone” → edit distance 1 → match
//
//“aphone” → edit distance 2 → match
//
//“samsung” → edit distance 5 → reject
//
//This is done in milliseconds, even for millions of records.
//
//        b) Tokenization
//
//Text is broken into tokens:
//
//iphone 13 pro max case
//        → ["iphone", "13", "pro", "max", "case"]
//
//
//So fuzzy search runs on tokens, not entire text.

//Example ES fuzzy search query:
//        {
//        "query": {
//        "match": {
//        "name": {
//        "query": "iphon",
//        "fuzziness": "AUTO"
//        }
//        }
//        }
//        }
//
//        ✅ 2. How Elasticsearch Supports Relevance Scoring
//
//        Unlike SQL, Elasticsearch doesn’t return “matching rows”.
//It returns ranked results, based on how relevant they are.
//
//Elasticsearch uses:
//a) BM25 (Best Matching 25) algorithm
//
//This is like Google’s search scoring.
//
//BM25 score considers:
//
//Term Frequency (TF) → how many times a word appears
//
//Inverse Document Frequency (IDF) → how rare the word is
//
//Field length → shorter text = more relevant
//
//Matching multiple tokens
//
//Example:
//Searching: "iphone 13 case"
//
//Two products:
//
//Product	Text	Score
//A	iphone 13 silicone case	9.7
//B	case for phones	2.3
//
//Elasticsearch returns A before B.
//
//Example query:
//        {
//        "query": {
//        "multi_match": {
//        "query": "iphone 13 case",
//        "fields": ["name^3", "description"]
//        }
//        }
//        }
//
//
//The ^3 boosts the name field.
//
//        ✅ 3. How Elasticsearch Supports Complex Querying
//
//Elasticsearch has a rich DSL (Domain Specific Language) that allows nested, combined, and advanced queries.
//
//Examples of complex things ES can do easily:
//
//        ✔ 3.1 Boolean queries (AND, OR, NOT)
//{
//    "query": {
//    "bool": {
//        "must": [
//        { "match": { "brand": "apple" }},
//        { "range": { "price": { "gte": 1000 }}}
//      ],
//        "must_not": [
//        { "match": { "color": "pink" }}
//      ]
//    }
//}
//}
//
//✔ 3.2 Nested document queries
//
//SQL struggles with nested JSON.
//Elastic handles it with nested queries.
//
//        ✔ 3.3 Geo-spatial queries
//
//Find nearby restaurants, hotels, delivery:
//
//        {
//        "query": {
//        "geo_distance": {
//        "distance": "5km",
//        "location": { "lat": 22.57, "lon": 88.36 }
//        }
//        }
//        }
//
//        ✔ 3.4 Autocomplete & search-as-you-type
//
//Using edge-ngrams:
//
//iphone → i, ip, iph, ipho, iphon, iphone
//
//
//Gives instant suggestions.
//
//✔ 3.5 Aggregations (like SQL GROUP BY, but more powerful)
//{
//    "aggs": {
//    "price_range": {
//        "histogram": {
//            "field": "price",
//                    "interval": 1000
//        }
//    }
//}
//}
//
//⚡ Summary — Interview Ready
//Feature	How Elasticsearch Supports It
//Fuzzy Matching	Levenshtein automaton + fuzzy TF-IDF token search
//Relevance Scoring	BM25 scoring algorithm, field boosting, token matching
//Complex Queries	Powerful Query DSL (bool, nested, geo, aggregations, n-grams)
//High-speed Search	Inverted index → O(logN) lookup instead of full scan