pipeline {
    agent any

    stages {

        stage('Compile') {
            steps {
                sh 'javac Banking.java'
            }
        }

        stage('Run') {
            steps {
                sh 'java Banking'
            }
        }

    }

    post {
        success {
            echo 'Build Successful!'
        }

        failure {
            echo 'Build Failed!'
        }
    }
}