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
│   └── (http package shared)      # Common HTTP models
├── bearer/                         # Bearer Token Katas
│   ├── TokenValidator.java        # Kata 1 & 2: Token validation
│   ├── BearerMiddleware.java      # Kata 3: Authentication middleware
│   └── User.java                  # User model with expiration
└── http/                          # Shared HTTP infrastructure
    ├── Handler.java              # Middleware interface
    ├── Request.java              # HTTP request model
    ├── Response.java             # HTTP response model
    └── Method.java               # HTTP method enum
```

## 🎯 Available Katas

### 1. CORS Implementation

**Source**: Section 5.1 - "Allowing cross-domain requests with CORS"

**Learning Objectives**:

- Understand and implement CORS headers
- Handle preflight (OPTIONS) requests
- Create CORS middleware for API protection
- Validate origins against allowed domains

### 2. Bearer Token Authentication

**Source**: Section 5.2 - "Tokens without cookies"

**Learning Objectives**:

- Implement Bearer token validation (RFC 6750)
- Handle token expiration and cleanup
- Create authentication middleware
- Integrate authentication with CORS policies
- Understand stateless vs. stateful token storage

## 🚀 Getting Started

### Prerequisites

- Java 17+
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

3. **Choose a kata set**

- Start with either CORS or Bearer token katas
- Complete all three katas in sequence (Foundational → Variation → Application)
- Each kata should take 8-10 minutes

## 🧪 Testing Your Implementation

Each kata has corresponding test cases. Run tests with:

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=BearerTokenTest

# Run specific test method
mvn test -Dtest=CorsExecutorTest#addCorsHeaderTest
```

## 📖 Kata Instructions

### For Each Kata:

1. **Read the challenge** (30 seconds)
2. **Plan your approach** (1 minute)
3. **Implement the solution** (8 minutes)
4. **Test and verify** (30 seconds)
5. **Review and refactor** (if time permits)

### Success Criteria:

- ✅ All tests pass
- ✅ Implementation matches kata requirements
- ✅ Code is clean and readable
- ✅ Completed within 10-minute timebox

## 🔄 Workflow for Practice

1. **Timebox strictly**: Use a timer for each 10-minute segment
2. **No peeking ahead**: Complete each kata in sequence
3. **Self-assessment**: Explain your implementation in simple terms
4. **Reflection**: Note what you learned and what was challenging

## 📈 Progression Path

### Core Concepts (Current)

1. ✅ CORS Implementation
2. ✅ Bearer Token Authentication

### Security Fundamentals (Next)

3. **Rate Limiting**: Prevent API abuse and DoS attacks
4. **Input Validation**: Protect against injection attacks
5. **Encryption & Hashing**: Secure data at rest and in transit

### Advanced Topics (Future)

6. **JWT Validation**: Stateless token authentication
7. **OAuth 2.0**: Authorization framework
8. **API Gateway Patterns**: Centralized security controls

## 🤝 Contributing New Katas

Want to add more API security katas? Follow this pattern:

1. Create a new package under `com.eronalves.apisecurityinaction`
2. Implement three progressive katas (Foundational → Variation → Application)
3. Include comprehensive tests with edge cases
4. Update this README with the new kata description
5. Submit a pull request

### Kata Implementation Guidelines:

- Use the shared `http` package for Request/Response models
- Follow middleware pattern for application-level katas
- Include tests for security edge cases
- Document learning objectives clearly

## 📚 Resources

- **Primary Source**: [API Security in Action](https://www.manning.com/books/api-security-in-action) by Neil Madden
- **RFC 6750**: [Bearer Token Usage](https://tools.ietf.org/html/rfc6750)
- **OWASP API Security**: [Top 10 API Security Risks](https://owasp.org/www-project-api-security/)
- **CORS**: [MDN Web Docs](https://developer.mozilla.org/en-US/docs/Web/HTTP/CORS)

## 🪪 License

This project is for educational purposes. Code concepts based on "API Security in Action" by Neil Madden (Manning Publications).

---

**Remember**: Security is a journey, not a destination. Regular practice with these katas will build muscle memory for secure API development.

Happy coding! 🔒💻

---

_Pro tip: After completing each kata set, review the corresponding book section to deepen your understanding of the security concepts behind the implementation._
