## LM Studio API Requset Examples

### Check Available Models

```bash
curl -v http://localhost:1235/v1/models
```

### Ask Question

```bash
curl -X POST http://localhost:1235/api/v1/chat \
  -H "Content-Type: application/json" \
  -d '{
    "model": "qwen3-8b",
    "input": "Tell me the top trending model on hugging face and navigate to https://lmstudio.ai",
    "integrations": [
      {
        "type": "ephemeral_mcp",
        "server_label": "huggingface",
        "server_url": "https://huggingface.co/mcp"
      }
    ],
    "context_length": 8000,
    "temperature": 0
  }'
```
