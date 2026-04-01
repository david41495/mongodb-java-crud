package com.simplilearn.mongodb._03_find_many;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import com.mongodb.client.MongoDatabase;

//import static com.mongodb.client.model.Filters.gt;
import static com.mongodb.client.model.Filters.gte;
import static com.mongodb.client.model.Filters.exists;

public class FindMany {

	public static void main(String[] args) {
		
		String uri = "mongodb://localhost:27017";
		
		try (MongoClient client = MongoClients.create(uri)){
			
			MongoDatabase database = client.getDatabase("blog");
			
			MongoCollection<Document> collection = database.getCollection("post"); // Open the collection (table)
			
			
			try(MongoCursor<Document> cursor = collection.find().iterator()) { //Find all documents in the collection
				
				while (cursor.hasNext()) { // Iterate through the cursor
					
					Document doc = cursor.next();
					System.out.println("Found Document: " + doc.toJson());
				}
				
			}
			
			try(MongoCursor<Document> cursor = collection.find(gte("likes", 15)).iterator()) { //Find all documents in the collection
				
				while (cursor.hasNext()) { // Iterate through the cursor
					
					Document doc = cursor.next();
					System.out.println("Found Document: " + doc.toJson());
				}
				
			}
			
			try(MongoCursor<Document> cursor = collection.find(exists("Hello")).iterator()) { //Find all documents in the collection
				
				while (cursor.hasNext()) { // Iterate through the cursor
					
					Document doc = cursor.next();
					System.out.println("Found Document: " + doc.toJson());
				}
				
			}
		}

	}

}
