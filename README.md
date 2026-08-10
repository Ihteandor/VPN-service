# VPN-service

Telegram bot and backend service for VPN management. The VPN is currently running on native PasarGuard ([https://github.com/PasarGuard]). In the future PG container will be customized to our service. Development language: Java.

## 📋 Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Installation](#installation)
- [Development Workflow](#development-workflow)
- [Deployment](#deployment)
- [ENV](#env)

## ✨ Features

- Telegram bot for user interaction
- Backend API for VPN management
- Automated CI/CD with GitHub Actions
- Docker-based deployment

## 🛠 Tech Stack

- **Backend:** Java 17, Spring Boot 3.2
- **Bot:** Telegram Bot API
- **Database:** PostgreSQL 15 (if necessary)
- **Containerization:** Docker, Docker Compose
- **CI/CD:** GitHub Actions


## 🚀 Installation

1. Clone the repository:
```bash
git clone https://github.com/Ihteandor/VPN-service.git
cd VPN-service
```


## Development worflows

**Branch strategy**
- `main` - production branch (protected)
- `feature/` — new features
- `fix/` — bug fixes
- `chore/` — maintenance tasks (CI/CD, dependencies)
- `docs/` — documentation only
- `hotfix/` — urgent production fixes

Examples:
- `feature/add-user-auth`
- `fix/telegram-timeout`
- `ci/add-yaml-validation`

**Workflow**
1. Create new branch:
```bash
git checkout -b feature/your-feature
```

2. Make changes and commit 
```bash
git add .
git commit -m "feat: your feature description"
```

3. Push and create Pull Request (PR)
```bash
git push origin feature/your-feature
```

4. Wait for CI checks
5. Merge PR into main
6. Deployment happens automatically


**Commit Convention**
- `feat`: — new feature
- `fix`: — bug fix
- `docs`: — documentation changes
- `ci`: — CI/CD pipeline changes
- `refactor`: — code restructuring
- `test`: — adding tests
- `chore`: — maintenance tasks


##  ENV

All secrets must be protected. Don't stash any of them in code. Use this little instruction:
1. `Github -> Rep -> Settings -> Secrets and variables -> Actions`. Add new Secret/var here
2. `Go to .github/workflows/deployment.yml`
3. In deploy, try to find script section and add your new secret next to others:
```bash
cat > .env << EOF
            # EXAMPLE: TELEGRAM_BOT_TOKEN=${{ secrets.TELEGRAM_BOT_TOKEN }}
            EOF 
```

4. Use env in code:
```java
@Value("${TELEGRAM_BOT_TOKEN}")
private String botToken;
```



















