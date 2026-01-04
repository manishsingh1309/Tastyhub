# Contributing to TastyHub - Culinary Management Platform

First off, thank you for considering contributing to TastyHub! 🎉

## Code of Conduct

This project and everyone participating in it is governed by a Code of Conduct. By participating, you are expected to uphold this code.

## How Can I Contribute?

### Reporting Bugs

Before creating bug reports, please check existing issues to avoid duplicates. When you create a bug report, include as many details as possible:

* **Use a clear and descriptive title**
* **Describe the exact steps to reproduce the problem**
* **Provide specific examples**
* **Describe the behavior you observed and what you expected**
* **Include screenshots if applicable**
* **Include your environment details** (OS, Java version, database version)

### Suggesting Enhancements

Enhancement suggestions are tracked as GitHub issues. When creating an enhancement suggestion, include:

* **Use a clear and descriptive title**
* **Provide a detailed description of the suggested enhancement**
* **Explain why this enhancement would be useful**
* **List examples of how the feature would be used**

### Pull Requests

* Fill in the required template
* Follow the Java code style guidelines
* Include appropriate test cases
* Update documentation as needed
* End all files with a newline

## Development Process

### Setting Up Your Development Environment

1. Fork the repository
2. Clone your fork
   ```bash
   git clone https://github.com/YOUR_USERNAME/culinary-management-platform.git
   ```
3. Create a branch
   ```bash
   git checkout -b feature/your-feature-name
   ```
4. Make your changes
5. Test thoroughly
6. Commit your changes
   ```bash
   git commit -m "Add feature: your feature description"
   ```
7. Push to your fork
   ```bash
   git push origin feature/your-feature-name
   ```
8. Create a Pull Request

### Code Style Guidelines

#### Java Code Style
* Follow standard Java naming conventions
* Use meaningful variable and method names
* Keep methods focused and small (ideally under 20 lines)
* Write comprehensive JavaDoc comments for public methods
* Use proper indentation (4 spaces)
* Maximum line length: 120 characters

#### Example:
```java
/**
 * Calculates the total amount for a purchase order.
 * 
 * @param unitPrice the price per unit
 * @param quantity the number of items ordered
 * @return the total amount as BigDecimal
 * @throws IllegalArgumentException if quantity is less than 1
 */
public BigDecimal calculateTotal(BigDecimal unitPrice, Integer quantity) {
    if (quantity < 1) {
        throw new IllegalArgumentException("Quantity must be at least 1");
    }
    return unitPrice.multiply(BigDecimal.valueOf(quantity));
}
```

### Commit Message Guidelines

* Use the present tense ("Add feature" not "Added feature")
* Use the imperative mood ("Move cursor to..." not "Moves cursor to...")
* Limit the first line to 72 characters
* Reference issues and pull requests after the first line

Examples:
```
Add customer email validation

- Implement email format validation
- Add unique email constraint
- Update error messages
- Closes #123
```

### Testing

* Write unit tests for new features
* Ensure all tests pass before submitting PR
* Aim for high code coverage
* Test edge cases

### Documentation

* Update README.md if needed
* Add JavaDoc comments to new public methods
* Update API documentation for new endpoints
* Include inline comments for complex logic

## Project Structure

```
src/main/java/com/culinaryapp/platform/
├── models/              # Entity classes
├── repositories/        # Data access layer
├── businesslogic/       # Service layer
├── web/                 # Controllers
├── dto/                 # Data Transfer Objects
├── security/            # Security configuration
├── utilities/           # Helper utilities
└── exceptions/          # Exception handlers
```

## Questions?

Feel free to open an issue with the "question" label or contact the maintainer directly.

## Recognition

Contributors will be recognized in the project's README.md file.

Thank you for contributing! 🙏
