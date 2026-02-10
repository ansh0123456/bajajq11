#!/bin/bash

BASE_URL="http://localhost:8080"

echo "Testing GET /health..."
curl -s "$BASE_URL/health" | python3 -m json.tool

echo -e "\n\nTesting POST /bfhl (fibonacci)..."
curl -s -X POST "$BASE_URL/bfhl" -H "Content-Type: application/json" -d '{"fibonacci": 7}' | python3 -m json.tool

echo -e "\n\nTesting POST /bfhl (prime)..."
curl -s -X POST "$BASE_URL/bfhl" -H "Content-Type: application/json" -d '{"prime": [2,4,7,9,11]}' | python3 -m json.tool

echo -e "\n\nTesting POST /bfhl (lcm)..."
curl -s -X POST "$BASE_URL/bfhl" -H "Content-Type: application/json" -d '{"lcm": [12,18,24]}' | python3 -m json.tool

echo -e "\n\nTesting POST /bfhl (hcf)..."
curl -s -X POST "$BASE_URL/bfhl" -H "Content-Type: application/json" -d '{"hcf": [24,36,60]}' | python3 -m json.tool

echo -e "\n\nTesting POST /bfhl (AI)..."
# Note: This will fail if API key is not set
curl -s -X POST "$BASE_URL/bfhl" -H "Content-Type: application/json" -d '{"AI": "What is the capital city of Maharashtra?"}' | python3 -m json.tool
