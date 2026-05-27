pipeline {
    agent any
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build & Test') {
            steps {
                sh 'mvn clean test'
            }
        }
        stage('SonarQube Analysis') {
            steps {
                sh 'mvn sonar:sonar'
            }
        }
        stage('Docker Build & Deploy') {
            steps {
                sh 'docker build -t api-orders .'
                sh 'docker run -d -p 8081:8081 --name api-orders api-orders'
            }
        }
    }
}
