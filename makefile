docker_dev_start:
	docker compose -p terraverde --env-file .env -f docker/dev/docker-compose.yml -f docker/caddy/docker-compose.yml up -d

docker_dev_stop:
	docker compose -p terraverde --env-file .env -f docker/dev/docker-compose.yml -f docker/caddy/docker-compose.yml down

docker_dev_recreate:
	docker compose -p terraverde --env-file .env -f docker/dev/docker-compose.yml -f docker/caddy/docker-compose.yml up -d --force-recreate