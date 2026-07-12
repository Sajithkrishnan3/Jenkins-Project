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
                echo 'Compiling Java files...'
                sh '''
                javac -cp "lib/mysql-connector-j-9.7.0/mysql-connector-j-9.7.0.jar" *.java
                '''
            }
        }

        stage('Run') {
            steps {
                echo 'Running Banking Application...'
                sh '''
                echo "3
500
4
5" | java -cp ".:lib/mysql-connector-j-9.7.0/mysql-connector-j-9.7.0.jar" Banking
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