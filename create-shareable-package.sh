#!/bin/bash

# Script to create a shareable package of the project
# This includes everything except build files and IDE files

echo "Creating shareable package..."

# Remove old zip if exists
rm -f hospital-backend.zip

# Create zip excluding build files and IDE files, but INCLUDING application.properties
zip -r hospital-backend.zip . \
  -x "target/*" \
  -x ".idea/*" \
  -x "*.iml" \
  -x ".git/*" \
  -x "*.class" \
  -x ".mvn/wrapper/maven-wrapper.jar" \
  -x "hospital-backend.zip"

echo "✅ Package created: hospital-backend.zip"
echo "📦 File size: $(du -h hospital-backend.zip | cut -f1)"
echo ""
echo "You can now send this file to your friend!"
echo "The MongoDB credentials are already included in application.properties"
