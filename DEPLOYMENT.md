# Deployment Guide for TastyHub - Culinary Management Platform

## 📋 Prerequisites

Before deploying to production, ensure you have:

- [ ] Java 17 or higher installed
- [ ] MySQL 8.0 or higher configured
- [ ] Domain name (optional but recommended)
- [ ] SSL certificate (for HTTPS)
- [ ] Server with at least 2GB RAM

---

## 🚀 Deployment Options

### Option 1: Traditional Server Deployment (JAR)

#### Step 1: Prepare the Application

1. **Update Configuration**
   ```bash
   # Create production properties file
   cp application-prod.properties.example src/main/resources/application-prod.properties
   ```

2. **Edit application-prod.properties**
   ```properties
   spring.datasource.url=jdbc:mysql://your-db-host:3306/CulinaryPlatformDB
   spring.datasource.username=your_username
   spring.datasource.password=your_secure_password
   spring.jpa.hibernate.ddl-auto=validate
   ```

3. **Build Production JAR**
   ```bash
   ./mvnw clean package -DskipTests -Pprod
   ```

#### Step 2: Deploy to Server

1. **Transfer JAR to server**
   ```bash
   scp target/culinary-management-platform-2.0.0.jar user@your-server:/opt/culinary-platform/
   ```

2. **Create systemd service**
   ```bash
   sudo nano /etc/systemd/system/culinary-platform.service
   ```

   ```ini
   [Unit]
   Description=Culinary Management Platform
   After=syslog.target network.target

   [Service]
   User=culinaryapp
   ExecStart=/usr/bin/java -jar /opt/culinary-platform/culinary-management-platform-2.0.0.jar --spring.profiles.active=prod
   SuccessExitStatus=143
   Restart=always
   RestartSec=10

   [Install]
   WantedBy=multi-user.target
   ```

3. **Start the service**
   ```bash
   sudo systemctl enable culinary-platform
   sudo systemctl start culinary-platform
   sudo systemctl status culinary-platform
   ```

---

### Option 2: Docker Deployment

#### Step 1: Create Dockerfile

Already included in the project. Review and customize if needed.

#### Step 2: Build Docker Image

```bash
docker build -t culinary-platform:2.0.0 .
```

#### Step 3: Run with Docker Compose

```bash
docker-compose up -d
```

---

### Option 3: Cloud Platform Deployment

#### AWS Elastic Beanstalk

1. Install EB CLI
   ```bash
   pip install awsebcli
   ```

2. Initialize EB
   ```bash
   eb init -p java-17 culinary-platform
   ```

3. Create environment and deploy
   ```bash
   eb create prod-env
   eb deploy
   ```

#### Heroku

1. Install Heroku CLI and login
   ```bash
   heroku login
   ```

2. Create app
   ```bash
   heroku create culinary-platform-prod
   ```

3. Add MySQL add-on
   ```bash
   heroku addons:create cleardb:ignite
   ```

4. Deploy
   ```bash
   git push heroku main
   ```

#### Google Cloud Platform (App Engine)

1. Create app.yaml
   ```yaml
   runtime: java17
   instance_class: F2
   ```

2. Deploy
   ```bash
   gcloud app deploy
   ```

---

## 🔒 Security Checklist

Before going to production:

- [ ] Change all default passwords
- [ ] Enable HTTPS/SSL
- [ ] Configure firewall rules
- [ ] Enable CSRF protection
- [ ] Set secure session cookies
- [ ] Implement rate limiting
- [ ] Configure CORS policies
- [ ] Enable BCrypt password encoding
- [ ] Set up database backups
- [ ] Configure logging and monitoring
- [ ] Review and minimize exposed endpoints
- [ ] Set proper file permissions
- [ ] Use environment variables for secrets

---

## 📊 Post-Deployment Tasks

### 1. Database Initialization

```sql
-- Create production database
CREATE DATABASE CulinaryPlatformDB CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- Create application user
CREATE USER 'culinary_app'@'localhost' IDENTIFIED BY 'secure_password';
GRANT ALL PRIVILEGES ON CulinaryPlatformDB.* TO 'culinary_app'@'localhost';
FLUSH PRIVILEGES;
```

### 2. Create Initial Admin User

Access the application and create the first administrator account through the registration interface.

### 3. SSL/HTTPS Setup (Nginx Reverse Proxy)

```nginx
server {
    listen 80;
    server_name your-domain.com;
    return 301 https://$server_name$request_uri;
}

server {
    listen 443 ssl http2;
    server_name your-domain.com;

    ssl_certificate /etc/letsencrypt/live/your-domain.com/fullchain.pem;
    ssl_certificate_key /etc/letsencrypt/live/your-domain.com/privkey.pem;

    location / {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

### 4. Set Up Monitoring

- Configure application logs
- Set up health check endpoints
- Monitor database performance
- Track application metrics

---

## 🔄 Continuous Deployment

### GitHub Actions Workflow

Create `.github/workflows/deploy.yml`:

```yaml
name: Deploy to Production

on:
  push:
    branches: [ main ]

jobs:
  deploy:
    runs-on: ubuntu-latest
    steps:
      - uses: actions/checkout@v2
      - name: Set up JDK 17
        uses: actions/setup-java@v2
        with:
          java-version: '17'
      - name: Build with Maven
        run: ./mvnw clean package -DskipTests
      - name: Deploy to server
        # Add your deployment script here
```

---

## 📈 Performance Optimization

1. **Database Optimization**
   - Enable query caching
   - Add appropriate indexes
   - Configure connection pooling

2. **Application Optimization**
   - Enable Thymeleaf caching
   - Configure compression
   - Implement caching strategies

3. **Server Optimization**
   - Configure JVM parameters
   - Set up load balancing
   - Enable CDN for static resources

---

## 🆘 Troubleshooting

### Application Won't Start

1. Check logs: `sudo journalctl -u culinary-platform -f`
2. Verify database connection
3. Check port availability: `sudo netstat -tlnp | grep 8080`

### Database Connection Issues

1. Verify MySQL is running
2. Check credentials in application-prod.properties
3. Test connection: `mysql -h hostname -u username -p`

### Performance Issues

1. Monitor JVM memory
2. Check database query performance
3. Review application logs for errors

---

## 📞 Support

For deployment issues, contact: your.email@example.com

---

**Remember:** Always test in a staging environment before deploying to production!
