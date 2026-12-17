CodeAlpha Java Application using Gradle

Project Overview

This project demonstrates the development, build automation, testing, and packaging of a Java application using Gradle. It also integrates Jenkins to automate the CI pipeline.

Technologies Used

- Java 21
- Gradle 8.14.3
- Jenkins
- JUnit 5
- Git & GitHub
- Ubuntu Linux

Project Features

- Java application development
- Gradle build automation
- Unit testing using JUnit
- JAR packaging
- Jenkins CI pipeline integration
- Automated build, test, and package stages

Application Output

================================
Welcome to CodeAlpha Java Gradle Application!
================================
Java Version : 21
Build Tool   : Gradle
Status       : Running Successfully!

Gradle Commands

Build the project

./gradlew clean build

Run the application

./gradlew run

Execute unit tests

./gradlew test

Generate JAR

./gradlew jar

View dependencies

./gradlew dependencies

Jenkins CI Pipeline

The project uses a Jenkins Declarative Pipeline with four stages:

1. Checkout – Starts the project pipeline.
2. Build – Builds the Java application using Gradle.
3. Test – Executes JUnit tests.
4. Package – Generates the application JAR file.

Pipeline Result: SUCCESS

Project Structure

CodeAlpha_Java_Gradle/
├── app/
│   ├── build.gradle.kts
│   └── src/
├── gradle/
│   └── wrapper/
├── gradlew
├── gradlew.bat
├── Jenkinsfile
├── gradle.properties
├── settings.gradle.kts
└── README.md

Learning Outcomes

- Java application development
- Gradle build automation
- JUnit testing
- JAR packaging
- Jenkins CI pipeline implementation
- Linux command-line operations

Author

Shubham Asalkar

GitHub: https://github.com/shubhamasalkar02

Internship

CodeAlpha – DevOps Internship

---

⭐ This project was completed as part of the CodeAlpha DevOps Internship.
