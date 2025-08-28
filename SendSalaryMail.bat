set CURRENT_WORKING_DIR=%cd%
set JAVA_HOME=%CURRENT_WORKING_DIR%\openjdk-24.0.2
set PATH=%JAVA_HOME%\bin;%PATH%

REM 아래 옵션을 권애경 수석님 정보로 변경
REM -Dspring.mail.username="yu3papa.j@gmail.com"
REM -Dspring.mail.password="plbmzohanrhielro"
java -jar SendSalaryMail-1.0.jar
