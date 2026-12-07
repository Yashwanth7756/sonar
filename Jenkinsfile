pipeline {
    agent any

    tools {
        maven 'Maven-3.9'
    }

    environment {
        DOCKER_IMAGE = 'yashwanth100/jenkins-java-app'
        DOCKER_CREDS = credentials('dockerhub-credentials')
        DOCKER_EXE   = 'C:\\Users\\Student-A\\AppData\\Local\\Programs\\DockerDesktop\\resources\\bin\\docker.exe'
    }

    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/Yashwanth7756/sonar.git'
            }
        }

        stage('Build Application') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat "\"%DOCKER_EXE%\" build -t ${DOCKER_IMAGE}:${BUILD_NUMBER} -t ${DOCKER_IMAGE}:latest ."
            }
        }

        stage('Push Docker Image') {
            steps {
                bat 'powershell -NoProfile -Command "$env:DOCKER_CREDS_PSW | & $env:DOCKER_EXE login -u $env:DOCKER_CREDS_USR --password-stdin"'
                bat "\"%DOCKER_EXE%\" push ${DOCKER_IMAGE}:${BUILD_NUMBER}"
                bat "\"%DOCKER_EXE%\" push ${DOCKER_IMAGE}:latest"
            }
        }

    }

    post {
        always {
            bat '"%DOCKER_EXE%" logout'
        }
        success {
            echo 'Docker image successfully pushed to Docker Hub!'
        }
        failure {
            echo 'Pipeline execution failed!'
        }
    }
}
