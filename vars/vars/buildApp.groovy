def call() {
    echo "Starting Build"
    sh 'mkdir -p build'
    sh 'echo "Build Successful" > build/result.txt'
    echo "Build Completed"
}
