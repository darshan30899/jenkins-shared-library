def call(String imageName, String imageTag, String credId) {
    withCredentials([
        usernamePassword(
            credentialsId: credId,
            usernameVariable: 'hubuser',
            passwordVariable: 'hubpass'
        )
    ]) {
        sh """
        docker login -u ${hubuser} -p ${hubpass}
        docker tag ${imageName}:${imageTag} ${hubuser}/${imageName}:${imageTag}
        docker push ${hubuser}/${imageName}:${imageTag}
        """
    }
}
