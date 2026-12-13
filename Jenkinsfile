pipeline {
    agent any

    parameters {
        choice(name: 'SUITE', choices: ['smoke.xml', 'testng.xml', 'api.xml'], description: 'Suite de testng a correr')
        }

        triggers {
            pollSCM('H/5 * * * *')
        }

        environment {
            GRID_URL = 'http://selenium:4444'
        }
        stages {
            stage('Pruebas'){
                steps {
                sh "./mvnw -B clean test -DsuiteXml=${params.SUITE} -DgridUrl=${GRID_URL} -Dmaven.test.failure.ignore=true"}
            }
        }
   }

   post {
       always {
            junit testResults: 'target/surefire-reports/*.xml', allowEmptyResults: true
            archiveArtifacts artifacts: 'target/screenshots/**, target/allure-results/**',
            allowEmptyResults: true
            }
       }
   }