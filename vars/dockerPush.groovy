def call(String imageName, String credentialsId) {
    echo "Logging in and pushing Docker image to DockerHub..."

    withCredentials([usernamePassword(
        credentialsId: credentialsId,
        usernameVariable: 'DOCKER_USER',
        passwordVariable: 'DOCKER_PASS'
    )]) {
        if (isUnix()) {
            sh """
            echo \$DOCKER_PASS | docker login -u \$DOCKER_USER --password-stdin
            docker tag ${imageName}:latest \$DOCKER_USER/${imageName}:latest
            docker push \$DOCKER_USER/${imageName}:latest
            """
        } else {
            bat """
            echo %DOCKER_PASS% | docker login -u %DOCKER_USER% --password-stdin
            docker tag ${imageName}:latest %DOCKER_USER%/${imageName}:latest
            docker push %DOCKER_USER%/${imageName}:latest
            """
        }
    }
}
