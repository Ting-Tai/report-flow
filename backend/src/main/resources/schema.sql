-- ReportFlow 建表脚本（SQLite）
-- 每次启动都会执行一遍，全部用 IF NOT EXISTS，重复执行无副作用。
-- 说明：SQLite 默认不校验 VARCHAR 长度，统一用 TEXT；时间统一存本地时间字符串。

-- 规则模板：换客户只改这里的 JSON，不改代码
CREATE TABLE IF NOT EXISTS report_template (
    id           INTEGER PRIMARY KEY AUTOINCREMENT,
    name         TEXT    NOT NULL,
    columns_json TEXT,                -- 列映射：源表哪一列 → 目标表哪一列
    rules_json   TEXT,                -- 校验规则：必填 / 数值 / 日期格式 / 枚举
    summary_json TEXT,                -- 汇总规则：按什么分组、算哪些指标
    created_at   TEXT    NOT NULL DEFAULT (datetime('now', 'localtime'))
);

-- 上传文件元信息
CREATE TABLE IF NOT EXISTS report_file (
    id            INTEGER PRIMARY KEY AUTOINCREMENT,
    original_name TEXT    NOT NULL,   -- 用户看到的文件名
    stored_path   TEXT    NOT NULL,   -- 磁盘上的实际路径
    size          INTEGER,            -- 字节
    sheet_count   INTEGER,
    uploaded_at   TEXT    NOT NULL DEFAULT (datetime('now', 'localtime'))
);

-- 处理任务
CREATE TABLE IF NOT EXISTS report_task (
    id          INTEGER PRIMARY KEY AUTOINCREMENT,
    template_id INTEGER,              -- 可空：不套模板也能跑（走默认规则）
    file_ids    TEXT,                 -- 逗号分隔的文件 id
    status      TEXT    NOT NULL DEFAULT 'PENDING'
                CHECK (status IN ('PENDING', 'RUNNING', 'SUCCESS', 'FAILED')),
    progress    INTEGER NOT NULL DEFAULT 0
                CHECK (progress BETWEEN 0 AND 100),
    total_rows  INTEGER,
    error_rows  INTEGER,
    result_path TEXT,                 -- 生成的报表路径
    error_msg   TEXT,                 -- 失败原因（给用户看的中文）
    created_at  TEXT    NOT NULL DEFAULT (datetime('now', 'localtime')),
    finished_at TEXT
);

CREATE INDEX IF NOT EXISTS idx_task_created ON report_task (created_at DESC);
CREATE INDEX IF NOT EXISTS idx_task_status  ON report_task (status);
CREATE INDEX IF NOT EXISTS idx_file_uploaded ON report_file (uploaded_at DESC);
