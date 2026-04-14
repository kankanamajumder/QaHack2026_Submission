# InvenTree AI-Powered Testing Framework

## Overview
This is a comprehensive automated testing framework for InvenTree application, combining UI and API automation with intelligent AI-assisted test design. The framework leverages GitHub Copilot to generate and optimize test cases.

## Setup Instructions

### Prerequisites
- Java 25+
- Maven 3.8+
- Chrome/Chromium browser (for UI tests)
- InvenTree application instance running

### Installation

1. **Clone the Repository**
```bash
git clone <repository-url>
cd submission/automation
```

2. **Build the Project**
```bash
# Build both UI and API modules
mvn clean install

# Or build specific module
cd ui
mvn clean install

cd ../api
mvn clean install
```

3. **Configuration**
Update `src/test/resources/config.properties` in both UI and API modules:
```properties
app.url=http://localhost:8000
app.username=admin
app.password=password
browser=chrome
headless=false
```

## Project Structure

```
submission/
├── README.md                    # This file
├── agents/                      # AI agent configurations
│   ├── prompts.md             # Copilot prompts used
│   ├── system-instructions.md # Agent guidance
│   └── copilot-config.md      # Tool-specific notes
├── test-cases/                 # Manual test cases (Phase 1)
│   ├── ui-manual-tests.md
│   └── api-manual-tests.md
└── automation/                 # Automation projects
    ├── ui/                     # UI Automation Module
    └── api/                    # API Automation Module
```

## Approach

### Phase 1: Manual Test Design
- Created comprehensive manual test cases for UI workflows
- Documented API test scenarios covering CRUD operations
- Identified edge cases and negative test scenarios

### Phase 2: Automation Framework Development
- Implemented Page Object Model (POM) for UI automation
- Built REST API testing framework with RestAssured
- Created reusable base classes and utilities

### Phase 3: AI-Assisted Test Generation
- Used GitHub Copilot to generate test methods
- Optimized test data builders
- Created intelligent wait mechanisms

## Tools Used

### Development
- **Language**: Java 25
- **Build Tool**: Apache Maven
- **Testing Framework**: TestNG
- **Web Automation**: Selenium WebDriver 4.39.0
- **API Testing**: REST Assured 6.0.0
- **AI Assistant**: GitHub Copilot

### IDEs & Tools
- JetBrains IntelliJ IDEA
- GitHub Copilot Extension
- Maven
- Git

## Running Tests

### Run All Tests
```bash
mvn clean test
```

### Run Specific Module
```bash
# UI Tests
cd automation/ui
mvn clean test

# API Tests
cd automation/api
mvn clean test
```

### Run Specific Test Class
```bash
mvn test -Dtest=PartTest
```

### Run with TestNG Suite
```bash
mvn test -Dsuite=testng.xml
```

## Key Features

### UI Automation
- ✅ Page Object Model architecture
- ✅ Intelligent waits and synchronization
- ✅ Cross-browser support
- ✅ Screenshot capture on failures
- ✅ Comprehensive logging

### API Automation
- ✅ RESTful API testing with RestAssured
- ✅ Request/Response POJO models
- ✅ Data validation and assertions
- ✅ API chain scenarios
- ✅ Error handling and edge cases

### Framework Utilities
- ✅ ConfigReader for environment management
- ✅ TestDataBuilder for dynamic data generation
- ✅ WaitUtils for smart waits
- ✅ Custom assertions and validators

## Test Modules

### UI Module (`automation/ui/`)
**Location**: `src/test/java/com/inventree/ui/tests/`

- **PartTests.java** - Part management CRUD operations
- **CategoryTests.java** - Category management workflows
- **EndToEndFlowTest.java** - Cross-functional business flows

### API Module (`automation/api/`)
**Location**: `src/test/java/com/inventree/api/tests/`

- **PartApiTests.java** - Part API endpoints
- **CategoryApiTests.java** - Category API endpoints
- **NegativeApiTests.java** - Error scenarios and edge cases

## Documentation

### Test Cases
- **ui-manual-tests.md** - Manual UI test cases for Phase 1
- **api-manual-tests.md** - Manual API test scenarios

### AI Agent Documentation
- **prompts.md** - Copilot prompts used for test generation
- **system-instructions.md** - System instructions for AI guidance
- **copilot-config.md** - Tool-specific configuration notes

## Continuous Improvement

The framework is designed for continuous evolution:
1. New test cases are regularly added based on feature development
2. AI-assisted refactoring improves code quality
3. Test maintenance is streamlined through utility functions
4. Performance metrics are tracked for optimization

## Contributing

1. Create feature branches for new tests
2. Follow existing code conventions and patterns
3. Use AI assistance for code generation and optimization
4. Ensure tests pass before committing
5. Update documentation for new test scenarios

## Troubleshooting

### Common Issues

**WebDriver Connection Failed**
- Ensure ChromeDriver version matches your browser version
- Check if application is running on the configured URL

**TestNG XML Not Found**
- Verify testng.xml location in pom.xml
- Ensure file is in correct module root

**API Connection Timeout**
- Check network connectivity
- Verify API endpoint URL and credentials
- Increase timeout values if needed

## License
[Add your license information]

## Contact
For questions or issues, please contact the QA team.

---
**Last Updated**: April 14, 2026

