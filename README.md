# RepoChat

**An AI-powered GitHub repository assistant built with Java and Spring Boot.**

RepoChat is a backend application that enables developers to interact with their GitHub repositories using Retrieval-Augmented Generation (RAG).

It integrates GitHub OAuth for authentication, synchronizes repository data, indexes source code, and uses vector embeddings to retrieve relevant code context for AI-powered conversations.

By combining Spring Boot, Spring AI, Google Gemini, and PostgreSQL with PGVector, RepoChat provides the backend infrastructure for asking natural-language questions about a codebase and receiving context-aware responses.

## Key Features

- **GitHub OAuth 2.0:** Authenticate users and access their GitHub repositories.
- **Repository Synchronization:** Fetch repository information and source code from GitHub.
- **Code Indexing:** Process repository files and split source code into manageable chunks.
- **Embedding Generation:** Generate vector embeddings using Google's Gemini embedding model.
- **Vector Storage:** Store embeddings and associated metadata in PostgreSQL using PGVector.
- **Semantic Search:** Retrieve relevant code chunks based on vector similarity.
- **RAG-Powered Chat:** Generate repository-aware responses using retrieved code context.
- **Streaming Responses:** Stream AI-generated responses using Server-Sent Events (SSE).
- **Chat Sessions:** Manage conversations and chat context.
- **Code Citations:** Provide references to relevant repository code in generated responses.

## Technology Stack

| Component | Technology |
|---|---|
| Language | Java |
| Backend Framework | Spring Boot |
| AI Framework | Spring AI |
| Chat Model | Google Gemini 2.5 Flash |
| Embedding Model | Gemini Embedding 001 |
| Authentication | Spring Security, GitHub OAuth 2.0 |
| Database | PostgreSQL |
| Vector Store | PGVector |
| ORM | Spring Data JPA, Hibernate |
| API Communication | REST APIs |
| Build Tool | Maven |
| Utility | Lombok |

## RAG Pipeline

RepoChat uses Retrieval-Augmented Generation to ground AI responses in the actual contents of GitHub repositories.

### 1. Repository Indexing

- Fetch source files from synchronized GitHub repositories.
- Filter and process files based on indexing constraints.
- Divide source code into chunks with configurable size and overlap.
- Generate embeddings using Gemini Embedding 001.
- Store embeddings and associated metadata in PGVector.

### 2. Retrieval and Generation

- Receive a natural-language question from the user.
- Generate an embedding for the query.
- Retrieve semantically relevant code chunks from PGVector.
- Provide the retrieved context to Gemini.
- Generate an answer grounded in the repository's code.
- Stream the response through Server-Sent Events with relevant citations.

## Configuration

The backend uses environment-based configuration for:

- PostgreSQL connection details.
- Gemini API credentials and model selection.
- GitHub OAuth client credentials.
- Token encryption credentials.
- Repository indexing limits and chunking parameters.

## Project Focus

This project explores the integration of Java backend development with generative AI and vector-based information retrieval.

Key areas include:

- REST API development using Spring Boot.
- OAuth 2.0 authentication and GitHub API integration.
- Database management using PostgreSQL and JPA.
- Semantic search using vector embeddings.
- Retrieval-Augmented Generation using Spring AI.
- Repository indexing and AI response streaming.

---
