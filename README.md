
# 🚀 CodeAlpha DevOps Internship – Task 3

## ☕ Java Application Using Gradle & Jenkins CI Pipeline

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Gradle-8.14.3-02303A?logo=gradle&logoColor=white" />
  <img src="https://img.shields.io/badge/Jenkins-CI%20Pipeline-D24939?logo=jenkins&logoColor=white" />
  <img src="https://img.shields.io/badge/JUnit-Testing-25A162" />
  <img src="https://img.shields.io/badge/Build-Successful-brightgreen" />
</p><p align="center">
  **BUILD • TEST • PACKAGE • AUTOMATE**
</p>---

## 📌 1. PROJECT OVERVIEW

This project demonstrates the development of a Java application using Java 21 and Gradle, integrated with a Jenkins Continuous Integration (CI) Pipeline.

The project focuses on automating the software build process, executing unit tests, generating JAR artifacts, and managing the CI workflow using Jenkins.

Main Objective: To gain practical experience in Java build automation and Jenkins CI pipeline implementation using DevOps tools.

---

## ⭐ 2. PROJECT HIGHLIGHTS

- ✅ Java 21 Application: Developed a Java application with a structured project layout.
- ✅ Gradle 8.14.3: Configured Gradle for application build automation.
- ✅ JUnit Testing: Executed automated unit tests.
- ✅ JAR Packaging: Generated the application JAR artifact.
- ✅ Jenkins Integration: Configured a Jenkins pipeline.
- ✅ CI Automation: Implemented Build, Test, and Package stages.
- ✅ Gradle Wrapper: Used the wrapper for consistent Gradle execution.
- ✅ Linux Environment: Worked with Ubuntu and Jenkins.
- ✅ GitHub: Uploaded and maintained the project source code.
- ✅ Successful Pipeline: Verified successful Jenkins pipeline execution.

---

## 🛠️ 3. TECHNOLOGIES & TOOLS

Technology| Purpose
Java 21| Application Development
Gradle 8.14.3| Build Automation
Jenkins| CI Pipeline Automation
JUnit Jupiter| Unit Testing
Ubuntu Linux| Development Environment
Git| Version Control
GitHub| Source Code Hosting
JAR| Application Packaging

---

## 🏗️ 4. PROJECT ARCHITECTURE

                  DEVELOPER
                      |
                      v
               JAVA SOURCE CODE
                      |
                      v
                GRADLE WRAPPER
                      |
          +-----------+-----------+
          |           |           |
          v           v           v
        BUILD        TEST      PACKAGE
          |           |           |
          v           v           v
       COMPILE      JUNIT      JAR FILE
          |           |           |
          +-----------+-----------+
                      |
                      v
              JENKINS CI PIPELINE
                      |
                      v
               BUILD SUCCESSFUL

---

## 📁 5. PROJECT STRUCTURE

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
├── settings.gradle.kts
├── gradle.properties
└── README.md

---

## ⚙️ 6. JAVA APPLICATION CONFIGURATION

Application File: "App.java"

The Java application displays a welcome message, Java version, build tool, and execution status.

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

---

## 🚀 7. HOW TO RUN THE PROJECT

Follow these steps to clone, configure, build, test, and run the application.

### STEP 1: Clone the GitHub Repository

Copy & Paste Command:

git clone https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline.git

### STEP 2: Navigate to the Project Directory

Copy & Paste Command:

cd CodeAlpha-Java-Gradle-Pipeline

### STEP 3: Verify Java Installation

Copy & Paste Command:

java -version

Expected Output (version information):

openjdk version "21..."

Requirement: Java 21

### STEP 4: Verify Gradle Wrapper

Copy & Paste Command:

./gradlew --version

Expected Output:

Gradle 8.14.3

### STEP 5: Clean and Build the Project

Copy & Paste Command:

./gradlew clean build

Expected Output:

BUILD SUCCESSFUL

### STEP 6: Run the Java Application

Copy & Paste Command:

./gradlew run

Expected Output:

================================
Welcome to CodeAlpha Java Gradle Application!
================================
Java Version : 21
Build Tool   : Gradle
Status       : Running Successfully!

STEP 7: Execute Unit Tests

Copy & Paste Command:

./gradlew test

Expected Output:

BUILD SUCCESSFUL

### STEP 8: Generate the JAR File

Copy & Paste Command:

./gradlew jar

Expected Output:

BUILD SUCCESSFUL

### STEP 9: Verify the Generated JAR File

Copy & Paste Command:

ls -lh app/build/libs/

Expected Result:

app/build/libs/
    CodeAlphaJavaGradle.jar

Note: The exact JAR filename depends on the project's Gradle configuration.

Platform Note:

- Ubuntu/Linux: Use "./gradlew".
- Windows Command Prompt: Use "gradlew.bat".
- Java Requirement: Java 21.

---

## 🔧 8. GRADLE BUILD & EXECUTION COMMANDS

Command| Description
"./gradlew clean"| Removes previous build files
"./gradlew build"| Compiles and builds the project
"./gradlew run"| Runs the Java application
"./gradlew test"| Executes unit tests
"./gradlew jar"| Generates JAR file
"./gradlew dependencies"| Displays project dependencies

Important: The project uses the Gradle Wrapper to ensure consistent build execution.

---

## 📦 9. JAR PACKAGING & BUILD ARTIFACTS

Gradle generates the JAR artifact after successful compilation and packaging.

Build Artifact Directory:

app/build/libs/

Key Points:

- JAR Packaging: Packages compiled application classes.
- Build Output: Generated inside the Gradle build directory.
- Artifact Verification: Can be checked using the "ls" command.
- Purpose: Makes the application available as a packaged Java artifact.

---

## 🔄 10. JENKINS CI PIPELINE INTEGRATION

Jenkins is used to automate the Java Gradle build workflow.

Pipeline Stages

Stage| Description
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

Jenkins Pipeline Result

- ✅ Build Stage: Successful
- ✅ Test Stage: Successful
- ✅ Package Stage: Successful
- ✅ Final Pipeline Status: SUCCESS

Implementation Note: The Checkout stage currently performs pipeline initialization using an echo statement. GitHub SCM checkout is not configured in this version. Jenkins executes the project from its configured local directory.

---

## 📊 11. TESTING & VERIFICATION

The following operations were executed and verified:

Test| Result
Gradle Build| Successful
Java Application Execution| Successful
JUnit Unit Testing| Successful
JAR Packaging| Successful
Dependency Verification| Completed
Jenkins Pipeline| Successful

---

## 🧰 12. TROUBLESHOOTING & PROBLEM SOLVING

Issue| Solution
Jenkins Permission Denied| Configured Jenkins project directory ownership
Gradle Task Not Found| Used the project's Gradle Wrapper
Jenkins Build Failure| Updated commands to use "./gradlew"
Project Access Issue| Moved project to a Jenkins-accessible directory

Key Learning: Troubleshooting Jenkins permissions and Gradle Wrapper execution helped improve practical CI pipeline implementation skills.

---

## 🔐 13. BUILD AUTOMATION BEST PRACTICES

- Use Gradle Wrapper: Maintain consistent Gradle versions.
- Automate Testing: Run unit tests before packaging.
- Version Control: Track changes using Git and GitHub.
- Pipeline Monitoring: Review Jenkins console output.
- Build Verification: Confirm successful build artifacts.
- Organized Structure: Maintain clean project directories.

---

## 📸 14. PROJECT SCREENSHOTS

The following screenshots demonstrate the development, execution, testing, packaging, and Jenkins pipeline results.

No.| Screenshot| Description
1| Gradle-Build-Success.png| Gradle Build Success
2| Java-Application-Output.png| Java Application Output
3| JUnit-Test-Success.png| JUnit Test Results
4| Gradle-JAR-Build.png| JAR Packaging
5| Gradle-JAR-File.png| Generated JAR Artifact
6| Gradle-Dependencies.png| Gradle Dependencies
7| Jenkins-Dashboard.png| Jenkins Dashboard
8| Jenkins-Pipeline-Success.png| Pipeline Success
9| Jenkins-Console-Success.png| Jenkins Console Output

Screenshot Directory Structure

screenshots/
│
├── Gradle-Build-Success.png
├── Java-Application-Output.png
├── JUnit-Test-Success.png
├── Gradle-JAR-Build.png
├── Gradle-JAR-File.png
├── Gradle-Dependencies.png
├── Jenkins-Dashboard.png
├── Jenkins-Pipeline-Success.png
└── Jenkins-Console-Success.png

Note: Upload the actual screenshot files into the "screenshots" directory using the exact filenames above. Add image references after uploading them.

---

## 🎓 15. LEARNING OUTCOMES

Through this project, I gained practical experience in:

- Java Application Development
- Gradle Build Automation
- Gradle Wrapper Configuration
- JUnit Unit Testing
- JAR Packaging
- Jenkins CI Pipeline
- Linux Environment Management
- Git & GitHub
- Build Troubleshooting
- DevOps Automation Workflow

---

## 👨‍💻 16. ABOUT THE DEVELOPER

Shubham Asalkar

BSc Computer Science | DevOps & AWS Cloud Enthusiast

GitHub Profile:
https://github.com/shubhamasalkar02

LinkedIn Profile:
https://www.linkedin.com/in/shubham-asalkar-223281285/

Project Repository:
https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline

---

<p align="center">
  **🚀 Built with Java, Gradle & Jenkins**
  <br>
  **CodeAlpha DevOps Internship – Task 3**
</p>
