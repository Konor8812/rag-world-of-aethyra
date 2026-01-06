export DOCKER_BUILD_TARGET=local-runtime

echo "Building Gradle project..."
./gradlew clean build

echo "Building Docker images & starting services..."
docker compose build
docker compose up -d