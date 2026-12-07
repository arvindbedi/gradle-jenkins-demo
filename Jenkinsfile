pipeline {
    agent any

    // Manage Jenkins -> Tools -> JDK installations -> name it: jdk-17
    tools {
        jdk 'jdk-17'
    }

    options {
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                sh 'chmod +x gradlew'
            }
        }

        stage('Build & Test') {
            steps {
                sh 'java -version'
                // Compiles, runs JUnit tests and creates the JaCoCo coverage report
                sh './gradlew clean test --no-daemon'
            }
            post {
                always {
                    junit allowEmptyResults: true, testResults: 'build/test-results/test/*.xml'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                // Name must match Manage Jenkins -> System -> SonarQube servers
                withSonarQubeEnv('sonarqube') {
                    sh './gradlew sonar --no-daemon'
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                sh './gradlew bootJar -x test --no-daemon'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'build/libs/*.jar', fingerprint: true
            }
        }
    }

    post {
        success { echo 'Pipeline succeeded' }
        failure { echo 'Pipeline failed' }
        cleanup { cleanWs() }
    }
}
