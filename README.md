# Kafka Audit Processor

This repository contains audit data processing services with complex Person objects and test data generation capabilities.

## 🏗️ Repository Structure

```
kafka-audit-processor/
├── services/
│   └── branch-audit-processor/     # Main audit data processing service
├── clients/
│   └── test-data-producer/         # Test data generator for audit service
├── docs/                           # Documentation
├── scripts/                        # Build and deployment scripts
└── config/                         # Configuration files
```

## 📁 Services Overview

### branch-audit-processor
**Purpose**: Advanced Kafka service handling branch/audit data with complex Person objects

**Technology Stack**:
- Spring Boot 3.3.5
- Spring Kafka
- Apache Kafka Clients 3.5.0
- Jackson (JSON processing)

**Features**:
- REST endpoints for processing Person objects
- Complex object handling with JSON serialization
- Processes branch audit data including:
  - Branch codes and names
  - Audit dates and ranges
  - Pending/reply counts
  - Module IDs
  - Wrap-up and report dates

**API Endpoints**:
- `POST /testWebservice` - Accepts List<Person> objects and sends to Kafka
- `GET /testWebservice/getMessages` - Retrieves processed Person objects

**Default Port**: 8081

**Data Model**:
```java
Person {
    int actPointCount;
    Date auditDate;
    String branchCode;
    String branchName;
    Date fromDate;
    Integer moduleId;
    String newBranch;
    Integer penCount;
    int pendingCount;
    Integer replyCount;
    Date reportDate;
    Date wrapUpDate;
    Date toDate;
}
```

### test-data-producer
**Purpose**: Kafka client that sends test data to audit processor service

**Technology Stack**:
- Spring Boot
- RestTemplate
- HTTP Client functionality

**Features**:
- Automatically sends test data on startup
- Targets: `http://localhost:8081/testWebservice`
- Sends predefined JSON data for testing
- Acts as a data producer/test client

**Default Port**: 8082

## 🚀 Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- Apache Kafka running on localhost:9092

### Running Services

#### Branch Audit Processor Service
```bash
cd services/branch-audit-processor
mvn clean install
mvn spring-boot:run
```

#### Test Data Producer
```bash
cd clients/test-data-producer
mvn clean install
mvn spring-boot:run
```

## 🐳 Docker Support

You can run the services using Docker Compose:

```bash
docker-compose up -d
```

This will start:
- Kafka (localhost:9092)
- Zookeeper (localhost:2181)
- Branch Audit Processor (localhost:8081)
- Test Data Producer (localhost:8082)

## 📋 API Documentation

### Branch Audit Processor Service

#### Submit Audit Data
```http
POST http://localhost:8081/testWebservice
Content-Type: application/json

[
  {
    "actPointCount": 10,
    "auditDate": "2026-02-24",
    "branchCode": "BR001",
    "branchName": "Main Branch",
    "fromDate": "2026-02-01",
    "moduleId": 1001,
    "newBranch": "N",
    "penCount": 5,
    "pendingCount": 3,
    "replyCount": 7,
    "reportDate": "2026-02-24",
    "wrapUpDate": "2026-02-24",
    "toDate": "2026-02-28"
  }
]
```

#### Get Processed Messages
```http
GET http://localhost:8081/testWebservice/getMessages
```

### Test Data Producer

The test data producer automatically sends data to the audit processor on startup. You can also trigger manual data sending:

```http
POST http://localhost:8082/sendTestData
```

## 🔄 Development Workflow

### Branch Strategy
- `main` - Production-ready audit processor
- `develop` - Development features
- `feature/enhanced-audit` - Advanced audit features
- `feature/test-data-generator` - Improved test data generation

### Building All Services
```bash
./scripts/build-all.sh
```

### Running Tests
```bash
./scripts/test-all.sh
```

## 📊 Service Dependencies

```
test-data-producer → HTTP POST → branch-audit-processor → Kafka "test-topic" → MessageConsumer → Memory Storage
```

## 🔧 Configuration

### Kafka Configuration
All services use Kafka running on `localhost:9092` by default. You can override this in `application.properties`:

```properties
spring.kafka.bootstrap-servers=localhost:9092
```

### Service Ports
- Branch Audit Processor: 8081
- Test Data Producer: 8082

### Topic Configuration
- Default topic: `test-topic`
- Consumer group: `audit-processor-group`

## 🧪 Testing

### Running Unit Tests
```bash
mvn test
```

### Running Integration Tests
```bash
mvn verify
```

### Manual Testing Flow
1. Start the audit processor service
2. Start the test data producer
3. Verify data flow through Kafka
4. Check processed messages via API

## 📝 Logging

Services use SLF4J with Logback for logging. Log levels can be configured in `application.properties`:

```properties
logging.level.com.example.test_webservice=DEBUG
logging.level.com.kafka.kafkabranch=DEBUG
```

## 🔍 Monitoring

### Kafka Topics
Monitor the audit data processing:
```bash
kafka-console-consumer --bootstrap-server localhost:9092 --topic test-topic --from-beginning
```

### Service Health
Check service health endpoints:
- `http://localhost:8081/actuator/health` - Audit Processor
- `http://localhost:8082/actuator/health` - Test Producer

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 📞 Support

For support and questions:
- Create an issue in the repository
- Contact the development team

---

*Last Updated: February 2026*
