# rag-kb-demo

企业 AI RAG 知识库实训项目，当前仓库包含 Spring Boot 后端和 Vue 3 + Vite 前端。

## 项目结构

```text
project_planning0716
├─ backend
│  └─ rag-kb-demo
└─ frontend
   └─ rag-kb-web
```

## 环境要求

建议使用以下版本或更高版本：

```text
JDK: 17
Maven: 3.9.x
Node.js: 20.x 或 22.x
npm: 10.x
```

本机已验证环境：

```text
Java 17.0.19
Maven 3.9.16
Node.js 22.23.1
```

## 启动后端

在 cmd 中执行：

```cmd
cd /d "D:\暑期实习技能培训\project_planning0716\backend\rag-kb-demo"
mvn spring-boot:run
```

后端默认地址：

```text
http://localhost:8080
```

也可以先打包：

```cmd
cd /d "D:\暑期实习技能培训\project_planning0716\backend\rag-kb-demo"
mvn package -DskipTests
java -jar target\rag-kb-demo-0.0.1-SNAPSHOT.jar
```

## 启动前端

在 cmd 中执行：

```cmd
cd /d "D:\暑期实习技能培训\project_planning0716\frontend\rag-kb-web"
npm.cmd install
npm.cmd run dev
```

前端默认地址：

```text
http://localhost:5173
```

前端接口地址配置在：

```text
frontend\rag-kb-web\.env
```

默认配置：

```text
VITE_API_BASE_URL=http://localhost:8080
```

修改 `.env` 后需要重启前端开发服务。

## 健康检查

后端健康检查接口：

```text
GET http://localhost:8080/api/health
```

浏览器直接访问：

```text
http://localhost:8080/api/health
```

正常返回：

```json
{"status":"ok"}
```

前端页面右上角会显示后端连接状态。后端不可用时显示：

```text
后端服务未连接
```

## 常见问题

### 1. 8080 端口被占用

现象：后端启动失败，提示端口 `8080` 已被占用。

处理方式一：结束占用端口的进程。

```cmd
netstat -ano | findstr :8080
taskkill /PID 进程ID /F
```

处理方式二：修改后端端口。

编辑：

```text
backend\rag-kb-demo\src\main\resources\application.yml
```

添加：

```yaml
server:
  port: 8081
```

如果后端端口改为 `8081`，前端 `.env` 也要改：

```text
VITE_API_BASE_URL=http://localhost:8081
```

然后重启前端和后端。

### 2. Node 版本不符合要求

现象：`npm.cmd install` 或 `npm.cmd run dev` 报 Node 版本过低。

查看版本：

```cmd
node -v
npm.cmd -v
```

建议安装 Node.js 20.x 或 22.x。安装后重新打开终端，再执行：

```cmd
cd /d "D:\暑期实习技能培训\project_planning0716\frontend\rag-kb-web"
npm.cmd install
npm.cmd run dev
```

### 3. Maven 依赖下载失败

现象：`mvn spring-boot:run` 或 `mvn package` 下载依赖失败。

先确认 Maven 和 Java：

```cmd
mvn -version
java -version
```

重新执行：

```cmd
cd /d "D:\暑期实习技能培训\project_planning0716\backend\rag-kb-demo"
mvn package -DskipTests
```

如果网络较慢，可以多执行一次，Maven 会复用已下载的本地缓存。

### 4. 前端无法访问后端接口

先确认后端是否正常：

```cmd
curl http://localhost:8080/api/health
```

或在浏览器打开：

```text
http://localhost:8080/api/health
```

如果能看到：

```json
{"status":"ok"}
```

说明后端正常。继续检查前端配置：

```text
frontend\rag-kb-web\.env
```

确认是：

```text
VITE_API_BASE_URL=http://localhost:8080
```

修改 `.env` 后必须重启前端：

```cmd
cd /d "D:\暑期实习技能培训\project_planning0716\frontend\rag-kb-web"
npm.cmd run dev
```

如果浏览器仍显示“后端服务未连接”，请重启后端。当前后端已配置允许 `localhost:5173` 访问 `/api/**`。

### 5. PowerShell 运行 npm 报脚本禁止

现象：

```text
无法加载文件 npm.ps1，因为在此系统上禁止运行脚本
```

处理方式：使用 `npm.cmd`。

```cmd
npm.cmd install
npm.cmd run dev
```

也可以在 VS Code 中将默认终端切换为 Command Prompt。
