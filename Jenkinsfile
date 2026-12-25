pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
        timestamps()
    }

    triggers {
        githubPush()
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

        stage('Build images Docker') {
            steps {
                sh 'docker build -t fedi07/fedimhiri-4actuariat-gestionprojets-backend:1.0-${BUILD_NUMBER} backend'
                sh 'docker build -t fedi07/fedimhiri-4actuariat-gestionprojets-frontend:1.0-${BUILD_NUMBER} frontend'
            }
        }

        stage('Push Docker Hub') {
            steps {
                retry(3) {
                    withCredentials([usernamePassword(
                        credentialsId: 'dockerhub-ci',
                        usernameVariable: 'DOCKERHUB_USERNAME',
                        passwordVariable: 'DOCKERHUB_TOKEN'
                    )]) {
                        sh '''
                            set +x
                            export DOCKER_CONFIG="$(mktemp -d)"
                            trap 'rm -rf "$DOCKER_CONFIG"' EXIT

                            printf '%s' "$DOCKERHUB_TOKEN" | docker login -u "$DOCKERHUB_USERNAME" --password-stdin

                            docker push fedi07/fedimhiri-4actuariat-gestionprojets-backend:1.0-${BUILD_NUMBER}
                            docker push fedi07/fedimhiri-4actuariat-gestionprojets-frontend:1.0-${BUILD_NUMBER}
                        '''
                    }
                }
            }
        }

        stage('Deploiement Kubernetes') {
            steps {
                withCredentials([file(
                    credentialsId: 'kubeconfig-gestionprojets',
                    variable: 'KUBECONFIG'
                )]) {
                    sh '''
                        set -e

                        kubectl -n gestionprojets set image deployment/backend backend=fedi07/fedimhiri-4actuariat-gestionprojets-backend:1.0-${BUILD_NUMBER}

                        kubectl -n gestionprojets rollout status deployment/backend --timeout=300s

                        kubectl -n gestionprojets set image deployment/frontend frontend=fedi07/fedimhiri-4actuariat-gestionprojets-frontend:1.0-${BUILD_NUMBER}

                        kubectl -n gestionprojets rollout status deployment/frontend --timeout=300s

                        kubectl -n gestionprojets get deployments,pods,services
                    '''
                }
            }
        }

    }

    post {
        success {
            echo 'Pipeline execute avec succes'

            emailext(
                to: 'mhirifedi22@gmail.com',
                subject: "SUCCESS - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                mimeType: 'text/plain',
                body: """Bonjour,

Le pipeline CI/CD a ete execute avec succes.

Projet : Gestion des Projets
Pipeline : ${env.JOB_NAME}
Build : #${env.BUILD_NUMBER}
Statut : SUCCESS

Details : ${env.BUILD_URL}

Cordialement,
Jenkins CI/CD
"""
            )
        }

        failure {
            echo 'Erreur pendant le pipeline'

            emailext(
                to: 'mhirifedi22@gmail.com',
                subject: "FAILURE - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
                mimeType: 'text/plain',
                body: """Bonjour,

Le pipeline CI/CD a rencontre une erreur.

Projet : Gestion des Projets
Pipeline : ${env.JOB_NAME}
Build : #${env.BUILD_NUMBER}
Statut : FAILURE

Console Jenkins :
${env.BUILD_URL}console

Cordialement,
Jenkins CI/CD
"""
            )
        }

        always {
            echo 'Execution du pipeline terminee'
        }
    }
}
