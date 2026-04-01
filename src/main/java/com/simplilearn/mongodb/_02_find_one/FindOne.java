package com.simplilearn.mongodb._02_find_one;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Filters.gt;

public class FindOne {

	public static void main(String[] args) {
		
		String uri = "mongodb://localhost:27017";
		
		try (MongoClient client = MongoClients.create(uri)){
			
			MongoDatabase database = client.getDatabase("blog"); //open the database
			
			MongoCollection<Document> collection = database.getCollection("post");
			
			Document doc = collection.find(eq("title", "My First Post 3")).first();
			
			if (doc != null) {
				System.out.println("Found Document: " + doc.toJson()); //Print the found document
			}
			else {
				System.out.println("No document found with the specidfied title."); // Print a message if no document is found
			}
			
			ObjectId id = new ObjectId("68a4e7895c64c81b2fec1a9a");
			
			Document docById = collection.find(eq("_id", id)).first();
			
			if (docById != null) {
				System.out.println("Found Document: " + docById.toJson()); //Print the found document
			}
			else {
				System.out.println("No document found with the specidfied title."); // Print a message if no document is found
				}
			
			Document docByAuthor = collection.find(eq("author.name", "John Doe")).first();
			
			if (docByAuthor != null) {
				System.out.println("Found Document by Author: " + docByAuthor.toJson()); //Print the found document
			}
			else {
				System.out.println("No document found with the specidfied author name."); // Print a message if no document is found
			}	
			
			Document docByLike = collection.find(gt("likes", 10)).first(); // find the first document with 10 likes or more
			
			if (docByLike != null) {
				System.out.println("Found Document by Likes: " + docByLike.toJson()); //Print the found document
			}
			else {
				System.out.println("No document found with likes greater than 10."); // Print a message if no document is found
			}	
		}

	}

}
