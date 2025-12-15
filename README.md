# Azure File Storage Application

A Spring Boot web application for file storage management using **Microsoft Azure Blob Storage**. This project demonstrates cloud integration, file upload/download capabilities, and deployment to Azure App Service.

## 🌐 Live Demo

**Access the application here:** [https://filestorageapp2025-b5cxdxedgdb3eth5.francecentral-01.azurewebsites.net](https://filestorageapp2025-b5cxdxedgdb3eth5.francecentral-01.azurewebsites.net)

## 📋 Features

- ☁️ **Cloud Storage**: Files are stored in Microsoft Azure Blob Storage
- 📤 **Upload Files**: Upload any file type (up to 10MB)
- 📥 **Download Files**: Download files directly from Azure storage
- 📂 **List Files**: View all uploaded files with size information
- 🗑️ **Delete Files**: Remove files from Azure storage
- 🎨 **Modern UI**: Clean and responsive web interface
- 🔒 **Secure**: Files are securely stored in Azure with proper authentication

## 🛠️ Technologies Used

### Backend
- **Java 17**
- **Spring Boot 3.x**
- **Spring Web MVC**
- **Thymeleaf** (Template Engine)
- **Azure Storage Blob SDK** (v12.25.0)
- **Maven** (Build Tool)

### Cloud Services
- **Microsoft Azure App Service** (Web Hosting)
- **Azure Blob Storage** (File Storage)
- **Azure Storage Account** (Data Management)

### Tools
- **VS Code** / **Spring Tool Suite** (IDE)
- **Git** (Version Control)
- **Azure CLI** / **Azure Portal** (Deployment)

## 📁 Project Structure

```
AzureFileStorage/
├── src/
│   ├── main/
│   │   ├── java/com/mql/cloud/
│   │   │   ├── AzureFileStorageApplication.java
│   │   │   ├── config/
│   │   │   │   └── StorageConfig.java
│   │   │   ├── controllers/
│   │   │   │   └── FileController.java
│   │   │   ├── models/
│   │   │   │   └── FileModel.java
│   │   │   └── services/
│   │   │       ├── FileStorageService.java
│   │   │       ├── FileStorageServiceAzure.java
│   │   │       └── FileStorageServiceDefault.java
│   │   └── resources/
│   │       ├── application.properties
|   |       ├── static/
│   │       |   ├── css
|   |       |   └── images
│   │       └── templates/
│   │           └── index.html
│   └── test/
├── pom.xml
└── README.md
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Azure Account (Free tier available)
- Git

### Local Setup

1. **Clone the repository**
```bash
git clone https://github.com/wissal65/AzureFileStorage.git
cd AzureFileStorage
```

2. **Configure Azure Storage**

Create or update `src/main/resources/application.properties`:

```properties
spring.application.name=AzureFileStorage
spring.servlet.multipart.max-file-size=10MB
spring.servlet.multipart.max-request-size=10MB

# Azure Blob Storage Configuration
azure.storage.connection.string=YOUR_AZURE_CONNECTION_STRING
azure.storage.container.name=YOUR_CONTAINER_NAME
```

3. **Get Azure Connection String**
   - Go to [Azure Portal](https://portal.azure.com)
   - Navigate to your Storage Account
   - Go to "Access keys"
   - Copy the connection string

4. **Build the project**
```bash
mvn clean install -DskipTests
```

5. **Run locally**
```bash
mvn spring-boot:run
```

6. **Access the application**
```
http://localhost:8080
```

## ☁️ Azure Deployment

### Create Azure Resources

1. **Storage Account**
   - Create a Storage Account in Azure Portal
   - Create a container (e.g., "uploads" or "files")
   - Copy the connection string

2. **App Service**
   - Create a Web App (Linux, Java 17, Java SE)
   - Choose your preferred region (e.g., France Central)
   - Select pricing tier (Free F1 or Basic B1)

### Deploy Using Maven

1. **Update `pom.xml`** with your Azure details:
```xml
<plugin>
    <groupId>com.microsoft.azure</groupId>
    <artifactId>azure-webapp-maven-plugin</artifactId>
    <version>2.13.0</version>
    <configuration>
        <resourceGroup>YOUR_RESOURCE_GROUP</resourceGroup>
        <appName>YOUR_APP_NAME</appName>
        <region>francecentral</region>
        <!-- ... -->
    </configuration>
</plugin>
```

2. **Deploy**
```bash
mvn azure-webapp:deploy
```

3. **Configure App Service**
   - In Azure Portal, go to your App Service
   - Navigate to "Configuration" → "Application settings"
   - Add:
     - `azure.storage.connection.string` = Your connection string
     - `azure.storage.container.name` = Your container name
   - Save and restart

## 📸 Screenshots

### Main Interface
Upload, view, and manage your files through a clean web interface.
![Main Interface](screenshots/home-page.png)

### Azure Storage
Files are securely stored in Azure Blob Storage.
![Azure Storage](screenshots/azure-storage.png)
## 🔧 Configuration

### Application Properties

| Property | Description | Example |
|----------|-------------|---------|
| `azure.storage.connection.string` | Azure Storage connection string | `DefaultEndpointsProtocol=https;...` |
| `azure.storage.container.name` | Blob container name | `uploads` or `files` |
| `spring.servlet.multipart.max-file-size` | Maximum file upload size | `10MB` |

### Environment Variables (Azure)

Set these in Azure App Service Configuration:
- `azure.storage.connection.string`
- `azure.storage.container.name`

## 🎯 Key Learning Outcomes

This project demonstrates:
- ✅ Spring Boot application development
- ✅ Integration with Azure Cloud Services
- ✅ RESTful API design
- ✅ File upload/download handling
- ✅ Cloud deployment and configuration
- ✅ Maven project management
- ✅ Azure SDK usage

## 🙏 Acknowledgments

- Microsoft Azure for cloud services
- Spring Boot community
- Azure SDK for Java team

---

**⭐ If you found this project helpful, please give it a star!**