# simple-java-ci

Простой Java-калькулятор с CI/CD pipeline на GitHub Actions.

## Технологии

- Java 17
- Maven
- JUnit 5
- Docker (multistage build)
- GitHub Actions
- GitHub Container Registry (GHCR)

## Сборка и запуск локально

```bash
mvn clean package
java -jar target/simple-java-ci-1.0-SNAPSHOT.jar add 2 3
```

Ожидаемый вывод:

```
Result: 5.0
```

## Тесты

```bash
mvn test
```

## Docker

```bash
docker build -t simple-java-ci .
docker run --rm simple-java-ci add 2 3
```

Запуск опубликованного образа:

```bash
docker pull ghcr.io/g-timerkhan/simple-java-ci:latest
docker run --rm ghcr.io/g-timerkhan/simple-java-ci:latest add 2 3
```

## CI/CD

Workflow `.github/workflows/ci-cd.yml` запускается при `push` и `pull_request` в ветку `master` и выполняет:

- проверки безопасности (CodeQL, Gitleaks, Trivy);
- unit-тесты;
- сборку JAR;
- multistage-сборку Docker-образа;
- публикацию образа в GHCR;
- проверку опубликованного образа (`add 2 3` → `Result: 5.0`).

## Ansible

*(раздел будет дополнен после настройки деплоя на удалённый сервер)*
