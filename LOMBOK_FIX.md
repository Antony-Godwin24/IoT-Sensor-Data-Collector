# Lombok Compilation Fix

## Issue
The backend was failing to compile with 56 errors related to missing getter/setter methods on the `User` and `SensorData` model classes.

## Root Cause
Lombok's annotation processor was not properly configured in the Maven compiler plugin for Java 25. The `@Data` annotation generates getters/setters at compile time, but the annotation processor wasn't running.

## Solution Applied
Updated `pom.xml` to explicitly configure the Lombok annotation processor:

```xml
<plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-compiler-plugin</artifactId>
    <configuration>
        <source>25</source>
        <target>25</target>
        <annotationProcessorPaths>
            <path>
                <groupId>org.projectlombok</groupId>
                <artifactId>lombok</artifactId>
                <version>1.18.34</version>
            </path>
        </annotationProcessorPaths>
    </configuration>
</plugin>
```

## Verification
Running `mvn spring-boot:run` to verify the compilation succeeds and the application starts correctly.

## Expected Result
- All 56 compilation errors should be resolved
- Lombok will generate getter/setter methods for all `@Data` annotated classes
- Spring Boot application should start successfully on port 8080
