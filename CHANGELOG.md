## 2026-07-07 09:00 - 补充第二天上传准备记录
### 变更内容 — 新增 `docs/第二天Git环境与上传记录.md`，记录第二天 Git、Java、Maven 环境检查和远端上传计划
### 原因 — 按 2026 年 7 月 7 日计划推进 Git 学习、环境检查和仓库上传工作
### 影响范围 — 影响项目过程文档，不影响项目运行代码

## 2026-07-08 09:30 - 推进学院专业基础模块
### 变更内容 — 新增基础记录模型、学院模型、专业模型、内存数据存储类、基础数据接口和异常处理类，更新 `README.md`，新增 `docs/第三天小组记录.md`
### 原因 — 按第三天计划开始实现学院管理和专业管理基础接口，并记录当天小组过程
### 影响范围 — 影响学院、专业基础接口和第三天过程文档

## 2026-07-08 19:29 - 补充班级基础接口
### 变更内容 — 新增 `src/main/java/com/guandong/management/model/ClassInfo.java`，在 `src/main/java/com/guandong/management/controller/BasicDataController.java` 中增加班级列表和新增接口，并更新 `docs/第三天小组记录.md` 的班级完成情况
### 原因 — 按第三天分工补充莫东连负责的班级基础模型和班级接口
### 影响范围 — 影响 `/api/classes` 班级基础接口和基础数据初始化内容

## 2026-07-08 19:30 - 补充学生班级衔接计划
### 变更内容 — 新增 `docs/陈莉丹-学生班级衔接计划.md`，并更新 `docs/第三天小组记录.md` 的学生模块完成情况
### 原因 — 按第三天分工补充陈莉丹负责的学生字段与班级关联衔接计划
### 影响范围 — 影响第三天过程文档和后续学生模块开发依据，不影响运行代码

## 2026-07-08 23:12 - 修复首页无法查看问题
### 变更内容 — 新增 `src/main/resources/static/index.html`、`src/main/resources/static/styles.css`、`src/main/resources/static/app.js`，为学院、专业、班级模块提供可视化页面；更新 `src/main/java/com/guandong/management/controller/BasicDataController.java`，补充统计、关键字查询和删除接口；更新 `src/main/java/com/guandong/management/service/BasicDataStore.java`，支持查询、更新、删除和重复编号校验
### 原因 — 根路径 `/` 缺少静态首页会显示 Whitelabel 404，旧前端资源还依赖当前后端没有实现的统计和删除接口，导致项目无法通过浏览器正常查看和测试
### 影响范围 — 影响首页访问、学院管理、专业管理、班级管理的查询、新增、编辑、删除和统计展示，不涉及教师、学生模块
