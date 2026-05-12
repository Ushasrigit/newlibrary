def gitDownload(repo)
{
  git "https://github.com/Ushasrigit/${repo}.git"
}
def buildArtifact()
{
  sh 'mvn package'
}
