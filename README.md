🚀 CodeAlpha DevOps Internship Project

Java Application using Gradle & Jenkins CI Pipeline

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Gradle-8.14.3-02303A?style=for-the-badge&logo=gradle" />
  <img src="https://img.shields.io/badge/Jenkins-CI%20Pipeline-D24939?style=for-the-badge&logo=jenkins" />
  <img src="https://img.shields.io/badge/JUnit-Testing-25A162?style=for-the-badge&logo=junit5" />
  <img src="https://img.shields.io/badge/Build-Success-brightgreen?style=for-the-badge" />
</p>📌 Project Overview

This project was developed as part of the CodeAlpha DevOps Internship.

The objective of this project is to develop a Java application using Gradle as the build automation tool and integrate Jenkins to automate the build, testing, and packaging process.

The project demonstrates practical implementation of Java development, Gradle build automation, JUnit testing, JAR generation, and Jenkins Continuous Integration (CI).

The application displays a custom welcome message along with Java version, build tool information, and execution status.

🛠️ Technologies Used

Technology| Purpose
Java 21| Application Development
Gradle 8.14.3| Build Automation
Jenkins| CI Pipeline Automation
JUnit 5| Unit Testing
Git| Version Control
GitHub| Source Code Management
Ubuntu WSL| Development Environment

🏗️ Project Architecture

The project follows a simple Java application build and CI automation workflow.

       Java Source Code
              |
              ▼
       Gradle Build Tool
              |
       ┌──────┴──────┐
       ▼             ▼
   Unit Testing   Application
    (JUnit)        Build
       |             |
       └──────┬──────┘
              |
              ▼
         JAR Packaging
              |
              ▼
       Jenkins CI Pipeline
              |
              ▼
       Successful Build

📂 Project Structure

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
├── gradlew
├── gradlew.bat
├── Jenkinsfile
├── gradle.properties
├── settings.gradle.kts
├── .gitignore
└── README.md

⚙️ Project Implementation

1. Java Application Development

Created a Java application with a custom greeting message and application details.

Application Output:

================================
Welcome to CodeAlpha Java Gradle Application!
================================
Java Version : 21
Build Tool   : Gradle
Status       : Running Successfully!

2. Gradle Build Automation

Used Gradle to automate the compilation and build process.

Build Command:

./gradlew clean build

This command cleans previous build files, compiles the application, executes tests, and generates build outputs.

3. Unit Testing using JUnit

Implemented unit testing using JUnit to verify application functionality.

Test Command:

./gradlew test

4. JAR Packaging

Generated the Java application JAR file using Gradle.

Command:

./gradlew jar

The generated JAR file is available inside:

app/build/libs/

5. Dependency Management

Used Gradle dependency management to inspect project dependencies.

Command:

./gradlew dependencies

🔄 Jenkins CI Pipeline

Integrated Jenkins to automate the Java application build workflow.

The pipeline contains the following stages:

Stage| Description
Checkout| Pipeline initialization
Build| Gradle clean build
Test| JUnit test execution
Package| JAR generation

Pipeline Execution Flow:

       Jenkins Pipeline
              |
              ▼
          Checkout
              |
              ▼
            Build
              |
              ▼
             Test
              |
              ▼
           Package
              |
              ▼
       BUILD SUCCESSFUL

Final Pipeline Status: SUCCESS ✅

All four pipeline stages completed successfully.

📸 Project Screenshots

Screenshots will demonstrate the Java application, Gradle build process, testing, packaging, and Jenkins pipeline execution.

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

🛠️ Troubleshooting

During Jenkins integration, permission and Gradle configuration issues were encountered.

Issue 1: Jenkins Permission Denied

- Jenkins service user could not access the project directory.
- Resolved by configuring project ownership and permissions for the Jenkins user.

Issue 2: Gradle Task Not Found

- Jenkins initially used a different Gradle installation.
- Resolved by using the project's Gradle Wrapper ("./gradlew").

Result: Jenkins successfully executed the build, test, and packaging stages.

⭐ Key Highlights

- Developed a Java 21 application.
- Implemented Gradle build automation.
- Executed unit tests using JUnit.
- Generated an application JAR package.
- Integrated Jenkins for CI automation.
- Successfully executed all four Jenkins pipeline stages.
- Managed project source code using Git and GitHub.

🎓 Internship Details

Internship: CodeAlpha DevOps Internship
Project: Java Application using Gradle
Domain: DevOps & Build Automation

🚀 Future Improvements

- Configure Jenkins Pipeline directly from GitHub SCM.
- Implement GitHub Webhooks for automatic builds.
- Add automated code quality and security checks.
- Extend the pipeline with automated deployment.

👨‍💻 Author

Shubham Asalkar

GitHub: "shubhamasalkar02" (https://github.com/shubhamasalkar02)

Project Repository: "CodeAlpha-Java-Gradle-Pipeline" (https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline)

LinkedIn: "Connect with me" (https://www.linkedin.com/in/shubham-asalkar-223281285/)

---

<p align="center">
  ⭐ If you find this project useful, consider giving it a star!
</p><p align="center">
  **Built with Java, Gradle & Jenkins | CodeAlpha DevOps Internship**
</p>
