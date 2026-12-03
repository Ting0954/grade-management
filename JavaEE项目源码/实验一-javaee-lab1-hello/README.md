# javaee-lab1-hello（实验一配套项目）

技术基线：**JavaEE8（`javax.servlet.*`）+ Tomcat9 + JDK8 + Maven**。
禁止使用 Tomcat10+，禁止出现 `jakarta.*` 包名。

## 一、用 IntelliJ IDEA 打开

1. IDEA → **File → Open** → 选择本文件夹 `javaee-lab1-hello`（含 `pom.xml`）→ **Open as Project**。
2. **File → Project Structure → Project**：SDK 选 `1.8`（`D:\jdk1.8.0`），Language level 选 `8`。
3. 等待 Maven 自动导入依赖（`javax.servlet-api:4.0.1`，scope=provided）。若未自动导入，右键 `pom.xml` → **Maven → Reload project**。

## 二、方式 A：IDEA 内部署到 Tomcat9（推荐）

1. **Run → Edit Configurations → + → Tomcat Server → Local**。
2. **Application server** 选择 `D:\tomcat\apache-tomcat-9.0.121`；JRE 选 `1.8`。
3. 切到 **Deployment** 标签 → **+ → Artifact** → 选择 `javaee-lab1-hello:war exploded`。
4. **Application context** 设为 `/javaee-lab1-hello`。
5. 启动后浏览器访问：
   - http://localhost:8080/javaee-lab1-hello/hello
   - http://localhost:8080/javaee-lab1-hello/hello?name=母函嫣
   - http://localhost:8080/javaee-lab1-hello/

## 三、方式 B：手动把 WAR 放入 webapps

1. IDEA 右侧 Maven 面板 → Lifecycle → 依次双击 `clean`、`package`；或在项目根目录执行：
   ```
   mvn clean package
   ```
2. 构建成功后，在 `target\` 下得到 `javaee-lab1-hello.war`。
3. 把该 WAR 复制到 `D:\tomcat\apache-tomcat-9.0.121\webapps\`。
4. 运行 `D:\tomcat\apache-tomcat-9.0.121\bin\startup.bat` 启动 Tomcat，Tomcat 会自动解压部署。
5. 访问 http://localhost:8080/javaee-lab1-hello/hello

## 四、验证要点

- `/hello` 页面显示服务器当前时间、自定义信息和 `name` 参数。
- IDEA/Tomcat 控制台依次出现 `init()`、`service()` 日志；停止应用时出现 `destroy()` 日志。
- 首页 `index.jsp` 表单可提交到 `/hello`。

## 五、常见问题

- **404 Not Found**：检查地址栏上下文路径 `/javaee-lab1-hello`、`@WebServlet(urlPatterns={"/hello"})` 映射是否一致，以及 Tomcat 是否启动、应用是否部署成功。
- **中文乱码**：Servlet 已设置 `text/html;charset=UTF-8`；同时确认 IDEA 文件编码为 UTF-8（Settings → Editor → File Encodings）。
- **8080 端口被占用**：修改 `D:\tomcat\apache-tomcat-9.0.121\conf\server.xml` 中 `Connector port="8080"`。
- **不要把 `javax.servlet-api` 的 scope 改成 compile**：它由 Tomcat9 运行时提供，必须保持 `provided`，否则 WAR 内会重复打包 servlet-api 引发冲突。
