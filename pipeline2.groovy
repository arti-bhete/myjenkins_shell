pipeline {
    agent any
    stages('SCM') {
        steps{
            sh 'pull the latest chnages from git repo'
        }
    }
}