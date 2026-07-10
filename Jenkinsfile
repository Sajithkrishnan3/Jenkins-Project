pipeline {
    agent any

    stages {

        stage('Compile') {
            steps {
                sh 'javac Banking.java'
            }
        }

    }

    post {
        success {
            echo 'Compilation Successful!'
        }

        failure {
            echo 'Compilation Failed!'
        }
    }
}