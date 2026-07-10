pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code...'
            }
        }

        stage('Compile') {
            steps {
                echo 'Compiling Banking.java...'
                sh 'javac Banking.java'
            }
        }

        stage('Run') {
            steps {
                echo 'Running Banking Application...'
                sh '''
                echo "3
                500
                4" | java Banking
                '''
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

        always {
            echo 'Pipeline Finished.'
        }
    }
}