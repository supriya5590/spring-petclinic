pipeline {
    agent any

    environment {
        AWS_REGION        = 'ap-south-1'
        AWS_ACCOUNT_ID    = '483527585387'
        ECR_REPO_NAME     = 'spring-boot-app'
        ECS_CLUSTER_NAME  = 'default'
        ECS_SERVICE_NAME  = 'spring-boot-app-dae6'

        ECR_REGISTRY      = "${AWS_ACCOUNT_ID}.dkr.ecr.${AWS_REGION}.amazonaws.com"
        IMAGE_TAG         = "${ECR_REGISTRY}/${ECR_REPO_NAME}:${BUILD_NUMBER}"
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Jar') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Build & Push to ECR') {
            steps {
                withCredentials([[ 
                    $class: 'AmazonWebServicesCredentialsBinding',
                    credentialsId: 'aws-credentials-id'
                ]]) {
                    script {

                        // Login to ECR
                        bat """
                        aws ecr get-login-password --region %AWS_REGION% ^
                        | docker login --username AWS --password-stdin %ECR_REGISTRY%
                        """

                        // Build Docker image
                        bat "docker build -t %IMAGE_TAG% ."

                        // Push Docker image
                        bat "docker push %IMAGE_TAG%"
                    }
                }
            }
        }

        stage('Deploy to ECS') {
            steps {
                withCredentials([[ 
                    $class: 'AmazonWebServicesCredentialsBinding',
                    credentialsId: 'aws-credentials-id'
                ]]) {
                    script {

                        // Update ECS service (pulls latest task definition image automatically)
                        bat """
                        aws ecs update-service ^
                            --cluster %ECS_CLUSTER_NAME% ^
                            --service %ECS_SERVICE_NAME% ^
                            --force-new-deployment ^
                            --region %AWS_REGION%
                        """
                    }
                }
            }
        }
    }

    post {
        always {
            bat "docker rmi %IMAGE_TAG% || exit 0"
        }
    }
}