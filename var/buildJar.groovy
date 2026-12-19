def call() {
    echo 'Building application'
    sh './gradlew clean assemble'
}