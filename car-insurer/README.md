# Car Insurer Application

This project is a simple in-memory car insurance application that supports entities for customers, accounts, policies, and payments. It provides common insurance operations such as quoting, policy issuance, and claim processing.

## Project Structure

```
car-insurer
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── com
│   │   │   │   └── insurer
│   │   │   │       ├── CarInsurerApplication.java
│   │   │   │       ├── entities
│   │   │   │       │   ├── Customer.java
│   │   │   │       │   ├── Account.java
│   │   │   │       │   ├── Policy.java
│   │   │   │       │   └── Payment.java
│   │   │   │       ├── operations
│   │   │   │       │   ├── QuoteService.java
│   │   │   │       │   ├── PolicyService.java
│   │   │   │       │   ├── ClaimService.java
│   │   │   │       │   └── PaymentService.java
│   │   │   │       ├── utils
│   │   │   │       │   ├── LoggingUtil.java
│   │   │   │       │   ├── MonitoringUtil.java
│   │   │   │       │   └── DefensiveProgrammingUtil.java
│   │   │   │       └── performance
│   │   │   │           └── JMeterTestPlan.jmx
│   │   └── resources
│   │       └── application.properties
│   └── test
│       └── java
│           └── com
│               └── insurer
│                   └── CarInsurerApplicationTests.java
├── pom.xml
└── README.md
```

## Features

- **Customer Management**: Create and manage customer information.
- **Account Management**: Handle customer accounts and balances.
- **Policy Management**: Issue and manage insurance policies.
- **Payment Processing**: Process payments related to policies.
- **Claim Processing**: Submit and track insurance claims.
- **Logging and Monitoring**: Utilize logging and monitoring utilities for application health.
- **Defensive Programming**: Implement defensive programming practices to ensure application robustness.
- **Performance Testing**: Use JMeter for performance testing of the application.

## Getting Started

1. **Clone the repository**:
   ```
   git clone <repository-url>
   cd car-insurer
   ```

2. **Build the project**:
   ```
   mvn clean install
   ```

3. **Run the application**:
   ```
   mvn spring-boot:run
   ```

4. **Access the application**: The application will be available at `http://localhost:8080`.

## Testing

Unit tests are included in the project to ensure the functionality of various services and entities. You can run the tests using:
```
mvn test
```

## Performance Testing

A JMeter test plan is provided in the `src/main/java/com/insurer/performance` directory. You can run the JMeter tests to evaluate the performance of the application.

## License

This project is licensed under the MIT License. See the LICENSE file for details.