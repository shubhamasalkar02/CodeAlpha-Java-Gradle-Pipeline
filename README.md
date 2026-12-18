# 🚀 CodeAlpha DevOps Internship Project

# ☕️ Java Application Using Gradle, Jenkins CI/CD & Docker

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk&logoColor=white" />
  <img src="https://img.shields.io/badge/Gradle-8.14.3-02303A?logo=gradle&logoColor=white" />
  <img src="https://img.shields.io/badge/Jenkins-CI%2FCD%20Pipeline-D24939?logo=jenkins&logoColor=white" />
  <img src="https://img.shields.io/badge/JUnit-5-25A162?logo=junit5&logoColor=white" />
  <img src="https://img.shields.io/badge/Docker-Containerization-2496ED?logo=docker&logoColor=white" />
</p>

## 📌 Project Overview

This project demonstrates how to build, test, and package a Java application using Gradle and automate the CI/CD workflow using Jenkins and Docker.

The pipeline automatically checks out the source code from GitHub, builds the Java application, executes unit tests, generates an executable JAR file, archives build artifacts, builds a Docker image, and runs the Java application inside a Docker container.

It focuses on build automation, unit testing, JAR packaging, Docker containerization, and essential DevOps practices.

## 🛠 Technologies Used

- Java 21
- Gradle 8.14.3
- Jenkins
- JUnit 5
- Docker
- Git & GitHub
- Ubuntu Linux (WSL)
- VS Code

## 🏗 Project Architecture

       Developer
           |
           v
       GitHub Repository
           |
           v
      Jenkins Pipeline
           |
           v
         Checkout
           |
           v
       Gradle Build
           |
      +----+----+
      |         |
      v         v
     Test     Build
      |         |
      +----+----+
           |
           v
       JAR Package
           |
           v
     Archive Artifacts
           |
           v
       Docker Build
           |
           v
       Docker Image
           |
           v
     Docker Container
           |
           v
     Java Application
           |
           v
      Pipeline Success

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
├── Dockerfile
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

Expected Output:

BUILD SUCCESSFUL

### Step 5: Run Unit Tests

```bash
./gradlew test
```

Expected Output:

BUILD SUCCESSFUL

### Step 6: Generate JAR File

```bash
./gradlew jar
```

### Step 7: Verify JAR File

```bash
ls -lh app/build/libs/
```

### Step 8: Run Java Application

```bash
java -jar app/build/libs/app.jar
```

Expected Output:

Welcome to codealpha java gradle application

### Step 9: Configure Dockerfile

The Dockerfile uses Eclipse Temurin Java 21 JRE as the base image.

```dockerfile
FROM eclipse-temurin:21-jre

WORKDIR /app

COPY app/build/libs/app.jar app.jar

EXPOSE 8080

CMD ["java", "-jar", "app.jar"]
```

### Step 10: Build Docker Image

```bash
docker build -t codealpha-java-gradle .
```

### Step 11: Run Docker Container

```bash
docker run --name codealpha-java-container codealpha-java-gradle
```

Expected Output:

Welcome to codealpha java gradle application

### Step 12: Verify Docker Container

```bash
docker ps -a
```

The container exits with status code 0 after the Java application completes successfully.

### Step 13: Run Jenkins CI/CD Pipeline

1. Open Jenkins: http://localhost:8080
2. Select CodeAlpha-Java-Gradle-Pipeline.
3. Click Build Now.
4. Open Console Output.
5. Verify all pipeline stages.

Expected Pipeline Stages:

- Checkout
- Build
- Test
- Package
- Archive Artifacts
- Docker Build
- Docker Deploy

Expected Result: All pipeline stages completed successfully.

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

### 8. Docker Image Build

![Docker Image](Screenshots/Docker-Image.png)

### 9. Docker Container Execution

![Docker Container](Screenshots/Docker-Container.png)

### 10. Docker Application Output

![Docker Application Output](Screenshots/Docker-Application-Output.png)

## 🎯 Learning Outcomes

- Understanding Java application development.
- Working with Gradle build automation.
- Implementing JUnit unit testing.
- Generating executable JAR artifacts.
- Configuring Jenkins CI/CD pipelines.
- Automating GitHub source code checkout.
- Publishing JUnit reports in Jenkins.
- Archiving JAR artifacts.
- Building Docker images.
- Running Java applications inside Docker containers.
- Understanding practical DevOps automation workflows.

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
ls -lh app/build/libs/
```

### Check Gradle Version

```bash
./gradlew --version
```

### Check Docker Images

```bash
docker images
```

### Check Docker Containers

```bash
docker ps -a
```

### Remove Docker Container

```bash
docker rm -f codealpha-java-container
```

## 💡 Key Highlights

- Successfully developed a Java application using Gradle.
- Implemented automated unit testing with JUnit.
- Generated executable Java JAR artifacts.
- Configured Jenkins CI/CD pipeline.
- Automated GitHub source code checkout.
- Published JUnit test reports.
- Archived JAR build artifacts.
- Automated Docker image creation.
- Executed Java application inside a Docker container.
- Successfully completed the Jenkins CI/CD pipeline.

## 👨‍💻 Internship Details

Organization: CodeAlpha

Role: DevOps Intern

Project: Java Application Using Gradle, Jenkins CI/CD & Docker

Internship Mode: Virtual / Remote


## 👨‍🎓 Author

Shubham Asalkar

GitHub: https://github.com/shubhamasalkar02

LinkedIn: https://www.linkedin.com/in/shubhamasalkar-223281285/

Project Repository:

https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline

---

<p align="center">
  ⭐️ Built with Java, Gradle, Jenkins & Docker
  <br/>
  🚀 CodeAlpha DevOps Internship
</p>
