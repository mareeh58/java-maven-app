def runTest() {
    echo "testing the application..."
    sh 'mvn test'
}

def buildJar() {
    echo "building the application..."
    sh 'mvn package'
} 

def buildImage() {
    echo "building the docker image..."
    sh 'docker build -t marihamalik/java-maven-app:3.0 .'
    sh 'docker tag marihamalik/java-maven-app:3.0 127.0.0.1:8007/java-maven-app:3.0'
} 

def deployApp() {
    echo 'deploying the application...'
    withCredentials([usernamePassword(credentialsId: 'dockerHub-credentials', passwordVariable: 'PASS', usernameVariable: 'USER')]) {
        sh "echo $PASS | docker login -u $USER --password-stdin"
        sh 'docker push marihamalik/java-maven-app:3.0'
        sh 'docker push 127.0.0.1:8007/java-maven-app:3.0'
    }
} 

return this

