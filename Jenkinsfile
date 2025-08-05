pipeline {
    agent any

    stages
    {
        stage('Building the jars') 
        {
            steps 
            {
                bat "mvn clean package -DskipTests"
            }
        }
        
        stage('Creating Docker Image') 
        {
            steps
            {
                bat "docker build -t=ashutosh753/newprojectofseleniumjar ."
            }
        }
        
        stage('push Image to Docker') 
        {
            steps 
            {
                bat "docker push ashutosh753/newprojectofseleniumjar"
            }
        }
    }
}
