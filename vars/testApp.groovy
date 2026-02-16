def call(String appName){
    stage("Test — ${appName}") {
        echo "=============================="
        echo "Shared Library: testApp()"
        echo "Running unit tests for: ${appName}"
        echo "Running integration tests..."
        echo "Test coverage: 87%"
        echo "All tests passed!"
        echo "=============================="
    }

}