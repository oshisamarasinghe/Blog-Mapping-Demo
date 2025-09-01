# Spring Boot User Mapping Demo

A simple Spring Boot project demonstrating different mapping techniques between entities and DTOs.

## 🎯 Project Overview

This project shows three different mapping approaches in Spring Boot:
1. **MapStruct** - Type-safe, compile-time mapping
2. **ModelMapper** - Reflection-based mapping
3. **Manual Mapping** - Custom implementation

## 🚀 Features

- **Simple User Entity** - Basic user with name, email, age, and active status
- **Three Mapping Techniques** - Compare different approaches
- **Validation** - Bean Validation with custom error messages
- **REST API** - Complete CRUD operations for each mapper
- **H2 Database** - In-memory database for easy testing

## 📋 Prerequisites

- Java 21
- Maven 3.6+
- Spring Boot 3.5.4

## 🛠️ Technologies Used

- **Spring Boot 3.5.4**
- **Spring Data JPA**
- **Spring Validation**
- **MapStruct 1.5.5.Final**
- **ModelMapper 3.1.1**
- **Lombok**
- **H2 Database**



## 🚀 Getting Started

### 1. Run the Application

```bash
cd blog-mapping-demo
./mvnw spring-boot:run
```

### 2. Access the Application

- **Application**: http://localhost:8080
- **H2 Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:blogdb`
  - Username: `sa`
  - Password: `password`

## 📚 API Endpoints

### MapStruct Mapping

```bash
# Create user
POST /api/users/mapstruct
{
  "name": "John Doe",
  "email": "john@example.com",
  "age": 25,
  "active": true
}

# Get all users
GET /api/users/mapstruct

# Update user
PUT /api/users/mapstruct/{id}
```

### ModelMapper Mapping

```bash
# Create user
POST /api/users/modelmapper
{
  "name": "Jane Smith",
  "email": "jane@example.com",
  "age": 30,
  "active": false
}

# Get all users
GET /api/users/modelmapper

```

### Manual Mapping

```bash
# Create user
POST /api/users/manual
{
  "name": "Bob Wilson",
  "email": "bob@example.com",
  "age": 35,
  "active": true
}

# Get all users
GET /api/users/manual

```

## 🔍 Mapping Techniques Comparison

### 1. MapStruct

**Pros:**
- ✅ Type-safe and compile-time validation
- ✅ High performance (generates code at compile time)
- ✅ Easy to use with annotations
- ✅ Industry standard

**Cons:**
- ❌ Requires annotation processor setup
- ❌ Learning curve for complex mappings

**Best For:** Production applications requiring type safety and performance

### 2. ModelMapper

**Pros:**
- ✅ Simple to use
- ✅ Automatic mapping by field names
- ✅ Flexible configuration
- ✅ Good for simple mappings

**Cons:**
- ❌ Reflection-based (slower)
- ❌ Runtime errors possible
- ❌ Less type safety

**Best For:** Prototypes and simple applications

### 3. Manual Mapping

**Pros:**
- ✅ Full control over mapping logic
- ✅ No external dependencies
- ✅ Easy to debug
- ✅ Custom validation logic

**Cons:**
- ❌ Lots of boilerplate code
- ❌ Error-prone
- ❌ Time-consuming to maintain

**Best For:** Simple projects or when you need complete control

## 🧪 Testing

### Sample Request

```bash
curl -X POST http://localhost:8080/api/users/mapstruct \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Alice Brown",
    "email": "alice@example.com",
    "age": 28,
    "active": true
  }'
```

### Validation Examples

```bash
# Invalid email
curl -X POST http://localhost:8080/api/users/mapstruct \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Test User",
    "email": "invalid-email",
    "age": 25,
    "active": true
  }'

# Underage user
curl -X POST http://localhost:8080/api/users/mapstruct \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Young User",
    "email": "young@example.com",
    "age": 16,
    "active": true
  }'
```
