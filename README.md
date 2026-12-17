🚀 CodeAlpha DevOps Internship – Task 3

☕ Java Application Using Gradle & Jenkins CI Pipeline

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Gradle-Build_Automation-02303A?logo=gradle&logoColor=white" />
  <img src="https://img.shields.io/badge/Jenkins-CI_Pipeline-D24939?logo=jenkins&logoColor=white" />
  <img src="https://img.shields.io/badge/JUnit-Testing-25A162?logo=junit5&logoColor=white" />
  <img src="https://img.shields.io/badge/CodeAlpha-DevOps_Internship-blue" />
</p><p align="center">
  <b>Develop | Build | Test | Package | Automate</b>
</p>---

📌 1. Project Overview

This project demonstrates how to develop, build, test, and package a Java application using Gradle as the build automation tool.

The project also integrates Jenkins to automate the application build, unit testing, and JAR packaging process through a CI pipeline.

The application displays a custom welcome message along with Java version, build tool information, and execution status.

Internship: CodeAlpha – DevOps Internship
Task: Task 3 – Java Application Using Gradle
Project Type: Hands-on DevOps & Build Automation Project
Author: Shubham Asalkar

---

⭐ 2. Project Highlights

- ☕ Developed a Java application using Java 21.
- ⚙️ Configured Gradle for build automation.
- 🧪 Executed unit tests using JUnit.
- 📦 Generated an executable application JAR package.
- 📚 Managed project dependencies using Gradle.
- 🔄 Integrated Jenkins Declarative Pipeline.
- 🏗️ Automated Build, Test, and Package stages.
- ✅ Successfully executed the Jenkins CI pipeline.

---

🛠️ 3. Technologies & Tools

Technology| Purpose
Java 21| Application Development
Gradle 8.14.3| Build Automation
Jenkins| CI Pipeline Automation
JUnit 5| Unit Testing
Git| Version Control
GitHub| Source Code Hosting
Ubuntu WSL| Linux Development Environment

---

🏗️ 4. Project Architecture

             Developer
                 |
                 v
           Java Source Code
                 |
                 v
           Gradle Build Tool
                 |
        +--------+--------+
        |        |        |
        v        v        v
      Build    Testing  Dependencies
        |      (JUnit)     |
        +--------+--------+
                 |
                 v
            JAR Packaging
                 |
                 v
          Jenkins CI Pipeline
                 |
          +------+------+------+
          |      |      |      |
          v      v      v      v
       Checkout Build  Test  Package
                 |
                 v
          BUILD SUCCESSFUL

---

📁 5. Project Structure

CodeAlpha_Java_Gradle/
│
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   └── java/
│   │   │       └── org/example/
│   │   │           └── App.java
│   │   │
│   │   └── test/
│   │       └── java/
│   │           └── org/example/
│   │               └── AppTest.java
│   │
│   └── build.gradle.kts
│
├── gradle/
│   └── wrapper/
│
├── Jenkinsfile
├── gradlew
├── gradlew.bat
├── gradle.properties
├── settings.gradle.kts
├── .gitattributes
├── .gitignore
└── README.md

---

⚙️ 6. Java Application Configuration

Created a Java application with a custom greeting method and application information.

Application Output

================================
Welcome to CodeAlpha Java Gradle Application!
================================
Java Version : 21
Build Tool   : Gradle
Status       : Running Successfully!

Application Features

- Custom welcome message.
- Java version information.
- Gradle build tool information.
- Successful execution status.

---

🚀 7. Gradle Build & Execution

Step 1: Check Gradle Version

./gradlew --version

Step 2: Build the Application

./gradlew clean build

Step 3: Run the Java Application

./gradlew run

Step 4: Execute Unit Tests

./gradlew test

Step 5: Generate JAR Package

./gradlew jar

Step 6: View Generated JAR File

ls -lh app/build/libs/

Step 7: View Project Dependencies

./gradlew dependencies

---

📦 8. JAR Packaging & Build Artifacts

Gradle generates the Java application JAR file after successful compilation and packaging.

Generated Artifact Location:

app/build/libs/

The generated JAR can be used as a packaged application artifact.

---

🔄 9. Jenkins CI Pipeline Integration

Integrated Jenkins to automate the Gradle build workflow.

Jenkins Pipeline Stages

Stage| Description
Checkout| Pipeline initialization
Build| Executes Gradle clean build
Test| Executes JUnit unit tests
Package| Generates the JAR package

Jenkins Pipeline Execution Flow

          Jenkins Dashboard
                 |
                 v
          Pipeline Started
                 |
                 v
              Checkout
                 |
                 v
               Build
                 |
                 v
                Test
                 |
                 v
              Package
                 |
                 v
          BUILD SUCCESSFUL

Jenkins Pipeline Result

- ✅ Checkout – Successful
- ✅ Build – Successful
- ✅ Test – Successful
- ✅ Package – Successful

Final Status: SUCCESS

---

🧪 10. Testing & Verification

The project was verified using Gradle commands and Jenkins pipeline execution.

Test| Command| Expected Result
Gradle Build| "./gradlew clean build"| BUILD SUCCESSFUL
Application Run| "./gradlew run"| Application Output
Unit Testing| "./gradlew test"| Tests Passed
JAR Packaging| "./gradlew jar"| JAR Generated
Dependencies| "./gradlew dependencies"| Dependency Report

---

🛠️ 11. Troubleshooting & Problem Solving

During Jenkins integration, some configuration and permission issues were encountered and resolved.

Issue 1: Jenkins Permission Denied

Problem: Jenkins could not access the project directory and create temporary files.

Solution: Configured project directory ownership for the Jenkins service user and moved the project into the Jenkins-accessible directory.

Issue 2: Gradle Task Not Found

Problem: Jenkins used a different Gradle installation instead of the project's configured Gradle version.

Solution: Used the project's Gradle Wrapper ("./gradlew") to execute the build, test, and packaging commands.

Final Result: Jenkins successfully executed all four pipeline stages.

---

🔐 12. Build Automation Best Practices

- ✅ Use Gradle Wrapper for consistent Gradle versions.
- ✅ Maintain a structured Java project layout.
- ✅ Use unit tests to verify application functionality.
- ✅ Keep build configuration under version control.
- ✅ Automate repetitive build and testing tasks.
- ✅ Use Jenkins to standardize CI execution.
- ✅ Exclude temporary build files and local caches from Git.

---

📸 13. Project Screenshots

The following screenshots demonstrate the Gradle build, application execution, testing, packaging, dependency management, and Jenkins CI pipeline.

1. Gradle Build Success

"Gradle Build Success" (screenshots/Gradle-Build-Success.png)

2. Java Application Output

"Java Application Output" (screenshots/Java-Application-Output.png)

3. JUnit Test Success

"JUnit Test Success" (screenshots/JUnit-Test-Success.png)

4. Gradle JAR Build

"Gradle JAR Build" (screenshots/Gradle-JAR-Build.png)

5. Generated JAR File

"Gradle JAR File" (screenshots/Gradle-JAR-File.png)

6. Gradle Dependencies

"Gradle Dependencies" (screenshots/Gradle-Dependencies.png)

7. Jenkins Dashboard

"Jenkins Dashboard" (screenshots/Jenkins-Dashboard.png)

8. Jenkins Pipeline Success

"Jenkins Pipeline Success" (screenshots/Jenkins-Pipeline-Success.png)

9. Jenkins Console Output

"Jenkins Console Success" (screenshots/Jenkins-Console-Success.png)

---

🎓 14. Learning Outcomes

Through this hands-on project, I gained practical experience in:

- Java application development using Java 21.
- Gradle build automation and dependency management.
- Unit testing using JUnit.
- JAR packaging and build artifacts.
- Jenkins Declarative Pipeline configuration.
- CI automation using Jenkins and Gradle Wrapper.
- Linux permissions and troubleshooting.
- Git and GitHub version control.

---

👨‍💻 15. About the Developer

Shubham Asalkar

🎓 B.Sc. Computer Science
☁️ DevOps & AWS Cloud Enthusiast
🚀 Aspiring DevOps Engineer

Internship: CodeAlpha – DevOps Internship
Project: Task 3 – Java Application Using Gradle

GitHub: "shubhamasalkar02" (https://github.com/shubhamasalkar02)

Project Repository: "CodeAlpha-Java-Gradle-Pipeline" (https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline)

LinkedIn: "Connect with me" (https://www.linkedin.com/in/shubham-asalkar-223281285/)

---

<p align="center">
  ⭐ Built as a hands-on Java & DevOps learning project ⭐
</p><p align="center">
  <b>Develop | Automate | Test | Deliver</b>
</p>
