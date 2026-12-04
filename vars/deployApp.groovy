def call() {
    echo "Starting Deployment"
    sh 'cat build/result.txt'
    echo "Deployment Successful"
}
