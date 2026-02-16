def call(String appName, String environment) {
    stage("Deploy — ${appName} to ${environment}") {
        echo "=============================="
        echo "Shared Library: deployApp()"
        echo "Application : ${appName}"
        echo "Environment : ${environment}"
        echo "Deploying now..."
        echo "Deployment completed!"
        echo "=============================="
    }
}