pipeline {

    agent any

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Test') {
            steps {
                sh './mvnw test'
            }
        }

        stage('Build') {
            steps {
                sh './mvnw clean package -DskipTests'
            }
        }

      stage('Docker Build') {
          steps {
              sh '''
                  export PATH="/opt/homebrew/bin:$PATH"
                  docker --version
                  docker build -t jenkins-demo:1.0 .
              '''
          }
      }
    }
}