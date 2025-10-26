pipeline {
  agent any
  environment {
    SONARQUBE_ENV = 'sonarcloud' // Manage Jenkins -> System -> SonarQube servers
    SONAR_ORG     = 'mramdani'
    SONAR_PROJECT = 'moumouhr_app-audit-back'
    SONAR_TOKEN   = credentials('sonarcloud-token')  // Kind: Secret text
  }
  stages {
    stage('Checkout') { steps { checkout scm } }

    stage('Build & Unit Tests') {
      steps {
        sh '''
          if [ -f mvnw ]; then chmod +x mvnw; ./mvnw -B -DskipITs test;
          else mvn -B -DskipITs test; fi
        '''
      }
      post { always { junit '**/target/surefire-reports/*.xml' } }
    }

    stage('SonarCloud Analysis') {
      steps {
        withSonarQubeEnv("${SONARQUBE_ENV}") {
          sh '''
            # Build + analyse SonarCloud
            if [ -f mvnw ]; then ./mvnw -B -DskipTests verify; fi
            mvn -B sonar:sonar \
              -Dsonar.host.url=https://sonarcloud.io \
              -Dsonar.organization=${SONAR_ORG} \
              -Dsonar.projectKey=${SONAR_PROJECT}
          '''
        }
      }
    }

    stage('Quality Gate (poll API)') {
      steps {
        sh '''
          set -e
          # Sonar Maven écrit le report ici :
          REPORT="target/sonar/report-task.txt"
          if [ ! -f "$REPORT" ]; then
            echo "Fichier $REPORT introuvable"; exit 1;
          fi
          CE_TASK_ID=$(grep -E '^ceTaskId=' "$REPORT" | cut -d= -f2)
          PROJECT_KEY=$(grep -E '^projectKey=' "$REPORT" | cut -d= -f2)
          if [ -z "$CE_TASK_ID" ] || [ -z "$PROJECT_KEY" ]; then
            echo "Impossible de lire ceTaskId ou projectKey"; exit 1;
          fi

          echo "Attente du Compute Engine Task $CE_TASK_ID ..."
          ATTEMPTS=60
          SLEEP=5
          while [ $ATTEMPTS -gt 0 ]; do
            RESP=$(curl -sf -u ${SONAR_TOKEN}: "https://sonarcloud.io/api/ce/task?id=$CE_TASK_ID")
            STATUS=$(echo "$RESP" | jq -r '.task.status')
            if [ "$STATUS" = "SUCCESS" ]; then
              break
            elif [ "$STATUS" = "FAILED" ] || [ "$STATUS" = "CANCELED" ]; then
              echo "Analyse SonarCloud échouée: status=$STATUS"
              exit 1
            fi
            ATTEMPTS=$((ATTEMPTS-1))
            sleep $SLEEP
          done
          if [ $ATTEMPTS -eq 0 ]; then
            echo "Timeout en attendant le Compute Engine"; exit 1
          fi

          # Récupère le statut du Quality Gate
          QG=$(curl -sf -u ${SONAR_TOKEN}: "https://sonarcloud.io/api/qualitygates/project_status?projectKey=$PROJECT_KEY")
          QG_STATUS=$(echo "$QG" | jq -r '.projectStatus.status')
          echo "Quality Gate: $QG_STATUS"
          if [ "$QG_STATUS" != "OK" ]; then
            echo "Quality Gate non conforme"; exit 1
          fi
        '''
      }
    }

    stage('Docker Build (local)') {
      steps { sh 'docker build -t my-app:local .' }
    }
  }
}
