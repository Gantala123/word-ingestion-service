# Word Count Application
This is a full-stack application that processes text chunks, counts word occurrences, and provides statistics about word usage.

This application consists of three main components:
1. **Word Ingestion Service**: A Spring Boot service that receives text chunks, parses them into words, and sends each word to the Word Count Service via RabbitMQ.
2. **Word Count Service**: A Spring Boot service that receives words from the Word Ingestion Service, counts their occurrences, and stores the data in MongoDB.
3. **Frontend Client**: A React.js application that provides a user interface for submitting text chunks and checking word counts.

## Technologies Used
- **Backend**: Java with Spring Boot
- **Frontend**: React.js
- **Database**: MongoDB
- **Messaging**: RabbitMQ
- **Containerization**: Docker and Docker Compose

## Features
- Submit text chunks for processing
- Parse text into individual words
- Count word occurrences
- Store word statistics (count, first seen, last seen)
- View word statistics

## Running the Application
1. Make sure you have Docker and Docker Compose installed on your system.
2. Clone this repository.
3. Navigate to the project root directory.
4. Run the following command to start all services:

```bash
docker-compose up -d
```

5. Access the application(UI) at http://localhost:3000

## API Endpoints

### Word Ingestion Service (http://localhost:8080)

- `POST /api/text/process` - Submit a text chunk for processing
  - Request Body: `{ "text": "Your text here" }`
  - Response: `{ "message": "Text processed successfully", "wordCount": 5 }`

### Word Count Service (http://localhost:8081)

- `GET /api/word/count?word=example` - Get count and statistics for a specific word
  - Response: `{ "word": "example", "count": 3, "firstSeen": "2023-06-01T12:34:56", "lastSeen": "2023-06-02T10:11:12" }`
