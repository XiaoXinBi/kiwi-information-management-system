# 🥝 猕猴桃企业管理信息系统 (Kiwifruit MIS)

> 一款基于 Java Swing 的桌面端猕猴桃全产业链管理系统，覆盖品种种植、果园作业、产品加工、渠道销售、成本核算到收入结算的完整业务闭环。

---

## 📋 目录导航

- [项目简介](#-项目简介)
- [技术栈](#-技术栈)
- [系统架构](#-系统架构)
- [目录结构](#-目录结构)
- [数据库设计](#-数据库设计)
- [业务模块](#-业务模块)
- [快速开始](#-快速开始)
- [核心设计模式](#-核心设计模式)
- [开发指南](#-开发指南)
- [常见问题](#-常见问题)

---

## 🌟 项目简介

**猕猴桃企业管理信息系统** 是一款为猕猴桃种植与经营企业量身打造的桌面管理软件。系统采用经典 MVC 架构，通过数据库动态驱动菜单与功能按钮，实现了框架与业务的完全解耦。

### 核心特性

| 特性 | 说明 |
|------|------|
| 🌱 **全产业链覆盖** | 品种 → 种植 → 果园作业 → 加工 → 销售 → 成本 → 结算 |
| 🔐 **RBAC 权限模型** | 基于角色的访问控制，用户权限灵活配置 |
| 🔧 **动态菜单加载** | 菜单与功能从数据库动态读取，支持热扩展 |
| 🎯 **命令模式驱动** | 统一 Action 接口，新增业务无需修改框架代码 |
| 📊 **多表关联查询** | 果园-土地-种植-品种四表联动，提供完整业务视图 |

---

## 🛠 技术栈

| 分类 | 技术 | 版本 |
|------|------|------|
| **开发语言** | Java | 1.8+ |
| **GUI 框架** | Java Swing | - |
| **数据库** | Microsoft SQL Server | 2012+ |
| **JDBC 驱动** | sqljdbc.jar | - |
| **开发工具** | Eclipse / IntelliJ IDEA | - |
| **构建方式** | Eclipse JDT Builder | - |

---

## 🏗 系统架构

```
┌─────────────────────────────────────────────────────┐
│                   View 视图层                         │
│  LoginFrame · MainFrame · WelcomePanel               │
└────────────────────┬────────────────────────────────┘
                     │ ActionListener 事件驱动
                     ▼
┌─────────────────────────────────────────────────────┐
│                Control 控制层                         │
│  MenuListener → MisFunctionListener → Action        │
│  (菜单选择)     (功能按钮点击)        (命令执行)       │
└────────────────────┬────────────────────────────────┘
                     │ 调用
                     ▼
┌─────────────────────────────────────────────────────┐
│                 Model 模型层                         │
│  Entity → DAO接口 → DAOImpl → DBUtil                  │
└─────────────────────────────────────────────────────┘
```

### 数据流向

```
用户操作 → 事件监听 → Action.execute(panelWork)
                              │
                              ▼
                      DAOImpl (数据库操作)
                              │
                              ▼
                      SQL Server (数据存储)
```

---

## 📁 目录结构

```
kiwifruit_mis/
├── src/                              # 源代码根目录
│   ├── com/km/framework/
│   │   ├── control/                  # 控制层
│   │   │   ├── action/               #   Action 接口与实现
│   │   │   │   ├── Action.java       #     命令接口
│   │   │   │   └── org/              #     业务 Action（按模块）
│   │   │   └── listener/             #   事件监听器
│   │   │       ├── MenuListener.java
│   │   │       └── MisFunctionListener.java
│   │   ├── model/                    # 模型层
│   │   │   ├── dao/                  #   数据访问接口
│   │   │   │   ├── impl/             #     DAO 实现类
│   │   │   ├── entity/               #   实体类（25个）
│   │   │   └── util/                 #   工具类
│   │   │       └── DBUtil.java
│   │   └── view/                     # 视图层
│   │       ├── LoginFrame.java       #   登录窗口
│   │       ├── MainFrame.java        #   主窗口
│   │       └── WelcomePanel.java     #   欢迎面板
│   ├── images/                       # 图片资源
│   └── db.properties                 # 数据库连接配置
├── classes/                          # 编译输出（自动生成）
├── lib/
│   └── sqljdbc.jar                   # SQL Server JDBC 驱动
├── .gitignore                        # Git 忽略规则
└── README.md                         # 项目说明文档
```

---

## 🗄 数据库设计

### 连接配置

编辑 `src/db.properties` 配置数据库连接：

```properties
drive_class=com.microsoft.sqlserver.jdbc.SQLServerDriver
connection_url=jdbc:sqlserver://127.0.0.1:1433;DatabaseName=kiwifruit_mis
db_user=sa
db_password=sa
```

### 数据表一览

| 分类 | 表名 | 说明 |
|------|------|------|
| **系统管理** | `mis_user` | 用户账户信息 |
| | `menu` | 系统菜单（二级树形结构） |
| | `mis_function` | 功能按钮配置 |
| | `auth` | 角色-功能权限关联 |
| **品种/种植** | `kiwifruit` | 猕猴桃品种与价格 |
| | `orchard` | 果园基本信息 |
| | `land` | 果园下的土地信息 |
| | `planting_record` | 种植记录 |
| | `planting_plan` | 种植计划 |
| | `aor` | 果园作业记录（AOR） |
| **生产/加工** | `product` | 产品信息 |
| | `raw_material` | 原料信息 |
| | `processing_batch` | 加工批次 |
| | `inspection` | 检验记录 |
| **销售/客户** | `sales_channel` | 销售渠道 |
| | `customer_info` | 客户信息 |
| | `customer_order` | 客户订单 |
| **运输** | `transport_vehicle` | 运输车辆 |
| | `driver` | 司机信息 |
| | `transport_order` | 运输订单 |
| **财务** | `cost_accounting` | 成本核算 |
| | `cost_link_actual` | 实际成本（人工/材料/设备） |
| | `revenue_settlement` | 收入结算 |
| **人员** | `person` | 员工信息 |

### 核心 ER 关系

```
Orchard ──1:N──► Land ──1:N──► PlantingRecord ──N:1──► Kiwifruit
                                                        │
CustomerInfo ──1:N──► CustomerOrder ──1:1──► RevenueSettlement
                           │
                           ▼
                        Product

SalesChannel ──1:N──► CustomerOrder

ProcessingBatch ──1:1──► RawMaterial
       │
       ▼
   Inspection

TransportVehicle ──1:N──► Driver
```

---

## 💼 业务模块

系统按功能划分为以下业务模块，每个模块提供 **增/删/改/查/批量** 完整 CRUD 操作：

| 模块 | Action 前缀 | 功能描述 |
|------|-------------|---------|
| 🥝 **品种管理** | `Kiwifruit` | 猕猴桃品种信息维护 |
| 🏡 **果园管理** | `Orchard` | 果园、土地、种植记录管理 |
| 🔧 **果园作业** | `Aor` | 作业操作/时间/评估记录 |
| 🌱 **种植计划** | `PlantingPlan` | 品种/密度/产量规划 |
| 📦 **产品管理** | `Product` | 产品规格/数量/保质期 |
| 🛒 **销售渠道** | `Channel` | 渠道价格策略/业绩排名 |
| 👥 **客户管理** | - | 客户信息维护 |
| 📋 **订单管理** | `Order` | 客户订单跟踪 |
| 🚚 **运输管理** | `Torder` / `Vehicle` | 运输订单/车辆调度 |
| 💰 **成本管理** | `Cost` | 成本预算与实际核算 |
| 💵 **收入管理** | `Revenue` | 收入结算与财务记录 |
| 📊 **批量操作** | `Batch` | 批量增删改查 |
| ⚙️ **系统管理** | `MisUser` | 用户/角色/权限 |

### RBAC 权限模型

```
用户登录 → mis_user.roleId → auth 表 → mis_function(功能权限) → menu 表(菜单)
```

---

## 🚀 快速开始

### 环境准备

1. **JDK 1.8+**
   ```bash
   java -version
   ```

2. **SQL Server 2012+** 数据库
   ```sql
   -- 创建数据库
   CREATE DATABASE kiwifruit_mis;
   GO
   
   -- 配置用户名密码（默认 sa/sa）
   -- 或修改 src/db.properties 中的连接信息
   ```

3. **Eclipse / IntelliJ IDEA** 开发环境

### 编译与运行

**方式一：Eclipse 方式（推荐）**

1. 打开 Eclipse，`File → Import → Existing Projects into Workspace`
2. 选择本项目根目录
3. 右键项目 → `Build Path → Configure Build Path`，确保 `sqljdbc.jar` 已引入
4. 展开 `src/com/km/framework/view/LoginFrame.java`，右键 → `Run As → Java Application`

**方式二：命令行编译**

```bash
# 编译
cd kiwifruit_mis
javac -cp "lib/sqljdbc.jar" -d classes src/com/km/framework/**/*.java

# 运行
java -cp "classes;lib/sqljdbc.jar" com.km.framework.view.LoginFrame
```

### 首次登录

默认管理员账户（需预先在数据库 `mis_user` 表中配置）：

| 字段 | 说明 |
|------|------|
| `user_name` | 管理员用户名 |
| `user_pwd` | 管理员密码 |
| `role_id` | 角色ID，关联 `auth` 表配置功能权限 |

---

## 🔧 核心设计模式

### 1. 动态菜单 + 反射执行（最核心设计）

菜单和功能按钮全部从数据库动态加载，通过反射机制执行业务逻辑：

```
数据库 menu 表 ──► 一级/二级菜单
                    │
                    ▼
数据库 mis_function 表 ──► 功能按钮（含 function_class 全限定类名）
                    │
                    ▼
反射 Class.forName() ──► 实例化 Action ──► execute(panelWork)
```

**优点**：新增业务功能只需添加 Action 类 + 数据库配置，框架代码零修改。

### 2. 命令模式 (Command Pattern)

所有业务操作统一实现 `Action` 接口：

```java
public interface Action {
    void execute(JPanel panelWork);
}
```

### 3. DAO 模式

每个实体对应 DAO 接口 + DAOImpl 实现类，统一提供 CRUD 方法。

### 4. 观察者模式

Swing 事件机制：`MenuListener` → `MisFunctionListener` → `Action`

---

## 📝 开发指南

### 新增业务模块步骤

以新增「**XXX 管理**」模块为例：

**Step 1：创建数据库表**
```sql
CREATE TABLE xxx (
    id_xxx VARCHAR(20) PRIMARY KEY,
    xxx_name VARCHAR(50),
    xxx_status VARCHAR(20)
);
```

**Step 2：创建实体类** `src/com/km/framework/model/entity/Xxx.java`
```java
public class Xxx {
    private String xxxId;
    private String xxxName;
    private String xxxStatus;
    // getter/setter/构造器...
}
```

**Step 3：创建 DAO 接口和实现**
- `XxxDAO.java`（接口）
- `impl/XxxDAOImpl.java`（实现）

**Step 4：创建 Action 类**（继承统一模式）
- `XxxCreateAction.java`（增加）
- `XxxQueryAction.java`（查询）
- `XxxModifyAction.java`（修改）
- `XxxDeleteAction.java`（删除）

**Step 5：配置数据库菜单**
```sql
INSERT INTO menu (id_menu, menu_name, menu_memo) VALUES ('XX', 'XXX管理', '系统菜单');
INSERT INTO mis_function (id_function, function_name, function_class, menu_id) 
VALUES ('XX01', '增加', 'com.km.framework.control.action.org.XxxCreateAction', 'XX');
INSERT INTO auth (role_id, function_id) VALUES ('R001', 'XX01');
```

**完成！** 重新登录后即可在菜单中看到新模块。

### 代码规范

| 项目 | 规范 |
|------|------|
| 命名 | 实体类与数据库表对应，驼峰命名 |
| 编码 | UTF-8 |
| 异常 | 使用 try-catch-finally 处理，资源在 finally 中关闭 |
| 注释 | 中文注释，关键逻辑需说明 |
| SQL | 使用参数化查询避免注入风险 |

---

## ❓ 常见问题

### Q1: 启动报错 "java.lang.ClassNotFoundException: com.microsoft.sqlserver.jdbc.SQLServerDriver"
**A**: 确保 `lib/sqljdbc.jar` 已加入项目构建路径。Eclipse 中：右键项目 → `Build Path → Add External JARs`。

### Q2: 登录报错 "连接数据库失败"
**A**: 检查以下几点：
1. SQL Server 服务是否已启动
2. `src/db.properties` 中连接地址、用户名、密码是否正确
3. SQL Server 是否开启 TCP/IP 协议（SQL Server Configuration Manager）
4. 数据库 `kiwifruit_mis` 是否已创建

### Q3: 菜单不显示功能按钮
**A**: 系统使用 RBAC 权限模型，检查：
1. 当前用户的 `role_id` 是否在 `auth` 表中有对应记录
2. `auth` 表中的 `function_id` 是否在 `mis_function` 中存在
3. `mis_function` 的 `menu_id` 是否与点击的菜单 ID 匹配

### Q4: 中文显示乱码
**A**: 确保源码文件编码为 UTF-8：Eclipse → `Window → Preferences → General → Workspace → Text file encoding` 设置为 UTF-8。

### Q5: 如何添加新用户？
**A**: 在 `mis_user` 表中插入记录：
```sql
INSERT INTO mis_user (id_user, user_name, user_pwd, user_memo, role_id)
VALUES ('U001', '张三', '123456', '系统管理员', 'R001');
```

---

## 📄 许可说明

本项目仅供学习与研究使用。

---

<p align="center">
  <strong>🥝 Kiwifruit MIS</strong> — 让猕猴桃管理更简单
</p>
