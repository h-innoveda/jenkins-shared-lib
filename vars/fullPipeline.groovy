def call(Map config){
    pipeline{
        agent any

        stages{
            stage('Build'){
                steps {
                    echo "=============================="
                    echo "Shared Library: fullPipeline()"
                    echo "App Name    : ${config.appName}"
                    echo "Version     : ${config.version}"
                    echo "Building..."
                    echo "=============================="
                }
            }
            stage('Test'){
                steps{
                        echo "running tests for ${config.appName}"
                        echo "All tests passed!"
                }
            }
            stage('Deploy'){
                steps{
    
                    echo "Deploying ${config.appName} v${config.version}"
                    echo "Target: ${config.environment}"
                    echo "Deployment done!"
                }
            }
        }
                post {
            success {
                echo "${config.appName} pipeline completed successfully!"
            }
            failure {
                echo "${config.appName} pipeline FAILED!"
            }
        }
    }
}