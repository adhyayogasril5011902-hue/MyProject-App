pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Fetching source code'
            }
        }

        stage('Install Dependencies') {
            steps {
                echo 'Installing Flask'
            }
        }

        stage('Build') {
            steps {
                echo 'Building application'
            }
        }

        stage('Test') {
            steps {
                echo 'Testing application'
            }
        }

        stage('Complete') {
            steps {
                echo 'CI/CD Pipeline Completed Successfully!'
            }
        }
    }
}