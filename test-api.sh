#!/bin/bash

# Test script for Invoice API

echo "========================================="
echo "Invoice API Test Script"
echo "========================================="
echo ""

# Check if FA2.xml exists
if [ ! -f "FA2.xml" ]; then
    echo "Error: FA2.xml not found!"
    exit 1
fi

echo "[OK] FA2.xml found"
echo ""

# Convert XML to Base64
echo "[INFO] Converting FA2.xml to Base64..."
BASE64_XML=$(base64 -i FA2.xml | tr -d '\n')
echo "[OK] Base64 conversion completed"
echo ""

# Create JSON request
echo "[INFO] Creating JSON request..."
cat > request.json <<EOF
{
  "base64xml": "$BASE64_XML"
}
EOF
echo "[OK] JSON request created (request.json)"
echo ""

# Wait for user to start the application
echo "[WAIT] Make sure the Spring Boot application is running on localhost:8080"
echo "       Press Enter when ready to send the test request..."
read

# Send POST request
echo "[INFO] Sending POST request to /api/invoices..."
echo ""

RESPONSE=$(curl -s -w "\nHTTP_CODE:%{http_code}" -X POST http://localhost:8080/api/invoices \
  -H "Content-Type: application/json" \
  -d @request.json)

HTTP_CODE=$(echo "$RESPONSE" | grep "HTTP_CODE:" | cut -d: -f2)
BODY=$(echo "$RESPONSE" | sed '/HTTP_CODE:/d')

echo "Response:"
echo "$BODY" | jq . 2>/dev/null || echo "$BODY"
echo ""
echo "HTTP Status Code: $HTTP_CODE"
echo ""

if [ "$HTTP_CODE" = "201" ]; then
    echo "[SUCCESS] Invoice saved successfully"
    echo ""
    echo "[INFO] You can check the database at: http://localhost:8080/h2-console"
    echo "       JDBC URL: jdbc:h2:mem:invoicedb"
    echo "       Username: sa"
    echo "       Password: (leave blank)"
else
    echo "[FAILED] HTTP Status: $HTTP_CODE"
fi

echo ""
echo "========================================="

# Cleanup
rm -f request.json
