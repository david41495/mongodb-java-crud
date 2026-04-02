# MongoDB Java CRUD Application

A simple Java application demonstrating CRUD (Create, Read, Update, Delete) operations using MongoDB.

## Overview

This project connects to a local MongoDB instance and performs various database operations on a collection. It simulates a basic blog system where posts are created, retrieved, updated, and deleted.

## Tech Stack

- Java
- MongoDB
- MongoDB Java Driver
- Maven

## Features

- Insert documents into MongoDB
- Retrieve single and multiple documents
- Update existing documents
- Delete documents
- Work with nested objects and arrays

## Project Structure

Each package demonstrates a specific operation:

- `01_insert_one` → Insert a single document
- `02_find_one` → Retrieve a single document
- `03_find_many` → Retrieve multiple documents
- `04_insert_many` → Insert multiple documents
- `05_update_one` → Update a document
- `06_update_many` → Update multiple documents

## Setup Instructions

1. Install MongoDB locally  
2. Start MongoDB server:
   ```bash
   mongod
