$tomcat = "C:\apache-tomcat-10.1.63-windows-x64\apache-tomcat-10.1.63"
$env:CATALINA_HOME = $tomcat

$files = (Get-ChildItem src\main\java -Recurse -Filter *.java).FullName
javac -d src\main\webapp\WEB-INF\classes -cp "$tomcat\lib\servlet-api.jar" $files
if ($LASTEXITCODE -ne 0) { Write-Host "Compile failed"; exit }

$secure = Read-Host "MySQL password" -AsSecureString
$env:SKILLORA_DB_PASSWORD = [System.Net.NetworkCredential]::new("", $secure).Password

& "$tomcat\bin\shutdown.bat"
Start-Sleep 5
& "$tomcat\bin\startup.bat"