# Spring Autowiring Demo - SKILL5

## Overview
Demonstrates Spring IoC and @Autowired dependency injection. Student bean autowires Certification bean via constructor.

## Prerequisites
- Java 17+
- Maven 3.8+

## Run the Demo
```bash
mvn clean compile exec:java -Dexec.mainClass="com.example.skill5.DemoApp"
```

Expected output:
```
Student details: Student{id=1, name='John Doe', gender='Male', certification=Certification{id=0, name='null', dateOfCompletion='null'}}
Certification injected via @Autowired: Certification{id=0, name='null', dateOfCompletion='null'}
```

Note: Certification defaults are used; Spring manages beans via @Component and @ComponentScan.

## Project Structure
```
.
├── pom.xml
├── src/main/java/com/example/skill5/
│   ├── config/AppConfig.java
│   ├── model/
│   │   ├── Certification.java
│   │   └── Student.java
│   └── DemoApp.java
└── README.md
```

