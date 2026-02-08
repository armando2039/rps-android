@ECHO OFF
SETLOCAL

SET DIRNAME=%~dp0
IF "%DIRNAME%"=="" SET DIRNAME=.
SET WRAPPER_JAR=%DIRNAME%gradle\wrapper\gradle-wrapper.jar
SET WRAPPER_SHARED_JAR=%DIRNAME%gradle\wrapper\gradle-wrapper-shared.jar
SET WRAPPER_CLI_JAR=%DIRNAME%gradle\wrapper\gradle-cli.jar
SET WRAPPER_PROPERTIES=%DIRNAME%gradle\wrapper\gradle-wrapper.properties

IF NOT EXIST "%WRAPPER_JAR%" (
  ECHO Missing %WRAPPER_JAR%
  EXIT /B 1
)

IF NOT EXIST "%WRAPPER_SHARED_JAR%" (
  ECHO Missing %WRAPPER_SHARED_JAR%
  EXIT /B 1
)

IF NOT EXIST "%WRAPPER_CLI_JAR%" (
  ECHO Missing %WRAPPER_CLI_JAR%
  EXIT /B 1
)

IF NOT EXIST "%WRAPPER_PROPERTIES%" (
  ECHO Missing %WRAPPER_PROPERTIES%
  EXIT /B 1
)

IF "%JAVA_HOME%"=="" (
  SET JAVA_EXEC=java
) ELSE (
  SET JAVA_EXEC=%JAVA_HOME%\bin\java
)

"%JAVA_EXEC%" -classpath "%WRAPPER_JAR%;%WRAPPER_SHARED_JAR%;%WRAPPER_CLI_JAR%" -Dorg.gradle.appname=gradlew -Dorg.gradle.wrapper.properties="%WRAPPER_PROPERTIES%" org.gradle.wrapper.GradleWrapperMain %*
ENDLOCAL
