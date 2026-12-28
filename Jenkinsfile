pipeline {
    agent { label 'Jenkins-slave-node' }

    environment {
        IMAGE_NAME     = "gitanjalipatle/demo-application-pp"
        IMAGE_TAG      = "${env.GIT_COMMIT?.take(7) ?: 'latest'}"
        CONTAINER_NAME = "java-cicd-app"
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Docker Image') {
            steps {
                sh "docker build -t ${IMAGE_NAME}:${IMAGE_TAG} -t ${IMAGE_NAME}:latest ."
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds', usernameVariable: 'DOCKER_USER', passwordVariable: 'DOCKER_PASS')]) {
                    sh '''
                        echo "$DOCKER_PASS" | docker login -u "$DOCKER_USER" --password-stdin
                        docker push ${IMAGE_NAME}:${IMAGE_TAG}
                        docker push ${IMAGE_NAME}:latest
                    '''
                }
            }
        }

        stage('Deploy Container') {
            steps {
                sh """
                    docker stop ${CONTAINER_NAME} || true
                    docker rm ${CONTAINER_NAME} || true
                    docker run -d --name ${CONTAINER_NAME} --restart unless-stopped \
                        -p 8080:8080 \
                        -e APP_VERSION=${IMAGE_TAG} \
                        ${IMAGE_NAME}:${IMAGE_TAG}
                    docker image prune -f
                """
            }
        }

        stage('Health Check') {
            steps {
                sh '''
                    sleep 12
                    curl -f http://localhost:8080/health
                '''
            }
        }
    }

    post {
        always {
            sh 'docker logout || true'
        }
    }
}