🚀 CodeAlpha DevOps Internship – Task 3

☕ Java Application Using Gradle & Jenkins CI Pipeline

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk" />
  <img src="https://img.shields.io/badge/Gradle-8.14.3-02303A?logo=gradle" />
  <img src="https://img.shields.io/badge/Jenkins-CI%20Pipeline-D24939?logo=jenkins" />
  <img src="https://img.shields.io/badge/JUnit-Testing-25A162" />
  <img src="https://img.shields.io/badge/Build-Successful-brightgreen" />
</p><p align="center">
  <b>Build | Test | Package | Automate</b>
</p>---

📌 1. Project Overview

This project demonstrates how to develop and build a Java application using Gradle and automate the build process through a Jenkins Continuous Integration (CI) pipeline.

The application is developed using Java 21, Gradle 8.14.3, and JUnit testing. Jenkins is integrated to execute automated build, test, and packaging stages.

The main objective is to understand Java build automation and CI pipeline implementation using industry-relevant DevOps tools.

⭐ 2. Project Highlights

- ✅ Developed a Java application using Java 21.
- ✅ Configured Gradle 8.14.3 for build automation.
- ✅ Executed successful Gradle build and application run.
- ✅ Performed automated testing using JUnit.
- ✅ Generated an executable Java JAR build artifact.
- ✅ Integrated the project with a Jenkins CI pipeline.
- ✅ Automated Build, Test, and Package stages.
- ✅ Used Gradle Wrapper to maintain consistent Gradle execution.
- ✅ Successfully executed the Jenkins pipeline.
- ✅ Uploaded the project source code to GitHub.

🛠️ 3. Technologies & Tools

Technology| Purpose
Java 21| Application development
Gradle 8.14.3| Build automation
Jenkins| CI pipeline automation
JUnit Jupiter| Unit testing
Linux (Ubuntu)| Development environment
Git & GitHub| Version control and source code hosting
JAR| Application packaging

🏗️ 4. Project Architecture

             Developer
                 |
                 v
          Java Source Code
                 |
                 v
           Gradle Wrapper
                 |
        +--------+--------+
        |        |        |
        v        v        v
      Build     Test    Package
        |        |        |
        v        v        v
     Compile   JUnit    JAR File
        |        |        |
        +--------+--------+
                 |
                 v
          Jenkins CI Pipeline
                 |
                 v
          Pipeline Success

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
├── settings.gradle.kts
├── gradle.properties
└── README.md

⚙️ 6. Java Application Configuration

The application displays a welcome message along with Java version, build tool, and execution status.

App.java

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

Follow these steps to run the Java Gradle application locally.

Step 1: Clone the Repository

git clone https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline.git

Step 2: Open the Project Directory

cd CodeAlpha-Java-Gradle-Pipeline

Step 3: Check Java Version

java -version

Make sure Java 21 is installed.

Step 4: Check Gradle Wrapper

./gradlew --version

Step 5: Build the Project

./gradlew clean build

Step 6: Run the Java Application

./gradlew run

Expected Output

================================
Welcome to CodeAlpha Java Gradle Application!
================================
Java Version : 21
Build Tool   : Gradle
Status       : Running Successfully!

Step 7: Execute Unit Tests

./gradlew test

Step 8: Generate JAR File

./gradlew jar

Step 9: View Build Artifacts

ls -lh app/build/libs/

Note: On Windows Command Prompt, use "gradlew.bat" instead of "./gradlew". On Linux or Ubuntu, use "./gradlew".

🔧 8. Gradle Build & Execution

Gradle is used to compile source code, manage dependencies, execute tests, and package the application.

Command| Description
"./gradlew clean"| Removes previous build files
"./gradlew build"| Compiles and builds the project
"./gradlew run"| Runs the Java application
"./gradlew test"| Executes unit tests
"./gradlew jar"| Generates the JAR file
"./gradlew dependencies"| Displays project dependencies

📦 9. JAR Packaging & Build Artifacts

After successful compilation and packaging, Gradle generates the JAR file inside:

app/build/libs/

The JAR file contains the compiled application classes and required project resources.

🔄 10. Jenkins CI Pipeline Integration

Jenkins is used to automate the Java Gradle build workflow.

The pipeline contains the following stages:

Stage| Description
Checkout| Pipeline initialization
Build| Executes Gradle clean build
Test| Runs JUnit test cases
Package| Generates the JAR artifact

Jenkinsfile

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

Pipeline Result: Successfully executed Build, Test, and Package stages in Jenkins.

Note: The Checkout stage currently performs pipeline initialization through an echo statement. The project is executed from its configured local Jenkins directory; GitHub SCM checkout is not configured in this version.

📊 11. Testing & Verification

The following operations were successfully verified:

- Gradle build completed successfully.
- Java application executed and displayed the expected output.
- JUnit tests executed successfully.
- JAR packaging completed successfully.
- Gradle dependencies were inspected.
- Jenkins pipeline completed successfully.

🧰 12. Troubleshooting & Problem Solving

Issue| Solution
Jenkins permission denied| Configured project directory ownership for Jenkins
Gradle task not found| Used the project's Gradle Wrapper
Jenkins build failure| Updated pipeline commands to use "./gradlew"
Project access issue| Moved project into the Jenkins-accessible directory

🔐 13. Build Automation Best Practices

- Use Gradle Wrapper for consistent builds.
- Keep source code and build configuration organized.
- Run unit tests before packaging.
- Use version control with Git and GitHub.
- Automate repetitive build tasks through Jenkins.
- Review pipeline logs to identify build failures.

📸 14. Project Screenshots

The following screenshots demonstrate the project execution and successful CI pipeline.

No.| Screenshot| Description
1| Gradle-Build-Success.png| Successful Gradle build
2| Java-Application-Output.png| Java application output
3| JUnit-Test-Success.png| Successful unit testing
4| Gradle-JAR-Build.png| JAR packaging
5| Gradle-JAR-File.png| Generated JAR artifact
6| Gradle-Dependencies.png| Gradle dependencies
7| Jenkins-Dashboard.png| Jenkins dashboard
8| Jenkins-Pipeline-Success.png| Successful pipeline
9| Jenkins-Console-Success.png| Jenkins console output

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

- Java application development.
- Gradle build automation.
- Gradle Wrapper configuration and usage.
- JUnit unit testing.
- JAR packaging and build artifacts.
- Jenkins pipeline creation and execution.
- CI workflow automation.
- Troubleshooting build and permission issues.
- Git and GitHub project management.

👨‍💻 16. About the Developer

Shubham Asalkar

BSc Computer Science | DevOps & AWS Cloud Enthusiast

GitHub: https://github.com/shubhamasalkar02

LinkedIn: https://www.linkedin.com/in/shubham-asalkar-223281285/

Project Repository:
https://github.com/shubhamasalkar02/CodeAlpha-Java-Gradle-Pipeline

---

<p align="center">
  <b>Built with Java, Gradle & Jenkins 🚀</b>
  <br>
  <i>CodeAlpha DevOps Internship – Task 3</i>
</p>
