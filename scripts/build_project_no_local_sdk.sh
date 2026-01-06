export DOCKER_BUILD_TARGET=docker-runtime

echo "Building Docker images & starting services..."
docker compose build --no-cache
docker compose up -d