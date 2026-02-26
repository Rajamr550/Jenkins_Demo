pipeline {
    agent any

    tools {
        jdk 'JDK-21'
        maven 'Maven-3'
    }

    environment {
        APP_NAME        = 'jenkins-demo'
        APP_VERSION     = '1.0.0'
        DOCKER_HUB_REPO = 'rajamr550/jenkins-demo'
        IMAGE_TAG       = "${APP_VERSION}-${env.BUILD_NUMBER}"
    }

    stages {

        stage('Checkout') {
            steps {
                echo '📥 Checking out source code...'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo '🔨 Building the application...'
                bat 'mvn clean compile -B'
            }
        }

        stage('Test') {
            steps {
                echo '🧪 Running unit tests...'
                bat 'mvn test -B'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Package') {
            steps {
                echo '📦 Packaging the application...'
                bat 'mvn package -DskipTests -B'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }

        stage('Docker Build') {
            steps {
                echo '🐳 Building Docker image...'
                bat "docker build -t %DOCKER_HUB_REPO%:%IMAGE_TAG% -t %DOCKER_HUB_REPO%:latest ."
            }
        }

        stage('Docker Push') {
            steps {
                echo '📤 Pushing Docker image to Docker Hub...'
                withCredentials([usernamePassword(
                    credentialsId: 'docker-hub-credentials',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_PASS'
                )]) {
                    bat 'docker login -u %DOCKER_USER% -p %DOCKER_PASS%'
                    bat "docker push %DOCKER_HUB_REPO%:%IMAGE_TAG%"
                    bat "docker push %DOCKER_HUB_REPO%:latest"
                }
            }
        }

        stage('Verify') {
            steps {
                echo '✅ Verifying Docker image...'
                bat "docker image inspect %DOCKER_HUB_REPO%:latest"
            }
        }

    }

    post {
        success {
            echo '🎉 Pipeline SUCCESS! Docker image pushed to Docker Hub.'
        }
        failure {
            echo '❌ Pipeline FAILED! Check logs above.'
        }
        always {
            echo '🏁 Pipeline finished.'
            bat 'docker logout || exit 0'
            cleanWs()
        }
    }

}
