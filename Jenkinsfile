pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                sh 'chmod +x gradlew'
                sh './gradlew clean build'
            }
        }

        stage('Test') {
            steps {
                junit 'app/build/test-results/test/*.xml'
            }
        }

        stage('Package') {
            steps {
                sh './gradlew jar'
            }
        }

        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 'app/build/libs/*.jar',
                                 fingerprint: true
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
        always {
            echo 'Pipeline Execution Completed.'
        }
    }
}
