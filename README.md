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
│
├── Screenshots/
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
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
│
├── .gitattributes
├── .gitignore
├── Jenkinsfile
├── README.md
├── gradle.properties
├── gradlew
├── gradlew.bat
└── settings.gradle.kts
```

## ⚙️ Project Implementation

### Step 1: Clone Repository

```bash
git clone https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline.git
```

### Step 2: Navigate to Project

```bash
cd CodeAlpha-Java-Gradle-Pipeline
```

### Step 3: Verify Java

```bash
java -version
```

### Step 4: Build the Project

```bash
./gradlew clean build
```

**Expected Output:**
```text
BUILD SUCCESSFUL
```

### Step 5: Run Unit Tests

```bash
./gradlew test
```

**Expected Output:**
```text
BUILD SUCCESSFUL
```

### Step 6: Generate JAR File

```bash
./gradlew jar
```

### Step 7: Verify JAR File

```bash
ls -lh app/build/libs/
```

### Step 8: Run Jenkins Pipeline

1. Open Jenkins: `http://localhost:8080`
2. Select **CodeAlpha-Java-Gradle-Pipeline**.
3. Click **Build Now**.
4. Open **Console Output**.
5. Verify the pipeline execution status.

**Expected Result:** Gradle Build, Unit Tests and JAR Packaging completed successfully.

## 📸 Project Screenshots

### 1. Java Application Output
![Java Application](Screenshots/Application_Output.png)

### 2. Gradle Build Success
![Gradle Build](Screenshots/Build_Successfull.png)

### 3. JUnit Test Success
![JUnit Test](Screenshots/Test-Successful.png)

### 4. JAR File Generation
![JAR File](Screenshots/JAR-File.png)

### 5. Jenkins Console Output
![Jenkins Console](Screenshots/Jenkins-Console-Success.png)

### 6. Jenkins Dashboard
![Jenkins Dashboard](Screenshots/Jenkins-Dashboard.png)

### 7. Jenkins Pipeline Success
![Jenkins Pipeline](Screenshots/Jenkins-Pipeline-Success.png)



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
