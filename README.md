🚀 CodeAlpha DevOps Internship – Task 3

☕ Java Application Using Gradle & Jenkins CI Pipeline

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk" />
  <img src="https://img.shields.io/badge/Gradle-8.14.3-02303A?logo=gradle" />
  <img src="https://img.shields.io/badge/Jenkins-CI%20Pipeline-D24939?logo=jenkins" />
  <img src="https://img.shields.io/badge/JUnit-Testing-25A162" />
  <img src="https://img.shields.io/badge/Build-Successful-brightgreen" />
</p><p align="center">
  **BUILD | TEST | PACKAGE | AUTOMATE**
</p>---

📌 1. Project Overview

This project demonstrates the development of a Java application using Java 21 and Gradle, integrated with a Jenkins Continuous Integration (CI) Pipeline.

The main objective is to automate the application build, testing, and packaging process using industry-relevant DevOps tools.

⭐ 2. Project Highlights

- ✅ Java Application Development: Developed a Java application using Java 21.
- ✅ Gradle Build Automation: Configured Gradle 8.14.3 for project builds.
- ✅ Automated Testing: Executed unit tests using JUnit.
- ✅ JAR Packaging: Generated the application JAR file.
- ✅ Jenkins Integration: Created a Jenkins CI pipeline.
- ✅ Pipeline Automation: Configured Build, Test, and Package stages.
- ✅ Gradle Wrapper: Used Gradle Wrapper for consistent execution.
- ✅ GitHub Repository: Uploaded project source code to GitHub.
- ✅ Successful Execution: Jenkins pipeline completed successfully.

🛠️ 3. Technologies & Tools

Technology| Purpose
Java 21| Application Development
Gradle 8.14.3| Build Automation
Jenkins| CI Pipeline
JUnit Jupiter| Unit Testing
Ubuntu Linux| Development Environment
Git & GitHub| Version Control
JAR| Application Packaging

🏗️ 4. Project Architecture

             DEVELOPER
                 |
                 v
          JAVA SOURCE CODE
                 |
                 v
           GRADLE WRAPPER
                 |
        +--------+--------+
        |        |        |
        v        v        v
      BUILD     TEST    PACKAGE
        |        |        |
        v        v        v
     COMPILE   JUNIT    JAR FILE
        |        |        |
        +--------+--------+
                 |
                 v
          JENKINS CI PIPELINE
                 |
                 v
          SUCCESSFUL BUILD

📁 5. Project Structure

CodeAlpha_Java_Gradle/
│
├── app/
│   ├── src/
│   │   ├── main/java/org/example/App.java
│   │   └── test/java/org/example/AppTest.java
│   │
│   └── build.gradle.kts
│
├── gradle/
│   └── wrapper/
│
├── Jenkinsfile
├── gradlew
├── gradlew.bat
├── settings.gradle.kts
├── gradle.properties
└── README.md

⚙️ 6. Java Application Configuration

File: "App.java"

package org.example;

public class App {

    public String getGreeting() {
        return "Welcome to CodeAlpha Java Gradle Application!";
    }

    public static void main(String[] args) {
        App app = new App();

        System.out.println("================================");
        System.out.println(app.getGreeting());
        System.out.println("================================");
        System.out.println("Java Version : 21");
        System.out.println("Build Tool   : Gradle");
        System.out.println("Status       : Running Successfully!");
    }
}

🚀 7. How to Run the Project

Follow these steps to clone, build, test, and run the Java application.

Step 1: Clone GitHub Repository

Copy & Paste:

git clone https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline.git

Step 2: Navigate to Project Directory

Copy & Paste:

cd CodeAlpha-Java-Gradle-Pipeline

Step 3: Check Java Version

Copy & Paste:

java -version

Requirement: Java 21

Step 4: Check Gradle Version

Copy & Paste:

./gradlew --version

Requirement: Gradle Wrapper 8.14.3

Step 5: Build the Project

Copy & Paste:

./gradlew clean build

Expected Result: BUILD SUCCESSFUL

Step 6: Run the Application

Copy & Paste:

./gradlew run

Expected Output:

================================
Welcome to CodeAlpha Java Gradle Application!
================================
Java Version : 21
Build Tool   : Gradle
Status       : Running Successfully!

Step 7: Execute Unit Tests

Copy & Paste:

./gradlew test

Expected Result: BUILD SUCCESSFUL

Step 8: Generate JAR File

Copy & Paste:

./gradlew jar

Step 9: View Generated JAR File

Copy & Paste:

ls -lh app/build/libs/

Note: Linux/Ubuntu users can use "./gradlew". Windows Command Prompt users can use "gradlew.bat".

🔧 8. Gradle Build & Execution Commands

Command| Description
"./gradlew clean"| Removes previous build files
"./gradlew build"| Builds the application
"./gradlew run"| Runs the Java application
"./gradlew test"| Executes unit tests
"./gradlew jar"| Generates JAR file
"./gradlew dependencies"| Displays dependencies

📦 9. JAR Packaging & Build Artifacts

Gradle generates the JAR file after successful packaging.

Build Artifact Location:

app/build/libs/

Important: The JAR file contains the compiled application classes and project resources.

🔄 10. Jenkins CI Pipeline Integration

Jenkins automates the Java Gradle build workflow through the following stages:

Pipeline Stage| Description
Checkout| Pipeline initialization
Build| Executes Gradle clean build
Test| Executes JUnit tests
Package| Generates JAR artifact

Jenkinsfile Configuration

pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Starting CodeAlpha Java Gradle Project'
            }
        }

        stage('Build') {
            steps {
                dir('/var/lib/jenkins/CodeAlpha_Java_Gradle') {
                    sh './gradlew clean build'
                }
            }
        }

        stage('Test') {
            steps {
                dir('/var/lib/jenkins/CodeAlpha_Java_Gradle') {
                    sh './gradlew test'
                }
            }
        }

        stage('Package') {
            steps {
                dir('/var/lib/jenkins/CodeAlpha_Java_Gradle') {
                    sh './gradlew jar'
                }
            }
        }
    }

    post {
        success {
            echo 'CodeAlpha Java Gradle Pipeline Successful!'
        }
        failure {
            echo 'Pipeline Failed!'
        }
    }
}

<text>Pipeline Status: Successfully executed Build, Test, and Package stages.</text>

Note: The Checkout stage currently performs pipeline initialization only. GitHub SCM checkout is not configured; the pipeline uses the local Jenkins project directory.

📊 11. Testing & Verification

The following operations were successfully completed:

- ✅ Gradle Build: Successful
- ✅ Java Application: Executed successfully
- ✅ JUnit Testing: Tests executed successfully
- ✅ JAR Packaging: Completed successfully
- ✅ Dependencies: Inspected successfully
- ✅ Jenkins Pipeline: Successful execution

🧰 12. Troubleshooting & Problem Solving

Issue| Solution
Jenkins Permission Denied| Configured Jenkins project directory ownership
Gradle Task Not Found| Used project Gradle Wrapper
Jenkins Build Failure| Updated commands to "./gradlew"
Project Access Issue| Moved project to Jenkins-accessible directory

🔐 13. Build Automation Best Practices

- Gradle Wrapper: Use the project wrapper for consistent builds.
- Unit Testing: Execute tests before packaging.
- Version Control: Maintain source code using Git and GitHub.
- Pipeline Automation: Automate repetitive build operations.
- Build Verification: Review Jenkins console logs.
- Project Structure: Keep source code and configuration organized.

📸 14. Project Screenshots

The following screenshots demonstrate project execution and Jenkins pipeline results.

No.| Screenshot| Description
1| Gradle-Build-Success.png| Successful Gradle Build
2| Java-Application-Output.png| Java Application Output
3| JUnit-Test-Success.png| JUnit Test Results
4| Gradle-JAR-Build.png| JAR Packaging
5| Gradle-JAR-File.png| Generated JAR File
6| Gradle-Dependencies.png| Gradle Dependencies
7| Jenkins-Dashboard.png| Jenkins Dashboard
8| Jenkins-Pipeline-Success.png| Pipeline Success
9| Jenkins-Console-Success.png| Jenkins Console Output

Screenshot Folder Structure

screenshots/
├── Gradle-Build-Success.png
├── Java-Application-Output.png
├── JUnit-Test-Success.png
├── Gradle-JAR-Build.png
├── Gradle-JAR-File.png
├── Gradle-Dependencies.png
├── Jenkins-Dashboard.png
├── Jenkins-Pipeline-Success.png
└── Jenkins-Console-Success.png

🎓 15. Learning Outcomes

Through this project, I gained practical experience in:

- Java Development
- Gradle Build Automation
- JUnit Unit Testing
- JAR Packaging
- Jenkins CI Pipeline
- Linux Environment
- Git & GitHub
- Build Troubleshooting
- DevOps Automation Workflow

👨‍💻 16. About the Developer

Shubham Asalkar

BSc Computer Science | DevOps & AWS Cloud Enthusiast

- GitHub: https://github.com/shubhamasalkar02
- LinkedIn: https://www.linkedin.com/in/shubham-asalkar-223281285/
- Project Repository: https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline

---

<p align="center">
  **Built with Java, Gradle & Jenkins 🚀**
  <br>
  CodeAlpha DevOps Internship – Task 3
</p>
