pipeline {
    agent any
    
    environment {
        // Change these to match your AWS environment
        AWS_REGION        = 'ap-south-1'
        AWS_ACCOUNT_ID    = '483527585387' 
        ECR_REPO_NAME     = 'spring-boot-app'
        ECS_CLUSTER_NAME  = 'default'
        ECS_SERVICE_NAME  = 'spring-boot-app-dae6'
        
        // Derived variables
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
                // Securely inject AWS credentials configured in Jenkins
                withCredentials([[
                    $class: 'AmazonWebServicesCredentialsBinding', 
                    credentialsId: 'aws-credentials-id' // Your Jenkins credential ID
                ]]) {
                    script {
                        // 1. Authenticate Docker with AWS ECR
                        bat "aws ecr get-login-password --region ${AWS_REGION} | docker login --username AWS --password-stdin ${ECR_REGISTRY}"
                        
                        // 2. Build the Docker image using the Dockerfile
                        bat "docker build -t ${IMAGE_TAG} ."
                        
                        // 3. Push the image to AWS ECR
                        bat "docker push ${IMAGE_TAG}"
                    }
                }
            }
        }

        stage('Deploy to AWS ECS') {
            steps {
                withCredentials([[
                    $class: 'AmazonWebServicesCredentialsBinding', 
                    credentialsId: 'aws-credentials-id'
                ]]) {
                    script {
                        // Force ECS to pull the latest image and restart the tasks
                        bat """
                        aws ecs update-service \
                            --cluster ${ECS_CLUSTER_NAME} \
                            --service ${ECS_SERVICE_NAME} \
                            --force-new-deployment \
                            --region ${AWS_REGION}
                        """
                    }
                }
            }
        }
    }
    
    post {
        always {
            // Clean up workspace images to prevent Jenkins disk space issues
            bat "docker rmi ${IMAGE_TAG} || true"
        }
    }
}
