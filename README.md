# Virtual Threads REST Client Demo (Spring Boot 4)

A sample Spring Boot 4 project demonstrating:

- Using **Java 25 Virtual Threads** for parallel API calls
- Fetching data from external APIs concurrently
- Combining results into a single response

## Architecture Diagram
                   ┌───────────────────────┐
                   │       Controller      │
                   │ GET /api/users/{id}   │
                   └─────────┬─────────────┘
                             │
                             ▼
                   ┌────────────────────────┐
                   │ ExternalDataService    │
                   │ fetchUserData(userId)  │
                   └─────────┬─────────────=┘
                             │
             ┌───────────────┴───────────────┐
             ▼                               ▼
    ┌─────────────────────┐          ┌─────────────────────┐
    │ Virtual Thread #1   │          │ Virtual Thread #2   │
    │ Fetch User Data     │          │ Fetch Posts Data    │
    │ (RestClient call)   │          │ (RestClient call)   │
    └─────────┬───────────┘          └─────────┬───────────┘
              │                                │
              ▼                                ▼
        Response: User                  Response: List<Post>
                └─────────────┬─────────────┘
                              ▼
                    ┌─────────────────┐
                    │ CombinedResult  │
                    │ user + posts    │
                    └─────────────────┘
                            │
                            ▼
                    Controller returns
                    JSON response

## Notes
- Virtual threads dramatically reduce resource usage for concurrent API calls.
- StructuredTaskScope ensures proper exception handling and thread cleanup.