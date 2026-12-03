# JavaEE 课程八次实验作业总览

> 2024 级软件工程 2 班　母函嫣（学号 24110741071）
> 技术基线：JavaEE 8（javax.servlet 4.0.1 / JSP 2.3.3 / JSTL 1.2）、JDK 8、Maven 3.9、Tomcat 9、MySQL
> 本目录汇总八次实验的**实验报告、原始截图与项目源码**。仓库根目录原有的成绩管理系统为早前上传内容，予以保留。

## 一、实验报告（`JavaEE实验报告/`）

| 实验 | 主题 | 报告文件 |
| --- | --- | --- |
| 实验一 | JavaEE8 环境搭建与 Servlet 基础 | [实验一](JavaEE实验报告/实验一-JavaEE8环境搭建与Servlet基础-实验报告.docx) |
| 实验二 | JSP/Servlet MVC 与 JDBC CRUD 实践 | [实验二](JavaEE实验报告/实验二-JSP_ServletMVC与JDBC_CRUD实践-实验报告.docx) |
| 实验三 | 会话、过滤器、JSTL 与分层重构 | [实验三](JavaEE实验报告/实验三-会话过滤器JSTL与分层重构-实验报告.docx) |
| 实验四 | AI 辅助编程与个人项目 MVP | [实验四](JavaEE实验报告/实验四-AI辅助编程与个人项目MVP-实验报告.docx) |
| 实验五 | 核心业务闭环与首次外部部署 | [实验五](JavaEE实验报告/实验五-核心业务闭环与首次外部部署-实验报告.docx) |
| 实验六 | 配对编程与搭档项目首次部署 | [实验六](JavaEE实验报告/实验六-配对编程与搭档项目首次部署-实验报告.docx) |
| 实验七 | 双向部署确认与项目部署加固 | [实验七](JavaEE实验报告/实验七-双向部署确认与项目部署加固-实验报告.docx) |
| 实验八 | GitHub 最终项目提交与课程总结 | [实验八](JavaEE实验报告/实验八-GitHub最终项目提交与课程总结-实验报告.docx) |

## 二、截图证据（`JavaEE截图证据/`）

实验一至实验七的运行截图按实验分目录存放（实验八复用实验五截图，报告内已内嵌全部配图）。

## 三、项目源码（`JavaEE项目源码/`）

| 目录 | 对应实验 | 说明 |
| --- | --- | --- |
| `实验一-javaee-lab1-hello` | 实验一 | Servlet 入门 Hello 项目（Maven） |
| `实验一-LoginDemo` | 实验一 | 早期 Servlet 登录练习（WebContent 结构） |
| `实验二-javaee-lab2-score` | 实验二 | JSP+Servlet+JDBC 成绩 CRUD |
| `实验三-javaee-lab3-score` | 实验三 | 会话/过滤器/JSTL/分层重构成绩系统 |
| `实验四至八-campus-lost-found` | 实验四~八 | 本人主项目「校园失物招领系统」最终版 |
| `实验六-partner-grade-system` | 实验六 | 搭档项目 grade-system 的本机部署副本 |

## 四、本人主项目：校园失物招领系统

- 独立公开仓库：<https://github.com/Ting0954/campus-lost-found>（main 分支，15 次提交）
- 技术栈：JavaEE 8 / javax.servlet / JSP / JSTL / JDBC / MySQL 5.6 / Tomcat 9 / Maven
- 演示账号：`admin / 123456`（管理员）、`student / 123456`（普通用户）；数据库口令以 `saltHex:hashHex` 加盐散列存储
- 部署步骤见项目内 `README.md` 与 `DEPLOY.md`；数据库初始化脚本 `sql/init.sql`，配置模板 `config/db.properties.template`

## 五、实验六搭档项目说明

- 搭档仓库：<https://github.com/grade-system/grade-system>（public，JavaEE 8 基线）
- 本机部署：MySQL 导入 `sql/init.sql`（12 用户 / 10 学生 / 60 成绩），`mvn clean package` 后将 war 部署到 Tomcat 9，上下文 `/grade-system`
- 测试账号：教师 `teacher01 / 123456`、学生 `student01 / 123456`

## 六、复现方式

1. 安装 JDK 8、Maven、Tomcat 9、MySQL 5.6/8.0；
2. 对各项目执行 `mvn clean package`，将 `target/*.war` 复制到 Tomcat `webapps/`；
3. 按各项目 `sql/init.sql` 初始化数据库，按需复制 `db.properties.template` 为 `db.properties` 并填写本机数据库口令；
4. 启动 Tomcat，访问对应上下文路径。

> 说明：实验六「搭档部署本人项目」的双向确认、实验五第二设备外部访问截图、DEPLOY.md 他人独立复现等客观受限项，已在对应实验报告中据实标注，未伪造证据。
