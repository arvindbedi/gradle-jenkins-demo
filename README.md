# gradle-jenkins-demo

Small Spring Boot app (Java 17, Gradle/Groovy) for practising Gradle builds with SonarQube in Jenkins.

## Maven -> Gradle cheat sheet

| Maven                 | Gradle                         |
|-----------------------|--------------------------------|
| `pom.xml`             | `build.gradle`, `settings.gradle` |
| `mvn clean test`      | `./gradlew clean test`         |
| `mvn package`         | `./gradlew bootJar`            |
| `mvn sonar:sonar`     | `./gradlew sonar`              |
| `target/`             | `build/`                       |
| `mvnw`                | `gradlew`                      |

## Run locally

    ./gradlew clean test
    ./gradlew bootRun          # then open http://localhost:8080/hello and /add?a=2&b=3
    ./gradlew bootJar          # jar in build/libs/

Reports: tests `build/test-results/test/*.xml`, coverage `build/reports/jacoco/test/jacocoTestReport.xml`.

## Jenkins prerequisites

Same SonarQube setup as the npm project (server `sonarqube`, token credential, webhook), plus:
- Manage Jenkins -> Tools -> **JDK installations** -> add `jdk-17` (Install automatically, Adoptium 17).

## Freestyle job

1. New Item -> Freestyle project.
2. Source Code Management: Git, repo URL, branch.
3. Build Environment: tick **Prepare SonarQube Scanner environment** (server `sonarqube`).
   JDK: set the job's JDK to `jdk-17` (the **JDK** dropdown at the top of Configure, shown when a JDK is installed).
4. Build steps (three Execute shell steps):
   - `chmod +x gradlew && ./gradlew clean test --no-daemon`
   - `./gradlew sonar --no-daemon`
   - `./gradlew bootJar -x test --no-daemon`
5. Post-build: Publish JUnit test result report `build/test-results/test/*.xml`;
   Archive the artifacts `build/libs/*.jar`.
6. Build Now. Check the Sonar link in the console output.

## Declarative pipeline

New Item -> Pipeline -> Pipeline script from SCM -> Git -> Script Path `Jenkinsfile`.
Stages: Checkout -> Build & Test -> SonarQube Analysis -> Quality Gate -> Package -> Archive.
