# API Security Katas

A collection of progressive code katas for practicing API security concepts from the book **"API Security in Action"**. Each kata provides timeboxed, hands-on exercises to reinforce security concepts through practical implementation.

## 📚 About This Repository

This repository contains focused, 30-minute practice sessions (three 10-minute katas) for each major API security concept. The exercises follow a progressive learning path:

- **Kata 1**: Foundational concepts in isolation
- **Kata 2**: Variations with constraints and edge cases
- **Kata 3**: Real-world application scenarios

## 🏗️ Project Structure

```
src/main/java/com/eronalves/apisecurityinaction/
├── cors/                           # CORS Implementation Katas
│   ├── CorsExecutor.java          # Kata 1 & 2: CORS header logic
│   ├── CorsMiddleware.java        # Kata 3: Middleware pattern
│   └── Request.java               # Simple HTTP request model
└── [future katas will be added here]
```

## 🎯 Current Kata: CORS Implementation

**Source**: API Security in Action, Section 5.1 - "Allowing cross-domain requests with CORS"

### Learning Objectives

- Understand and implement CORS headers
- Handle preflight (OPTIONS) requests
- Create CORS middleware for API protection
- Validate origins against allowed domains

### The Three Katas

#### Kata 1: Foundational - Basic CORS Headers

**Time**: 8 minutes  
**Challenge**: Add essential CORS headers to HTTP responses  
**Concepts**: `Access-Control-Allow-Origin`, `Access-Control-Allow-Methods`

#### Kata 2: Variation - Origin Validation & Preflight

**Time**: 9 minutes  
**Challenge**: Validate origins and handle preflight requests  
**Concepts**: Origin validation, OPTIONS method handling, conditional headers

#### Kata 3: Application - CORS Middleware

**Time**: 10 minutes  
**Challenge**: Implement middleware for API route protection  
**Concepts**: Middleware pattern, request/response interception, preflight short-circuiting

## 🚀 Getting Started

### Prerequisites

- Java 25+ (or 17+ with adjustment)
- Maven 3.6+
- Basic understanding of HTTP and REST APIs

### Running the Katas

1. **Clone the repository**

```bash
git clone [repository-url]
cd api-security-katas
```

2. **Run the tests**

```bash
mvn test
```

3. **Start with Kata 1**

- Navigate to `CorsExecutor.java`
- Implement the `addCorsAllowedOrigin` method
- Run the corresponding test in `CorsExecutorTest.java`

4. **Progress through the katas**

- Complete each kata within the 10-minute timebox
- Check your implementation against the provided tests
- Move to the next kata only after completing the current one

## 🧪 Testing Your Implementation

Each kata has corresponding test cases. Run tests with:

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=CorsExecutorTest

# Run specific test method
mvn test -Dtest=CorsExecutorTest#addCorsHeaderTest
```

## 📖 Kata Instructions

### For Each Kata:

1. **Read the challenge** (10 seconds)
2. **Plan your approach** (1 minute)
3. **Implement the solution** (8 minutes)
4. **Test and verify** (1 minute)
5. **Review and refactor** (if time permits)

### Success Criteria:

- ✅ All tests pass
- ✅ Implementation matches the kata requirements
- ✅ Code is clean and readable
- ✅ Completed within the timebox

## 🔄 Workflow for Practice

1. **Timebox strictly**: Use a timer for each 10-minute segment
2. **No peeking ahead**: Complete each kata in sequence
3. **Self-assessment**: Check if you can explain your implementation
4. **Reflection**: Note what you learned and what was challenging

## 🧠 Learning Tips

- **Focus on the concept**: Don't worry about production-readiness initially
- **Embrace constraints**: The time limit forces focused learning
- **Learn from tests**: Tests define the expected behavior
- **Review the book section** if you get stuck on a concept

## 📈 Progression Path

After completing the CORS katas, you'll be ready for:

1. Authentication & Authorization katas
2. Rate Limiting katas
3. Input Validation katas
4. Encryption & Hashing katas

## 🤝 Contributing New Katas

Want to add more API security katas? Follow this pattern:

1. Create a new package under `com.eronalves.apisecurityinaction`
2. Implement three progressive katas (Foundational → Variation → Application)
3. Include comprehensive tests
4. Update this README with the new kata description
5. Submit a pull request

## 📚 Resources

- **Primary Source**: [API Security in Action](https://www.manning.com/books/api-security-in-action) by Neil Madden
- **CORS Specification**: [MDN Web Docs](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS)
- **OWASP API Security**: [Top 10 API Security Risks](https://owasp.org/www-project-api-security/)

## 🪪 License

This project is for educational purposes. Code concepts based on "API Security in Action" by Neil Madden (Manning Publications).

---

**Remember**: Security is a journey, not a destination. Regular practice with these katas will build muscle memory for secure API development.

Happy coding! 🔒💻
