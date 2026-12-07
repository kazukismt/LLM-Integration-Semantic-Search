# LLM Integration & Semantic Search

A Java-based AI application demonstrating large language model
integration, multimodal AI services, text embeddings, and
vector-based semantic search using Spring AI and Qdrant.

## Overview

This project was developed as part of the graduate-level
AI Agent Infrastructure course (CSYE 7374) at Northeastern
University.

The project consists of two independent Maven applications:

- Spring AI Model Integration
- Qdrant Semantic Search

## Features

### Spring AI Model Integration

- Interactive command-line interface
- LLM-based chat
- Text embedding generation
- Document embedding
- AI image generation
- Content moderation
- Text-to-speech synthesis

### Qdrant Semantic Search

- eBook loading and text preprocessing
- Text chunking with overlapping windows
- OpenAI embedding generation
- Batch vector ingestion
- Vector storage using Qdrant
- Top-5 semantic similarity search
- Similarity scores and document metadata
- Duplicate ingestion prevention for populated collections

## Tech Stack

- Java 21
- Spring Boot 3.4.2
- Spring AI 1.0.9
- OpenAI API
- Qdrant
- Maven
- Docker (for local Qdrant deployment)

## Architecture
```mermaid
flowchart TD
    A[User Input] --> B[Spring AI Integration]
    A --> C[Semantic Search]

    B --> D[AI Model Interfaces]
    D --> E[OpenAI API]
    E --> F[Model Response]

    G[eBook] --> H[Text Preprocessing]
    H --> I[Text Chunking]
    I --> J[OpenAI Embeddings]
    J --> K[Qdrant Vector Database]

    C --> L[Query Embedding]
    L --> K
    K --> M[Top-5 Similarity Search]
    M --> N[Ranked Results]
```


### AI Model Integration

User Input
    -> Spring AI Model Interface
    -> OpenAI API
    -> Model Response

### Semantic Search

eBook
    -> Text Preprocessing
    -> Text Chunking
    -> OpenAI Embeddings
    -> Qdrant Vector Database
    -> Similarity Search
    -> Ranked Results

## Semantic Search Configuration

| Parameter | Value |
|---|---|
| Embedding Model | text-embedding-3-small |
| Chunk Size | 1,000 characters |
| Chunk Overlap | 100 characters |
| Batch Size | 20 documents |
| Top-K Results | 5 |
| Qdrant gRPC Port | 6334 |
| Collection Name | book1 |

The included experiment processed 354 text chunks from
a Project Gutenberg eBook, "Voyages and travels of Marco Polo".

## Project Structure

    LLM-Integration-Semantic-Search/
    ├── Part3-SpringAI/
    │   ├── src/
    │   └── pom.xml
    ├── Part4-Qdrant/
    │   ├── books/
    │   ├── src/
    │   └── pom.xml
    ├── screenshots/
    ├── .gitignore
    └── README.md

## Prerequisites

- JDK 21
- Maven
- Docker
- OpenAI API Key

## Getting Started

Clone the repository:

    git clone https://github.com/kazukismt/LLM-Integration-Semantic-Search.git
    cd LLM-Integration-Semantic-Search

Set your OpenAI API key in PowerShell:

    $env:OPENAI_API_KEY = "YOUR_API_KEY"

### Run Spring AI Model Integration

    cd Part3-SpringAI
    mvn clean compile
    mvn spring-boot:run

Select an AI model from the interactive menu.

### Run Qdrant Semantic Search

Start a local Qdrant instance:

    docker run -d --name qdrant -p 6333:6333 -p 6334:6334 qdrant/qdrant

From the repository root:

    cd Part4-Qdrant
    mvn clean compile
    mvn spring-boot:run

Enter a natural language query, such as:

    Marco Polo's journey to China

The application returns the five most relevant text chunks
with their similarity scores.

Enter `exit` to terminate the application.

## Security

API credentials are loaded through environment variables.
No API keys should be committed to the repository.

## Future Improvements

- Retrieval-Augmented Generation (RAG)
- REST API integration
- Web-based user interface
- Support for multiple document formats
- Automated retrieval evaluation
- Persistent vector storage configuration

## Author

Rui Tao

MS in Software Engineering Systems

Northeastern University

GitHub: https://github.com/kazukismt
