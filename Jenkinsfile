pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Getting source code from GitHub'
            }
        }

        stage('Install Dependencies') {
            steps {
                bat 'python -m pip install -r requirement.txt'
            }
        }

        stage('Test') {
            steps {
                bat 'python -m py_compile app.py'
            }
        }

        stage('Build') {
            steps {
                echo 'Python application build completed'
            }
        }

        stage('Success') {
            steps {
                echo 'CI/CD Pipeline Completed Successfully!'
            }
        }
    }
}