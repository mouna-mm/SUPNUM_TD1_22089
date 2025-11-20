# تشغيل TD1 - بدون إعداد PATH معقد

# تذكير بالخطوات:
Write-Host "🚀 خطوات تشغيل TD1 Server Management System" -ForegroundColor Green

Write-Host "`n1. تأكد من Java:" -ForegroundColor Yellow
java -version

Write-Host "`n2. إذا كان Maven في Downloads:" -ForegroundColor Yellow
$MAVEN_HOME = "$env:USERPROFILE\Downloads\apache-maven-3.9.11"
Write-Host "   Maven path: $MAVEN_HOME"

Write-Host "`n3. تشغيل مباشرة مع Maven كامل المسار:" -ForegroundColor Yellow
$mvnPath = "$MAVEN_HOME\bin\mvn.cmd"
if (Test-Path $mvnPath) {
    Write-Host "   ✅ Maven موجود: $mvnPath"
    Write-Host "   تشغيل المشروع:"
    & $mvnPath spring-boot:run
} else {
    Write-Host "   ❌ Maven غير موجود في المسار المتوقع"
    Write-Host "   البحث عن Maven..."
    $mvnFiles = Get-ChildItem -Path "$env:USERPROFILE\Downloads" -Name "*maven*.zip" -Recurse
    Write-Host "   ملفات Maven موجودة: $mvnFiles"
    Write-Host "   يرجى فك الضغط أولاً"
}

Write-Host "`n4. بعد التشغيل، اختبر API:" -ForegroundColor Yellow
Write-Host "   Invoke-RestMethod -Uri `"http://localhost:8081/api/servers`"" -ForegroundColor Cyan

Write-Host "`n5. Swagger UI:" -ForegroundColor Yellow  
Write-Host "   افتح المتصفح: http://localhost:8081/swagger-ui.html" -ForegroundColor Cyan