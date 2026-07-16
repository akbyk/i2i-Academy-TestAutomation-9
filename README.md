# Test Automation Project

## Overview

This is a test automation project created as an assignment for the i2i Academy internship program. The project focuses on automating REST API tests using Java and REST Assured framework.

## What This Project Does

This project contains automated test cases that validate the functionality of REST APIs. It demonstrates how to write tests that check if API endpoints return the correct status codes, response data, and meet performance requirements.

## Technologies Used

- Java - The programming language for this project
- JUnit 5 - Testing framework used to run and organize tests
- REST Assured - Library that makes it easy to test REST APIs in Java
- Hamcrest - Library used to write readable test assertions

## Project Structure

```
src/test/java/com/akbyk/
├── ApiTest.java
```

## Test Cases Included

The project contains three test cases that test different API scenarios:

### 1. testGetPost
This test verifies that you can successfully retrieve a single post from the API.
- Sends a GET request to `/posts/1`
- Checks that the response status is 200 (success)
- Validates that the response contains the expected data
- Ensures the response time is under 2 seconds

### 2. testGetPostNotFound
This test checks that the API correctly handles requests for posts that don't exist.
- Sends a GET request to `/posts/99999` (a post that doesn't exist)
- Verifies that the API returns a 404 status code (not found)

### 3. testCreatePost
This test validates that you can create a new post through the API.
- Sends a POST request with new post data
- Checks that the API returns a 201 status code (created)
- Verifies that the created post has the data you sent
- Ensures the response time is under 2 seconds

## API Being Tested

The project tests against JSONPlaceholder, which is a free fake API designed for testing and learning purposes.

- Base URL: https://jsonplaceholder.typicode.com
- No authentication required
- Safe to make test requests to

## How to Run the Tests

### Requirements
- Java 11 or newer
- Maven installed on your computer

### Running Tests

Run all tests:
```bash
mvn test
```

Run a specific test class:
```bash
mvn test -Dtest=ApiTest
```

Run a specific test method:
```bash
mvn test -Dtest=ApiTest#testGetPost
```

## Key Concepts This Project Demonstrates

- How to write automated tests for REST APIs
- How to make HTTP requests (GET, POST) using REST Assured
- How to verify response status codes
- How to check response data is correct
- How to validate performance requirements (response time)
- How to organize tests in a clear and readable way
- How to use assertions to verify expected behavior

## What I Learned

Through this project, I learned:
- The basics of API testing and why it matters
- How to use REST Assured to test APIs
- How to write tests that are easy to read and understand
- How to organize test cases for different scenarios
- How to verify both the structure and content of API responses

## Future Improvements

Possible enhancements to this project could include:
- Adding tests for updating posts (PUT requests)
- Adding tests for deleting posts (DELETE requests)
- Creating more complex test scenarios
- Adding test data setup and teardown
- Organizing tests into different test suites
- Generating test reports

## Notes

This is an educational project created for learning purposes. The API being tested (JSONPlaceholder) is a fake API, so responses may not persist or behave exactly like a production API.

---

Created as part of i2i Academy Internship Program
