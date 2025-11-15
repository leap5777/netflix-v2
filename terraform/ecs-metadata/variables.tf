variable "aws_region" {
  type    = string
  default = "ap-south-1"
}

variable "project_prefix" {
  type    = string
  default = "poc-netflix"
}

# VPC + subnets where ECS tasks will run
variable "vpc_id" {
  type = string
}

variable "private_subnet_ids" {
  type = list(string)
  description = "subnets for FARGATE tasks (private subnets with NAT or public subnets if assign public IP)"
}

# public_subnets if you want tasks assigned a public IP (optional)
variable "public_subnet_ids" {
  type    = list(string)
  default = []
}

# The DB secret *name* that the app will read from Secrets Manager (not the ARN)
# E.g.: "poc-netflix/db"
variable "db_secret_name" {
  type = string
  description = "Secrets Manager secret name which contains spring.datasource.* keys"
}

# Docker image URI (ECR) to deploy for metadata service
variable "image_uri" {
  type = string
  description = "ECR image URI for metadata-service (e.g. <acct>.dkr.ecr.region.amazonaws.com/metadata:latest)"
}

# Whether to create an ALB to access service. If false, we'll run tasks and test using public IP.
variable "create_alb" {
  type    = bool
  default = false
}

# ECS settings
variable "ecs_task_cpu" { type = number; default = 512 }
variable "ecs_task_memory" { type = number; default = 1024 }
