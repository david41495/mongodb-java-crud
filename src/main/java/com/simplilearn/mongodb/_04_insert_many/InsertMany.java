package com.simplilearn.mongodb._04_insert_many;

import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.bson.Document;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.InsertManyResult;

public class InsertMany {

	public static void main(String[] args) {

		String uri = "mongodb://localhost:27017";
		
		try (MongoClient client = MongoClients.create(uri)){
			
			MongoDatabase database = client.getDatabase("blog");
			
			MongoCollection<Document> collection = database.getCollection("post");
			
			List<Document> post = Arrays.asList(new Document().append("title", "Post Title 6")
														.append("Hello", "Hello, Body of Post 6")
														.append("content", "This is the content of my first post.")
														.append("category", "Health")
														.append("likes", 13)
														.append("tags", Arrays.asList("mongodb", "java", "tutorial"))
														.append("date", new Date()),
												new Document().append("title", "Post Title 7")	
														.append("Hello", "Hello, Body of Post 7")
														.append("content", "This is the content of my second post.")
														.append("category", "Technology")
														.append("likes", 15)
														.append("tags", Arrays.asList("mongodb", "java", "tutorial"))
														.append("date", new Date()),
												new Document().append("title", "Post Title 8")
														.append("Hello", "Hello, Body of Post 8")
														.append("content", "This is the content of my third post.")
														.append("category", "Lifestyle")
														.append("likes", 20)
														.append("tags", Arrays.asList("mongodb", "java", "tutorial"))
														.append("date", new Date()));
			
			InsertManyResult result = collection.insertMany(post); // Insert multiple documents into the collection
			
			System.out.println("Success! Document Ids: " + result.getInsertedIds()); // Print the inserted document Ids	
			
															}

	}

}
