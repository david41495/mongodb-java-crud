package com.simplilearn.mongodb._05_update_one;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.UpdateOptions;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;

public class UpdateOne {

	public static void main(String[] args) {
		
		String uri = "mongodb://localhost:27017";
		
		try (MongoClient client = MongoClients.create(uri)){
			
			MongoDatabase database = client.getDatabase("blog");
			
			MongoCollection<Document> collection = database.getCollection("post");
			
			Document query = new Document().append("title", "Post Title 6");
			
			Bson update = Updates.combine(Updates.set("category", "Hello"),
										Updates.addToSet("tags", "newtag"),
										Updates.inc("likes", 5),
										Updates.currentTimestamp("date"));
			
			UpdateOptions options = new UpdateOptions().upsert(true);
			
			UpdateResult result = collection.updateOne(query, update, options);
		
			System.out.println("Matched Document Count: " + result.getMatchedCount());
			System.out.println("Modified Document Count: " + result.getModifiedCount());
			System.out.println("UpsertedId: " + result.getUpsertedId());
		
		}
	
	}

}
