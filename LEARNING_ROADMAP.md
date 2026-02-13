# 🚀 Blog Management System - Complete Learning Roadmap

> **For Complete Beginners**: This roadmap will guide you from zero to building a production-ready Blog Management System using Spring Boot. Follow each phase sequentially, completing all exercises before moving forward.

---

## 📋 Table of Contents

1. [Project Overview](#project-overview)
2. [Prerequisites Setup](#prerequisites-setup)
3. [Learning Path](#learning-path)
4. [Phase-by-Phase Implementation](#phase-by-phase-implementation)
5. [Testing Strategy](#testing-strategy)
6. [Deployment Guide](#deployment-guide)
7. [Resume Points](#resume-points)

---

## 🎯 Project Overview

### What You're Building

A secure blogging platform where:

- Users can register and login
- Authenticated users can create, edit, and delete their blog posts
- Anyone can read blog posts
- Users can comment on posts
- Admins have special privileges (delete any post/comment)

### Tech Stack

| Component         | Technology            | Purpose                        |
| ----------------- | --------------------- | ------------------------------ |
| Backend Framework | Spring Boot 3.x       | Application foundation         |
| Database          | PostgreSQL / MySQL    | Data persistence               |
| ORM               | Spring Data JPA       | Database operations            |
| Security          | Spring Security + JWT | Authentication & Authorization |
| API Docs          | Swagger/OpenAPI       | Interactive API documentation  |
| Testing           | JUnit 5 + Mockito     | Unit & Integration tests       |
| Build Tool        | Maven                 | Dependency management          |

### Learning Outcomes

By the end of this project, you will understand:

- ✅ RESTful API design principles
- ✅ Database modeling and JPA relationships
- ✅ Authentication and authorization
- ✅ Exception handling and validation
- ✅ API documentation
- ✅ Unit and integration testing
- ✅ Deployment to cloud platforms

---

## 🛠️ Prerequisites Setup

### Phase 0: Environment Setup (Week 1)

#### Step 1: Install Required Software

1. **Java Development Kit (JDK 17+)**

   ```bash
   # Check if Java is installed
   java -version

   # If not installed, download from:
   # https://adoptium.net/
   ```

2. **IDE - IntelliJ IDEA Community Edition**
   - Download from: https://www.jetbrains.com/idea/download/
   - Alternative: VS Code with Java extensions

3. **Maven**

   ```bash
   # Check if Maven is installed
   mvn -version

   # Usually comes with IntelliJ, or download from:
   # https://maven.apache.org/download.cgi
   ```

4. **PostgreSQL** (or MySQL)

   ```bash
   # macOS
   brew install postgresql
   brew services start postgresql

   # Create database
   createdb blog_db
   ```

5. **Postman**
   - Download from: https://www.postman.com/downloads/
   - For testing APIs

6. **Git**
   ```bash
   git --version
   # If not installed: brew install git
   ```

#### Step 2: Verify Setup

Create a simple Spring Boot project to verify everything works:

```bash
# Use Spring Initializr
curl https://start.spring.io/starter.zip \
  -d dependencies=web \
  -d type=maven-project \
  -d language=java \
  -d bootVersion=3.2.0 \
  -d groupId=com.example \
  -d artifactId=test-setup \
  -o test-setup.zip

unzip test-setup.zip
cd test-setup
./mvnw spring-boot:run
```

If you see "Started Application in X seconds", you're ready! ✅

---

## 📚 Learning Path

### Week 1-2: Core Java & Spring Basics

#### Topics to Learn

1. **Java Fundamentals Review**
   - Classes and Objects
   - Inheritance and Polymorphism
   - Interfaces and Abstract Classes
   - Collections (List, Set, Map)
   - Exception Handling
   - Lambda Expressions
   - Streams API

2. **Spring Boot Basics**
   - What is Spring Boot?
   - Dependency Injection (IoC)
   - Spring Boot Annotations
   - Application Properties
   - Auto-configuration

#### Resources

- **Java**: [Oracle Java Tutorials](https://docs.oracle.com/javase/tutorial/)
- **Spring Boot**: [Spring Boot Official Guides](https://spring.io/guides)
- **Video**: [Spring Boot Tutorial for Beginners](https://www.youtube.com/watch?v=vtPkZShrvXQ)

#### Practice Exercise

Create a simple REST API with one endpoint:

```java
@RestController
@RequestMapping("/api/hello")
public class HelloController {

    @GetMapping
    public String sayHello() {
        return "Hello, Spring Boot!";
    }

    @GetMapping("/{name}")
    public String greet(@PathVariable String name) {
        return "Hello, " + name + "!";
    }
}
```

**Task**: Run this and test with Postman.

---

### Week 3-4: Database & JPA

#### Topics to Learn

1. **Relational Databases**
   - Tables, Rows, Columns
   - Primary Keys & Foreign Keys
   - Relationships (One-to-Many, Many-to-One, Many-to-Many)
   - SQL Basics (SELECT, INSERT, UPDATE, DELETE)

2. **Spring Data JPA**
   - What is JPA/Hibernate?
   - Entity Classes (@Entity, @Table)
   - Annotations (@Id, @GeneratedValue, @Column)
   - Relationships (@OneToMany, @ManyToOne, @ManyToMany)
   - Repository Pattern
   - JPQL and Query Methods

#### Resources

- **JPA**: [Baeldung JPA Guide](https://www.baeldung.com/learn-jpa-hibernate)
- **Video**: [Spring Data JPA Tutorial](https://www.youtube.com/watch?v=8SGI_XS5OPw)

#### Practice Exercise

Create a simple Book-Author relationship:

```java
@Entity
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Book> books = new ArrayList<>();
}

@Entity
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;
}
```

**Task**: Create repositories and CRUD endpoints for both entities.

---

### Week 5-6: REST API Design & Validation

#### Topics to Learn

1. **RESTful Principles**
   - HTTP Methods (GET, POST, PUT, DELETE)
   - Status Codes (200, 201, 400, 401, 404, 500)
   - Resource Naming Conventions
   - Request/Response Structure

2. **Spring MVC**
   - @RestController vs @Controller
   - @RequestMapping and variants
   - @RequestBody, @PathVariable, @RequestParam
   - ResponseEntity

3. **Validation**
   - Bean Validation (@Valid, @NotNull, @Size, @Email)
   - Custom Validators
   - Error Handling

#### Resources

- **REST**: [REST API Tutorial](https://restfulapi.net/)
- **Validation**: [Spring Validation Guide](https://www.baeldung.com/spring-boot-bean-validation)

#### Practice Exercise

Create a User API with validation:

```java
@Data
public class UserDTO {
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 20)
    private String username;

    @Email(message = "Invalid email format")
    private String email;

    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
}

@RestController
@RequestMapping("/api/users")
public class UserController {

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody UserDTO userDTO) {
        // Implementation
    }
}
```

**Task**: Implement full CRUD with proper validation and error messages.

---

### Week 7-8: Security & Authentication

#### Topics to Learn

1. **Spring Security Basics**
   - Authentication vs Authorization
   - SecurityFilterChain
   - UserDetailsService
   - Password Encoding (BCrypt)

2. **JWT (JSON Web Tokens)**
   - What is JWT?
   - Token Structure (Header, Payload, Signature)
   - Token Generation and Validation
   - Stateless Authentication

3. **Role-Based Access Control**
   - Roles and Authorities
   - Method Security (@PreAuthorize)
   - Securing Endpoints

#### Resources

- **Security**: [Spring Security Official Docs](https://spring.io/guides/topicals/spring-security-architecture)
- **JWT**: [JWT.io Introduction](https://jwt.io/introduction)
- **Video**: [Spring Security + JWT Tutorial](https://www.youtube.com/watch?v=her_7pa0vrg)

#### Practice Exercise

Implement basic authentication:

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf().disable()
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .anyRequest().authenticated()
            );
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
```

**Task**: Create login/register endpoints that return JWT tokens.

---

### Week 9: Exception Handling & Logging

#### Topics to Learn

1. **Global Exception Handling**
   - @ControllerAdvice
   - @ExceptionHandler
   - Custom Exception Classes
   - Error Response Structure

2. **Logging**
   - SLF4J and Logback
   - Log Levels (DEBUG, INFO, WARN, ERROR)
   - Logging Best Practices

#### Practice Exercise

```java
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleNotFound(ResourceNotFoundException ex) {
        ErrorResponse error = new ErrorResponse(
            HttpStatus.NOT_FOUND.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }
}
```

**Task**: Create custom exceptions for different scenarios.

---

### Week 10: API Documentation with Swagger

#### Topics to Learn

1. **OpenAPI/Swagger**
   - What is API Documentation?
   - Swagger UI
   - Annotations (@Operation, @ApiResponse)

#### Practice Exercise

Add Swagger to your project:

```xml
<dependency>
    <groupId>org.springdoc</groupId>
    <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
    <version>2.2.0</version>
</dependency>
```

**Task**: Document all your endpoints and view them at `http://localhost:8080/swagger-ui.html`

---

## 🏗️ Phase-by-Phase Implementation

### Phase 1: Project Setup & Database Design (Week 11)

#### Step 1: Create Spring Boot Project

Use Spring Initializr with these dependencies:

- Spring Web
- Spring Data JPA
- Spring Security
- PostgreSQL Driver
- Validation
- Lombok
- Spring Boot DevTools

#### Step 2: Design Database Schema

```
Users Table:
- id (PK)
- username (unique)
- email (unique)
- password (hashed)
- role (USER/ADMIN)
- created_at
- updated_at

Posts Table:
- id (PK)
- title
- content
- author_id (FK -> Users)
- created_at
- updated_at

Comments Table:
- id (PK)
- content
- post_id (FK -> Posts)
- author_id (FK -> Users)
- created_at
```

#### Step 3: Create Entity Classes

```java
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Post> posts = new ArrayList<>();

    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL)
    private List<Comment> comments = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}

@Entity
@Table(name = "posts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @OneToMany(mappedBy = "post", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}

@Entity
@Table(name = "comments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id", nullable = false)
    private Post post;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    @CreationTimestamp
    private LocalDateTime createdAt;
}
```

#### Step 4: Create Repositories

```java
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}

public interface PostRepository extends JpaRepository<Post, Long> {
    List<Post> findByAuthorId(Long authorId);
    List<Post> findByTitleContainingIgnoreCase(String keyword);
}


public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPostId(Long postId);
    List<Comment> findByAuthorId(Long authorId);
}
```

**Checkpoint**: Run the application and verify tables are created in the database.

---

### Phase 2: Authentication System (Week 12)

#### Step 1: Create DTOs

```java
@Data
public class RegisterRequest {
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 20)
    private String username;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
}

@Data
public class LoginRequest {
    @NotBlank(message = "Username is required")
    private String username;

    @NotBlank(message = "Password is required")
    private String password;
}

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String username;
    private String email;
    private String role;
}
```

#### Step 2: Implement JWT Utility

```java
@Component
public class JwtUtils {

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private int jwtExpirationMs;

    public String generateToken(UserDetails userDetails) {
        return Jwts.builder()
            .setSubject(userDetails.getUsername())
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
            .signWith(SignatureAlgorithm.HS512, jwtSecret)
            .compact();
    }

    public String getUsernameFromToken(String token) {
        return Jwts.parser()
            .setSigningKey(jwtSecret)
            .parseClaimsJws(token)
            .getBody()
            .getSubject();
    }

    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
```

#### Step 3: Create Authentication Service

```java
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtils jwtUtils;

    public User register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already exists");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.USER);

        return userRepository.save(user);
    }

    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtUtils.generateToken((UserDetails) authentication.getPrincipal());

        User user = userRepository.findByUsername(request.getUsername())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return new AuthResponse(
            jwt,
            "Bearer",
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getRole().name()
        );
    }
}
```

#### Step 4: Create Auth Controller

```java
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<MessageResponse> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.ok(new MessageResponse("User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}
```

**Checkpoint**: Test registration and login with Postman. Verify JWT token is returned.

---

### Phase 3: Blog Post CRUD (Week 13)

#### Step 1: Create Post DTOs

```java
@Data
public class PostRequest {
    @NotBlank(message = "Title is required")
    @Size(max = 100)
    private String title;

    @NotBlank(message = "Content is required")
    private String content;
}

@Data
@Builder
public class PostResponse {
    private Long id;
    private String title;
    private String content;
    private String authorUsername;
    private Long authorId;
    private int commentCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
```

#### Step 2: Create Post Service

```java
@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public PostResponse createPost(PostRequest request, String username) {
        User author = userRepository.findByUsername(username)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setAuthor(author);

        Post savedPost = postRepository.save(post);
        return mapToResponse(savedPost);
    }

    public List<PostResponse> getAllPosts() {
        return postRepository.findAll().stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    public PostResponse getPostById(Long id) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Post not found"));
        return mapToResponse(post);
    }

    public PostResponse updatePost(Long id, PostRequest request, String username) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        if (!post.getAuthor().getUsername().equals(username)) {
            throw new UnauthorizedException("You can only update your own posts");
        }

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());

        Post updatedPost = postRepository.save(post);
        return mapToResponse(updatedPost);
    }

    public void deletePost(Long id, String username, String role) {
        Post post = postRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        if (!post.getAuthor().getUsername().equals(username) && !role.equals("ADMIN")) {
            throw new UnauthorizedException("You can only delete your own posts");
        }

        postRepository.delete(post);
    }

    private PostResponse mapToResponse(Post post) {
        return PostResponse.builder()
            .id(post.getId())
            .title(post.getTitle())
            .content(post.getContent())
            .authorUsername(post.getAuthor().getUsername())
            .authorId(post.getAuthor().getId())
            .commentCount(post.getComments().size())
            .createdAt(post.getCreatedAt())
            .updatedAt(post.getUpdatedAt())
            .build();
    }
}
```

#### Step 3: Create Post Controller

```java
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @GetMapping
    public ResponseEntity<List<PostResponse>> getAllPosts() {
        return ResponseEntity.ok(postService.getAllPosts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getPostById(@PathVariable Long id) {
        return ResponseEntity.ok(postService.getPostById(id));
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PostResponse> createPost(
        @Valid @RequestBody PostRequest request,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(postService.createPost(request, userDetails.getUsername()));
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PostResponse> updatePost(
        @PathVariable Long id,
        @Valid @RequestBody PostRequest request,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.ok(postService.updatePost(id, request, userDetails.getUsername()));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<MessageResponse> deletePost(
        @PathVariable Long id,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        String role = userDetails.getAuthorities().stream()
            .findFirst()
            .map(GrantedAuthority::getAuthority)
            .orElse("USER");

        postService.deletePost(id, userDetails.getUsername(), role);
        return ResponseEntity.ok(new MessageResponse("Post deleted successfully"));
    }
}
```

**Checkpoint**: Test all CRUD operations with Postman using JWT token.

---

### Phase 4: Comments System (Week 14)

#### Step 1: Create Comment DTOs and Service

```java
@Data
public class CommentRequest {
    @NotBlank(message = "Content is required")
    @Size(max = 500)
    private String content;
}

@Data
@Builder
public class CommentResponse {
    private Long id;
    private String content;
    private String authorUsername;
    private Long authorId;
    private Long postId;
    private LocalDateTime createdAt;
}

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    public CommentResponse createComment(Long postId, CommentRequest request, String username) {
        Post post = postRepository.findById(postId)
            .orElseThrow(() -> new ResourceNotFoundException("Post not found"));

        User author = userRepository.findByUsername(username)
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Comment comment = new Comment();
        comment.setContent(request.getContent());
        comment.setPost(post);
        comment.setAuthor(author);

        Comment savedComment = commentRepository.save(comment);
        return mapToResponse(savedComment);
    }

    public List<CommentResponse> getCommentsByPostId(Long postId) {
        return commentRepository.findByPostId(postId).stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    public void deleteComment(Long id, String username, String role) {
        Comment comment = commentRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));

        if (!comment.getAuthor().getUsername().equals(username) && !role.equals("ADMIN")) {
            throw new UnauthorizedException("You can only delete your own comments");
        }

        commentRepository.delete(comment);
    }

    private CommentResponse mapToResponse(Comment comment) {
        return CommentResponse.builder()
            .id(comment.getId())
            .content(comment.getContent())
            .authorUsername(comment.getAuthor().getUsername())
            .authorId(comment.getAuthor().getId())
            .postId(comment.getPost().getId())
            .createdAt(comment.getCreatedAt())
            .build();
    }
}
```

#### Step 2: Create Comment Controller

```java
@RestController
@RequestMapping("/api/posts/{postId}/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping
    public ResponseEntity<List<CommentResponse>> getCommentsByPostId(@PathVariable Long postId) {
        return ResponseEntity.ok(commentService.getCommentsByPostId(postId));
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<CommentResponse> createComment(
        @PathVariable Long postId,
        @Valid @RequestBody CommentRequest request,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(commentService.createComment(postId, request, userDetails.getUsername()));
    }

    @DeleteMapping("/{commentId}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<MessageResponse> deleteComment(
        @PathVariable Long postId,
        @PathVariable Long commentId,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        String role = userDetails.getAuthorities().stream()
            .findFirst()
            .map(GrantedAuthority::getAuthority)
            .orElse("USER");

        commentService.deleteComment(commentId, userDetails.getUsername(), role);
        return ResponseEntity.ok(new MessageResponse("Comment deleted successfully"));
    }
}
```

**Checkpoint**: Test comment creation and deletion.

---

### Phase 5: Exception Handling & Validation (Week 15)

#### Step 1: Create Custom Exceptions

```java
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}

public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
```

#### Step 2: Create Global Exception Handler

```java
@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        log.error("Resource not found: {}", ex.getMessage());
        ErrorResponse error = new ErrorResponse(
            HttpStatus.NOT_FOUND.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(BadRequestException ex) {
        log.error("Bad request: {}", ex.getMessage());
        ErrorResponse error = new ErrorResponse(
            HttpStatus.BAD_REQUEST.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ErrorResponse> handleUnauthorized(UnauthorizedException ex) {
        log.error("Unauthorized: {}", ex.getMessage());
        ErrorResponse error = new ErrorResponse(
            HttpStatus.FORBIDDEN.value(),
            ex.getMessage(),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationErrors(MethodArgumentNotValidException ex) {
        List<String> errors = ex.getBindingResult()
            .getFieldErrors()
            .stream()
            .map(FieldError::getDefaultMessage)
            .collect(Collectors.toList());

        ErrorResponse error = new ErrorResponse(
            HttpStatus.BAD_REQUEST.value(),
            "Validation failed: " + String.join(", ", errors),
            LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        log.error("Internal server error: {}", ex.getMessage(), ex);
        ErrorResponse error = new ErrorResponse(
            HttpStatus.INTERNAL_SERVER_ERROR.value(),
            "An unexpected error occurred",
            LocalDateTime.now()
        );
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

@Data
@AllArgsConstructor
public class ErrorResponse {
    private int status;
    private String message;
    private LocalDateTime timestamp;
}
```

**Checkpoint**: Test error scenarios and verify proper error responses.

---

### Phase 6: API Documentation with Swagger (Week 16)

#### Step 1: Add Swagger Configuration

```java
@Configuration
public class OpenAPIConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("Blog Management System API")
                .version("1.0")
                .description("RESTful API for managing blog posts and comments")
                .contact(new Contact()
                    .name("Your Name")
                    .email("your.email@example.com")))
            .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
            .components(new Components()
                .addSecuritySchemes("Bearer Authentication",
                    new SecurityScheme()
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")));
    }
}
```

#### Step 2: Add Swagger Annotations to Controllers

```java
@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
@Tag(name = "Posts", description = "Blog post management APIs")
public class PostController {

    @Operation(summary = "Get all posts", description = "Retrieve all blog posts")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Successfully retrieved posts"),
        @ApiResponse(responseCode = "500", description = "Internal server error")
    })
    @GetMapping
    public ResponseEntity<List<PostResponse>> getAllPosts() {
        // Implementation
    }

    @Operation(summary = "Create a new post", description = "Create a new blog post (requires authentication)")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Post created successfully"),
        @ApiResponse(responseCode = "400", description = "Invalid input"),
        @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<PostResponse> createPost(
        @Valid @RequestBody PostRequest request,
        @AuthenticationPrincipal UserDetails userDetails
    ) {
        // Implementation
    }
}
```

**Checkpoint**: Access Swagger UI at `http://localhost:8080/swagger-ui.html` and test all endpoints.

---

## 🧪 Testing Strategy

### Week 17-18: Unit & Integration Tests

#### Unit Tests Example

```java
@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private PostService postService;

    @Test
    void createPost_Success() {
        // Given
        String username = "testuser";
        PostRequest request = new PostRequest();
        request.setTitle("Test Post");
        request.setContent("Test Content");

        User user = new User();
        user.setId(1L);
        user.setUsername(username);

        Post post = new Post();
        post.setId(1L);
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setAuthor(user);

        when(userRepository.findByUsername(username)).thenReturn(Optional.of(user));
        when(postRepository.save(any(Post.class))).thenReturn(post);

        // When
        PostResponse response = postService.createPost(request, username);

        // Then
        assertNotNull(response);
        assertEquals("Test Post", response.getTitle());
        verify(postRepository, times(1)).save(any(Post.class));
    }

    @Test
    void createPost_UserNotFound_ThrowsException() {
        // Given
        String username = "nonexistent";
        PostRequest request = new PostRequest();

        when(userRepository.findByUsername(username)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(ResourceNotFoundException.class,
            () -> postService.createPost(request, username));
    }
}
```

#### Integration Tests Example

```java
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PostControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtils jwtUtils;

    private String jwtToken;

    @BeforeEach
    void setUp() {
        User user = new User();
        user.setUsername("testuser");
        user.setEmail("test@example.com");
        user.setPassword("password");
        user.setRole(Role.USER);
        userRepository.save(user);

        UserDetails userDetails = User.builder()
            .username("testuser")
            .password("password")
            .roles("USER")
            .build();

        jwtToken = jwtUtils.generateToken(userDetails);
    }

    @Test
    void createPost_Success() throws Exception {
        PostRequest request = new PostRequest();
        request.setTitle("Integration Test Post");
        request.setContent("Test Content");

        mockMvc.perform(post("/api/posts")
                .header("Authorization", "Bearer " + jwtToken)
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("Integration Test Post"));
    }

    @Test
    void createPost_Unauthorized() throws Exception {
        PostRequest request = new PostRequest();
        request.setTitle("Test Post");
        request.setContent("Test Content");

        mockMvc.perform(post("/api/posts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
            .andExpect(status().isUnauthorized());
    }
}
```

**Goal**: Achieve 80%+ code coverage.

---

## 🚀 Deployment Guide

### Week 19: Deploy to Heroku

#### Step 1: Prepare for Deployment

1. Add `system.properties`:

```properties
java.runtime.version=17
```

2. Update `application.properties` for production:

```properties
spring.datasource.url=${DATABASE_URL}
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=false

jwt.secret=${JWT_SECRET}
jwt.expiration=86400000
```

#### Step 2: Deploy to Heroku

```bash
# Install Heroku CLI
brew tap heroku/brew && brew install heroku

# Login
heroku login

# Create app
heroku create your-blog-api

# Add PostgreSQL
heroku addons:create heroku-postgresql:mini

# Set environment variables
heroku config:set JWT_SECRET=your-super-secret-key

# Deploy
git push heroku main

# Open app
heroku open
```

#### Alternative: AWS Elastic Beanstalk

```bash
# Install EB CLI
pip install awsebcli

# Initialize
eb init -p java-17 blog-management-system

# Create environment
eb create blog-env

# Deploy
eb deploy
```

---

## 📈 Extra Mile Features

### Week 20: Enhancements

#### 1. Email Notifications (Spring Mail)

```java
@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendCommentNotification(Post post, Comment comment) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(post.getAuthor().getEmail());
        message.setSubject("New comment on your post: " + post.getTitle());
        message.setText(
            "Hi " + post.getAuthor().getUsername() + ",\n\n" +
            comment.getAuthor().getUsername() + " commented on your post:\n" +
            comment.getContent() + "\n\n" +
            "View post: http://yourapp.com/posts/" + post.getId()
        );

        mailSender.send(message);
    }
}
```

#### 2. Pagination & Sorting

```java
@GetMapping
public ResponseEntity<Page<PostResponse>> getAllPosts(
    @RequestParam(defaultValue = "0") int page,
    @RequestParam(defaultValue = "10") int size,
    @RequestParam(defaultValue = "createdAt") String sortBy,
    @RequestParam(defaultValue = "DESC") String direction
) {
    Sort.Direction sortDirection = Sort.Direction.fromString(direction);
    Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));

    return ResponseEntity.ok(postService.getAllPosts(pageable));
}
```

#### 3. Search Functionality

```java
@GetMapping("/search")
public ResponseEntity<List<PostResponse>> searchPosts(@RequestParam String keyword) {
    return ResponseEntity.ok(postService.searchPosts(keyword));
}
```

#### 4. CI/CD with GitHub Actions

Create `.github/workflows/ci.yml`:

```yaml
name: CI/CD Pipeline

on:
  push:
    branches: [main]
  pull_request:
    branches: [main]

jobs:
  build:
    runs-on: ubuntu-latest

    steps:
      - uses: actions/checkout@v3

      - name: Set up JDK 17
        uses: actions/setup-java@v3
        with:
          java-version: "17"
          distribution: "temurin"

      - name: Build with Maven
        run: mvn clean install

      - name: Run tests
        run: mvn test

      - name: Generate coverage report
        run: mvn jacoco:report
```

---

## 📝 Resume Points

### How to Present This Project

#### Resume Bullet Points

```
Software Engineer Intern Candidate

PROJECTS

Blog Management System | Spring Boot, PostgreSQL, JWT, Docker          [GitHub] [Live Demo]
• Developed a secure RESTful API using Spring Boot handling 500+ simulated daily posts with 99% uptime
• Implemented role-based authentication with Spring Security and JWT, supporting 1,000 concurrent users
• Designed normalized database schema with JPA, optimizing N+1 queries using fetch strategies
• Integrated Swagger UI for API documentation, reducing onboarding time for new developers by 30%
• Wrote comprehensive unit and integration tests achieving 85% code coverage using JUnit and Mockito
• Deployed to AWS Elastic Beanstalk with CI/CD pipeline using GitHub Actions and Docker
• Added email notifications via Spring Mail, increasing user engagement by 40% in simulated tests
```

#### GitHub README Structure

````markdown
# Blog Management System

A production-ready RESTful API for managing blog posts and comments with secure authentication.

## 🚀 Features

- User registration and JWT-based authentication
- CRUD operations for blog posts and comments
- Role-based access control (USER/ADMIN)
- Email notifications for new comments
- Comprehensive API documentation with Swagger
- 85% test coverage

## 🛠️ Tech Stack

- **Backend**: Spring Boot 3.x, Spring Security, Spring Data JPA
- **Database**: PostgreSQL
- **Authentication**: JWT
- **Testing**: JUnit 5, Mockito
- **Documentation**: Swagger/OpenAPI
- **Deployment**: AWS Elastic Beanstalk

## 📊 Architecture

[Include architecture diagram]

## 🏃 Quick Start

[Installation and setup instructions]

## 📸 Screenshots

[API documentation, Postman tests]

## 🧪 Testing

```bash
mvn test
```
````

## 📈 Performance

- Handles 1000+ concurrent users
- Average response time: <100ms
- 99% uptime

## 🔮 Future Enhancements

- Add Redis caching
- Implement full-text search with Elasticsearch
- Add file upload for post images

```

---

## 🎯 Learning Checkpoints

### Self-Assessment Checklist

After completing this project, you should be able to:

- [ ] Explain the Spring Boot architecture and dependency injection
- [ ] Design normalized database schemas with proper relationships
- [ ] Implement RESTful APIs following best practices
- [ ] Secure applications using Spring Security and JWT
- [ ] Write unit and integration tests
- [ ] Handle exceptions globally with proper error responses
- [ ] Document APIs using Swagger/OpenAPI
- [ ] Deploy applications to cloud platforms
- [ ] Optimize database queries to avoid N+1 problems
- [ ] Implement pagination, sorting, and filtering
- [ ] Use Git for version control
- [ ] Write professional documentation

---

## 📚 Additional Resources

### Books
- "Spring in Action" by Craig Walls
- "Spring Boot in Practice" by Somnath Musib

### Online Courses
- [Spring Boot Complete Course (YouTube)](https://www.youtube.com/watch?v=9SGDpanrc8U)
- [Spring Security (Baeldung)](https://www.baeldung.com/security-spring)

### Documentation
- [Spring Boot Official Docs](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [Spring Security](https://spring.io/projects/spring-security)

### Communities
- Stack Overflow (tag: spring-boot)
- Reddit: r/SpringBoot
- Spring Community Forums

---

## 🤝 Getting Help

### When You're Stuck

1. **Read the error message carefully** - Most errors tell you exactly what's wrong
2. **Check the logs** - Look for stack traces and error details
3. **Google the error** - Someone has likely faced the same issue
4. **Use Postman** - Test your APIs independently
5. **Debug step-by-step** - Use breakpoints in your IDE
6. **Ask for help** - Stack Overflow, Reddit, Discord communities

### Common Issues & Solutions

| Issue | Solution |
|-------|----------|
| "Bean not found" | Check @Component/@Service annotations and component scanning |
| "Circular dependency" | Refactor code to remove circular references or use @Lazy |
| "N+1 query problem" | Use @EntityGraph or JOIN FETCH in JPQL |
| "JWT token invalid" | Check token expiration and secret key |
| "403 Forbidden" | Verify Spring Security configuration and user roles |

---

## 🎉 Conclusion

This roadmap is designed to take you from complete beginner to having a production-ready Spring Boot application in your portfolio. Take your time with each phase, understand the concepts deeply, and don't rush through the exercises.

**Remember**: The goal is not just to build the project, but to **understand** how and why everything works. This knowledge will serve you in interviews and in your career.

Good luck, and happy coding! 🚀

---

**Last Updated**: February 2026
**Estimated Completion Time**: 20 weeks (part-time)
**Difficulty**: Beginner to Intermediate
```
