pipeline {

    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }
    
    parameters
    {
		choice(
			name: 'ENVIRONMENT',
			choices: ['DEV','QA','UAT'],
			description: 'Test environment Description'
		)
	}

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out REST Assured project'
                checkout scm
            }
        }
        stage('Execute API Tests') {
            steps {
                echo 'Running Laptop CRUD tests'
                script{
					
				
                def urls = [
					    DEV:  'https://api.restful-api.dev',
                        QA : 'https://qa.example.com',
                        UAT: 'https://uat.example.com'
				]
				def baseurl = urls[params.ENVIRONMENT]
				
                    echo "Selected environment: ${params.ENVIRONMENT}"
                    echo "Selected base URL: ${baseurl}"
                bat 'mvn clean test -Dbase.url=${baseurl}'
                }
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