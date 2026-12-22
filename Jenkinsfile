pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
        timestamps()
    }

    stages {

        stage('Checkout Git') {
            steps {
                checkout scm
            }
        }

        stage('Build et Tests Backend') {
            steps {
                dir('backend') {
                    withCredentials([usernamePassword(
                        credentialsId: 'mysql-ci',
                        usernameVariable: 'SPRING_DATASOURCE_USERNAME',
                        passwordVariable: 'SPRING_DATASOURCE_PASSWORD'
                    )]) {
                        sh 'mvn -B clean verify'
                    }
                    sh 'test -f target/backend-1.0.0.jar'
                }
            }
        }

        stage('Analyse SonarQube') {
            steps {
                dir('backend') {
                    withCredentials([string(
                        credentialsId: 'sonar-backend-token',
                        variable: 'SONAR_TOKEN'
                    )]) {
                        sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:5.5.0.6356:sonar -Dsonar.host.url=http://localhost:9000 -Dsonar.projectKey=4Actuariat-FediMhiri -Dsonar.qualitygate.wait=true'
                    }
                }
            }
        }

        stage('Build Frontend') {
            steps {
                dir('frontend') {
                    sh 'npm ci'
                    sh 'npm run build'
                    sh 'test -f dist/frontend/browser/index.html'
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline execute avec succes'
        }

        failure {
            echo 'Erreur pendant le pipeline'
        }
    }
}
