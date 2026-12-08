# ReportFlow · Excel 报表自动化

> 把「每个月手工整理 Excel 的 3 小时」变成「上传文件 → 点一下 → 30 秒出结果」。

多个格式各异的 Excel 丢进来，自动完成**合并 → 清洗 → 校验 → 汇总 → 导出**，并把「哪几行有问题、为什么」一条条列清楚。

---

## 为什么不是「写个脚本」

| | 一次性脚本 | ReportFlow |
|---|---|---|
| 换个客户 | 改代码重写 | 改配置，10 分钟 |
| 甲方自己能用吗 | 不能，得找开发 | 能，网页操作 |
| 能卖几次 | 一次 | 多次 |
| 收费 | 几百 | 2000–8000 + 年维护 |

核心思路：**把「规则」从代码里抽出来放进数据库**（`report_template` 表的三个 JSON 字段），换客户只改配置。

---

## 它替掉的五件事

1. **合并** —— 多文件、多 sheet 拼成一张，自动跳过标题行和空行
2. **清洗** —— 统一日期/金额/百分比格式，去重，补空值
3. **校验** —— 必填、数值范围、日期区间、枚举值，逐行定位错误
4. **计算** —— 分组汇总、占比、同比环比、排名
5. **输出** —— 多 sheet 的 Excel（明细 / 汇总 / 错误清单）

> 校验错误清单是溢价点：甲方要的往往不是「帮我合并」，而是「合并完告诉我哪几行有问题」。

---

## 技术栈

| 层 | 选型 | 说明 |
|---|---|---|
| 后端 | Spring Boot 3.5.0 + JDK 21 | |
| Excel 读写 | **EasyExcel 4.0.3** | SAX 流式解析，10 万行不 OOM；POI 全量加载 5 万行就爆 |
| 持久层 | MyBatis-Plus 3.5.12 | Spring Boot 3 专用 starter |
| 数据库 | **SQLite 3** | 单文件、零安装，数据在 `%APPDATA%\ReportFlow\report_flow.db` |
| 前端 | Vue 3 + Vite + Element Plus | （开发中） |
| 图表 | ECharts 5 | （开发中） |
| 部署 | **jpackage 打成 exe** | 内置裁剪 JRE，双击启动，数据不出本机 |

---

## 目录结构

```
report-flow/
├── backend/                    # Spring Boot 后端
│   ├── src/main/java/com/example/reportflow/
│   │   ├── ReportFlowApplication.java
│   │   └── controller/HealthController.java
│   ├── src/main/resources/
│   │   ├── application.yml
│   │   └── schema.sql          # 三张表建表脚本（SQLite，启动自动执行）
│   └── pom.xml
├── frontend/                   # Vue3 前端（待开发）
└── README.md
```

---

## 快速开始

### 1. 不用装数据库

SQLite 是嵌入式的，**不需要安装任何数据库服务**。首次启动时程序会：

1. 自动创建 `%APPDATA%\ReportFlow\` 目录
2. 自动创建 `report_flow.db` 文件
3. 自动执行 `backend/src/main/resources/schema.sql` 建三张表

建表脚本用 `CREATE TABLE IF NOT EXISTS`，重复启动不会覆盖数据。想重置就删掉 `report_flow.db`。

三张表：`report_task`（处理任务）、`report_template`（规则模板）、`report_file`（上传文件），定义见 [schema.sql](backend/src/main/resources/schema.sql)。

### 2. 改配置（可选）

`backend/src/main/resources/application.yml`：

- `report.home`：数据根目录，默认 `%APPDATA%\ReportFlow`
- `report.storage.upload-dir` / `output-dir`：上传与结果目录

### 3. 跑起来

```bash
cd backend
mvn spring-boot:run
```

访问 <http://localhost:8080/api/health> 应返回：

```json
{"status":"ok","app":"report-flow","time":"2026-12-08 21:00:00"}
```

---

## 开发进度

- [x] 项目骨架
- [ ] 通用 Excel 读取器（表头自动识别、多 sheet）
- [ ] 多文件合并 + 清洗 + 去重
- [ ] 校验规则引擎 + 错误行定位
- [ ] 分组汇总
- [ ] 多 sheet 导出
- [ ] 上传 / 任务 / 结果接口
- [ ] Vue3 前端
- [ ] jpackage 打包 exe + 交付文档

---

## 可承接需求

基于这套代码，可以接：

- Excel 多表合并 / 数据清洗工具
- 月度报表自动生成（银行流水、门店周报、订单明细）
- 现有手工流程「脚本化 / 工具化」
- Spring Boot 后端接口开发、H5 页面开发

---

## 说明

代码里的表名、字段、示例数据均为虚构演示，不含任何真实业务数据。
