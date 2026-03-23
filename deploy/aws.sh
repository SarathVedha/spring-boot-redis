#!/bin/bash

dnf update -y
# Remove old version
dnf remove -y docker docker-client docker-client-latest docker-common docker-latest docker-latest-logrotate docker-logrotate docker-engine
# Install dnf plugin
dnf -y install dnf-plugins-core
# Add CentOS repository
dnf config-manager --add-repo https://download.docker.com/linux/centos/docker-ce.repo
# Adjust release server version in the path as it will not match with Amazon Linux 2023
sed -i 's/$releasever/9/g' /etc/yum.repos.d/docker-ce.repo
# Install as usual
dnf -y install docker-ce docker-ce-cli containerd.io docker-buildx-plugin docker-compose-plugin
# Enable the docker service
systemctl enable --now docker

mkdir -p /home/ec2-user/docker/stacks
mkdir -p /home/ec2-user/docker/stacks/portainer

docker network create -d bridge shared-network

curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"

sdk install java
sdk install maven
