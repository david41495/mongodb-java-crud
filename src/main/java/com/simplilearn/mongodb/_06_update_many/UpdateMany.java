package com.simplilearn.mongodb._06_update_many;

import java.util.Arrays;

import org.bson.Document;
import org.bson.conversions.Bson;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.UpdateOptions;
import com.mongodb.client.model.Updates;
import com.mongodb.client.result.UpdateResult;

public class UpdateMany {

	public static void main(String[] args) {
		
String uri = "mongodb://localhost:27017";
		
		try (MongoClient client = MongoClients.create(uri)){
			
			MongoDatabase database = client.getDatabase("blog");
			
			MongoCollection<Document> collection = database.getCollection("post");
			
			
			// Match Many: post in Technology or Health(category) with likes less than 10.
			
			Bson filter = Filters.and(
				Filters.in("category", "Technology", "Health"),
				Filters.lte("likes", 10)
			);
				
			Bson update = Updates.combine(
					Updates.set("status", "reviewed"),
					Updates.inc("likes", 2),
					Updates.addEachToSet("tags", Arrays.asList("update", "review")),
					Updates.currentTimestamp("date")
			);
			
			// If you want to create the document if no match is found,
			// you can use upsert option, set it to "true"
			
			UpdateOptions options = new UpdateOptions()
					.upsert(true)
					.bypassDocumentValidation(false);
			
			UpdateResult result = collection.updateMany(filter, update, options);
			
			
			System.out.println("Matched Document Count: " + result.getMatchedCount());
			System.out.println("Modified Document Count: " + result.getModifiedCount());
			System.out.println("Upserted Id: " + result.getUpsertedId());
		}

	}

}
