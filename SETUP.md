# Setup Instructions

## Prerequisites Installation

### Install Java 17

**Windows:**
1. Download Java 17 from [Oracle](https://www.oracle.com/java/technologies/downloads/#java17) or [Adoptium](https://adoptium.net/)
2. Run the installer
3. Verify installation: `java -version`

### Install Maven

**Windows:**
1. Download Maven from [Apache Maven](https://maven.apache.org/download.cgi)
2. Extract to `C:\Program Files\Apache\maven`
3. Add to PATH: `C:\Program Files\Apache\maven\bin`
4. Verify installation: `mvn -version`

**Alternative: Use Maven Wrapper (Recommended)**

The project includes Maven Wrapper which downloads Maven automatically:

```bash
# Windows
mvnw.cmd clean install

# Linux/Mac
./mvnw clean install
```

## Build and Run

### 1. Build the project

```bash
mvn clean install
```

### 2. Run tests

```bash
mvn test
```

### 3. Run the application

```bash
mvn spring-boot:run
```

### 4. Access the application

Open browser: `http://localhost:8080`

## IDE Setup

### IntelliJ IDEA
1. Open project folder
2. IntelliJ will auto-detect Maven project
3. Wait for dependencies to download
4. Run `SmartResumeAnalyzerApplication.java`

### VS Code
1. Install "Extension Pack for Java"
2. Open project folder
3. VS Code will detect Maven project
4. Use Run/Debug buttons

## Troubleshooting

### Maven not found
- Ensure Maven is in PATH
- Or use Maven Wrapper: `mvnw.cmd` (Windows) or `./mvnw` (Linux/Mac)

### Java version mismatch
- Verify Java 17+: `java -version`
- Set JAVA_HOME environment variable

### Dependencies not downloading
- Check internet connection
- Clear Maven cache: `mvn dependency:purge-local-repository`
