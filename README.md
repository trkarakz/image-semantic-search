# image-semantic-search
Vector Search &amp; Embeddings in Java: Building Semantic Search Engines with OpenAI Text Embedding Service, Spring AI and PgVector

## Sample requests

### Index a document

`POST /documents/index`

```http
Content-Type: application/json
```

```json
{
  "content": "A red Ford sports car",
  "metadata": "{\"color\":\"red\",\"brand\":\"Ford\",\"type\":\"sports car\"}"
}
```

### Search documents

`POST /documents/search` returns matching documents. `generateAnswer` is optional and defaults to `false`, preserving search-only behavior.

```json
{
  "query": "red car",
  "limit": 5
}
```

To also generate an answer from the retrieved documents, set `generateAnswer` to `true`:

```json
{
  "query": "What color is the Ford sports car?",
  "limit": 5,
  "generateAnswer": true
}
```

With `generateAnswer: true`, the response contains the generated answer and the documents used as sources:

```json
{
  "answer": "The Ford sports car is red.",
  "sources": [
    {
      "id": "...",
      "assetId": "...",
      "content": "A red Ford sports car",
      "score": 0.87,
      "metadata": "{\"color\":\"red\",\"brand\":\"Ford\",\"type\":\"sports car\"}"
    }
  ]
}
```
