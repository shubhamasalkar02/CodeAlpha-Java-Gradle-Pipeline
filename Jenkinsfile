pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out Java Gradle project'
            }
        }

        stage('Build') {
            steps {
                sh 'gradle clean build'
            }
        }

        stage('Test') {
            steps {
                sh 'gradle test'
            }
        }

        stage('Package') {
            steps {
                sh 'gradle jar'
            }
        }
    }

    post {
        success {
            echo 'Java Gradle CI/CD Pipeline Successful!'
        }
        failure {
            echo 'Pipeline Failed!'
        }
    }
}
