def call() {
    sh '''
            docker build \
                --build-arg APP_VERSION="$APP_VERSION" \
                -t "$IMAGE_NAME:$APP_VERSION" .
        '''
}