pipeline{
    agent any
    tools{
        maven 'maven 3.10.2'
    }
    environment{
        DOCKER_IMAGE='qr-generate-app'
        CONTAINER_NAME='qr-generate-container'
    }
    stages{
        stage('git clone'){
            steps{
                git branch: 'main', credentialsId: 'sanjai_git_creds', url: 'https://github.com/SanjaiMurugan/CI_CD_Learning.git'
            }
        }
        stage('maven test stage'){
            steps{
                 bat 'mvn test'
            }
        }
        stage('maven build stage'){
            steps{
                bat 'mvn clean install -DskipTests=true'
            }
        }
        stage('Docker image build'){
            steps{
                bat 'docker build -t %DOCKER_IMAGE%:%BUILD_NUMBER%  .'
            }
        }
        stage('Docker remove exisiting container'){
            steps{
                bat 'docker rm -f %CONTAINER_NAME% || true'
            }
        }
        stage('Docker run new container'){
            steps{
                bat 'docker run -d -p 9000:9000 --name=%CONTAINER_NAME% %DOCKER_IMAGE%:%BUILD_NUMBER%'
            }
        }
    }
}
