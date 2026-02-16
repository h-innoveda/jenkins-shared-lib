def call(String appName){
    stage("Build — ${appName}") {
        echo "=============================="
        echo "Shared Library: buildApp()"
        echo "Building application: ${appName}"
        echo "Running maven/gradle build..."
        echo "Build completed successfully!"
        echo "=============================="
    }
}