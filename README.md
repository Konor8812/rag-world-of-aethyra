# Aethyra RAG Application

A minimal **Retrieval-Augmented Generation (RAG)** application demonstrating AI-assisted knowledge retrieval using the canonical lore of the fantasy world **Aethyra**.

---

## Overview

This project implements a complete end-to-end RAG pipeline:

1. **Ingestion**  
   Parses HTML content from a URL.
   > For best results, the content must follow a specific structure (see  
   > `./index/src/main/resources/lore.html`).

2. **Chunking**  
   Splits the source content into semantic chunks enriched with metadata.

3. **Embedding**  
   Generates vector embeddings using OpenAI embedding models.

4. **Vector Storage**  
   Stores embeddings in **Qdrant** for efficient similarity search.

5. **Retrieval**  
   Performs vector similarity search to fetch relevant context.

6. **Synthesis**  
   Uses an OpenAI chat model to generate answers with cited context.

---

## Technology Stack

- **Language**: Java 21
- **Framework**: Spring Boot 3.4.2
- **Vector Store**: Qdrant
- **Embeddings**: OpenAI `text-embedding-3-small`
- **LLM**: OpenAI `gpt-4o-mini`
- **Containerization**: Docker & Docker Compose

---

## Prerequisites

### Minimum
- Docker

### Recommended (for faster builds)
- Docker
- JDK 21+

---

## Environment Variables

The following environment variables are required:

- OPENAI_API_KEY
- OPENAI_EMBEDDING_MODEL
- OPENAI_CHAT_MODEL
- QDRANT_HOST
- QDRANT_PORT
- QDRANT_COLLECTION_NAME

Local Execution
Run with Docker Compose
1. Configure environment variables  
Recommended defaults (replace YOUR_API_KEY with the actual value):

```bash
export OPENAI_API_KEY=YOUR_API_KEY
export OPENAI_EMBEDDING_MODEL=text-embedding-3-small
export OPENAI_CHAT_MODEL=gpt-4o-mini
export QDRANT_HOST=qdrant
export QDRANT_PORT=6334
export QDRANT_COLLECTION_NAME=aethyra
```

2. Build and run the project
If you have JDK 21+ installed locally:

```bash
sh ./scripts/build_project.sh
```
If you do not have JDK 21+ installed (or encounter build issues):

```bash
sh ./scripts/build_project_no_local_sdk.sh
```

3. Access the application
The UI will be available at:

http://localhost:8081/index.html

Knowledge Base Indexing

⚠️ Content is not indexed automatically on first startup.

To populate the vector store:

Click “Refresh Rnowledgebase” in the UI and confirm the action to index the predefined lore content

Custom Data
You can also index custom content by using the “Index text” button in the UI.