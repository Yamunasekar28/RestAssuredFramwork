pipeline {

    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out REST Assured project'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Maven project'
                bat 'mvn clean test-compile'
            }
        }

        stage('Execute API Tests') {
            steps {
                echo 'Running Laptop CRUD tests'
                bat 'mvn test'
            }
        }
    }

    post {
        always {
            echo 'Publishing test reports'

            junit testResults: 'target/surefire-reports/TEST-*.xml',
                  allowEmptyResults: false
        }

        success {
            echo 'API automation completed successfully'
        }

        failure {
            echo 'API automation failed'
        }
    }
}