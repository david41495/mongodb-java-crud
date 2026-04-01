package com.simplilearn.mongodb._01_insert_one;

import java.util.Arrays;
import java.util.Date;

import org.bson.Document;
import org.bson.types.ObjectId;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.InsertOneResult;

public class InsertOne {

	public static void main(String[] args) {
		
		String uri = "mongodb://localhost:27017";
		
		try( MongoClient client = MongoClients.create(uri)){ // Open a connection to MongoDB server
			
			MongoDatabase database = client.getDatabase("blog"); // Open the database
			
			MongoCollection<Document> collection = database.getCollection("post"); // Open the collection (table)
			
			
			InsertOneResult result = collection.insertOne(new Document().append("title", "My First Post 5")
				.append("content", "This is the content of my first post.")
				.append("author", new Document()
						.append("name", "John Doe")
						.append("email", "john@example.com")
						.append("age", 30)
					)
				.append("tags", Arrays.asList("mongodb", "java", "tutorial"))
				.append("likes", 10)
				.append("category", "Technology")
				.append("date", new Date()));
			
			
			System.out.println("Success!, Document Id: " + result.getInsertedId());
		}
	}

}
