def call() {
    echo "Starting new"
    sh 'mkdir -p build'
    sh 'echo "Build Successful" > build/result.txt'
    echo "Build Completed"
}
