@echo off
setlocal
set GRADLE_HOME=%~dp0gradle
set PATH=%GRADLE_HOME%in;%PATH%
"%~dp0gradlein\gradle" %*
