# 🚀 CodeAlpha DevOps Internship Project

# ☕ Java Application Using Gradle & Jenkins CI Pipeline

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Gradle-8.14.3-02303A?logo=gradle&logoColor=white" />
  <img src="https://img.shields.io/badge/Jenkins-CI%20Pipeline-D24939?logo=jenkins&logoColor=white" />
  <img src="https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white" />
</p>

## 📌 Project Overview

This project demonstrates how to build, test, and package a Java application using **Gradle** and automate the build workflow using **Jenkins CI Pipeline**.

It focuses on build automation, unit testing, JAR packaging, and essential DevOps practices.

## 🛠️ Technologies Used

- Java 21
- Gradle 8.14.3
- Jenkins
- JUnit 5
- Git & GitHub
- Ubuntu Linux
- VS Code

## 🏗️ Project Architecture

```text
       Java Source Code
              |
              v
         Gradle Build
              |
       +------+------+
       |      |      |
       v      v      v
     Build   Test  Package
       |      |      |
       +------+------+
              |
              v
        Jenkins CI
              |
              v
       Pipeline Result
```

## 📂 Project Structure

```text
CodeAlpha-Java-Gradle-Pipeline/
|
|-- app/
|   |-- src/
|   |   |-- main/java/
|   |   |-- test/java/
|   |
|   |-- build.gradle.kts
|
|-- gradle/
|   |-- wrapper/
|
|-- Jenkinsfile
|-- gradlew
|-- gradlew.bat
|-- settings.gradle.kts
|-- gradle.properties
|-- README.md
```

## ⚙️ Project Implementation

### 1. Clone Repository

```bash
git clone https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline.git
```

### 2. Navigate to Project

```bash
cd CodeAlpha-Java-Gradle-Pipeline
```

### 3. Verify Gradle

```bash
./gradlew --version
```

### 4. Build Java Application

```bash
./gradlew clean build
```

### 5. Run Application

```bash
./gradlew :app:run
```

### 6. Execute Unit Tests

```bash
./gradlew :app:test
```

### 7. Generate JAR File

```bash
./gradlew :app:jar
```

### 8. Verify Build Artifacts

```bash
ls app/build/libs/
```

## 🔄 Jenkins CI Pipeline

The Jenkins pipeline automates the Java Gradle build workflow.

**Pipeline Stages:**

1. Checkout
2. Build
3. Test
4. Package

**Expected Pipeline Result:**

```text
Build       SUCCESS
Test        SUCCESS
Package     SUCCESS

Finished: SUCCESS
```

**Note:** The current Jenkinsfile initializes the Checkout stage using an echo statement. Actual source-code checkout must be configured in Jenkins or added to the Jenkinsfile.

## 📸 Project Screenshots

### 1. Java Application Output
![Java Application](screenshots/Application-Output.png)

### 2. Gradle Build Success
![Gradle Build](screenshots/Build-Successfull.png)

### 3. JUnit Test Success
![JUnit Test](screenshots/Test-Successful.png)

### 4. JAR File Generation
![JAR File](screenshots/JAR-File.png)

### 5. Jenkins Console Output
![Jenkins Console](screenshots/Jenkins-Console-Success.png)

### 6. Jenkins Dashboard
![Jenkins Dashboard](screenshots/Jenkins-Dashboard.png)

### 7. Jenkins Pipeline Success
![Jenkins Pipeline](screenshots/Jenkins-Pipeline-Success.png)



## 🎯 Learning Outcomes

- Understanding Java application development.
- Working with Gradle build automation.
- Implementing JUnit unit testing.
- Generating JAR build artifacts.
- Configuring Jenkins CI pipelines.
- Understanding DevOps automation workflows.
- Managing projects using Git and GitHub.

## 🔍 Troubleshooting

### Gradle Permission Denied

```bash
chmod +x gradlew
```

### Clean Build

```bash
./gradlew clean build
```

### Check Generated JAR

```bash
ls app/build/libs/
```

### Check Gradle Version

```bash
./gradlew --version
```

## 💡 Key Highlights

- Successfully developed a Java application using Gradle.
- Implemented automated unit testing with JUnit.
- Generated Java JAR build artifacts.
- Configured Jenkins CI Pipeline stages.
- Practiced build automation in a Linux environment.

## 👨‍💻 Internship Details

**Organization:** CodeAlpha

**Role:** DevOps Intern

**Project:** Java Application Using Gradle & Jenkins CI Pipeline

**Internship Mode:** Virtual / Remote

## 🚀 Future Improvements

- Configure automated GitHub checkout.
- Integrate GitHub Webhooks.
- Publish JUnit reports in Jenkins.
- Archive JAR artifacts.
- Extend CI workflow towards AWS deployment.

## 👨‍🎓 Author

**Shubham Asalkar**

**GitHub:** https://github.com/shubhamasalkar02

**LinkedIn:** https://www.linkedin.com/in/shubham-asalkar-223281285/

**Project Repository:**

https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline

---

<p align="center">
  ⭐ Built with Java, Gradle & Jenkins
  <br/>
  🚀 CodeAlpha DevOps Internship
</p>
