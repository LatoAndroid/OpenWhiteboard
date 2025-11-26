# OpenWhiteboard (项目代号)

## 🎨 项目简介 (Introduction)

现在还没开始做，终极目标是做一个白板应用。
OpenWhiteboard 是一个基于现代 Android 架构构建的应用程序框架。本项目旨在提供一个稳健、可扩展、易于维护的基础骨架，专注于实现清晰的职责分离和高效的开发流程。

---

## 🛠️ 技术栈 (Tech Stack)

本项目完全基于 Kotlin 语言，并采用了最新的 Jetpack 库：

* **语言:** [Kotlin 2.0.21](https://kotlinlang.org/)
* **UI 框架:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (拥抱声明式 UI)
* **架构模式:** MVVM (Model-View-ViewModel) + Clean Architecture (DDD 思想)
* **依赖注入:** [Dagger Hilt](https://developer.android.com/training/dependency-injection/hilt-android) (应用级 DI)
* **异步编程:** [Kotlin Coroutines & Flow](https://kotlinlang.org/docs/coroutines-guide.html)
* **网络:** [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/)
* **本地存储:** [Room](https://developer.android.com/jetpack/androidx/releases/room) (数据库) 和 [DataStore](https://developer.android.com/topic/libraries/architecture/datastore) (偏好设置/Token)
* **图片加载:** [Coil](https://github.com/coil-kt/coil)

---

## 🏛️ 架构概览 (Architecture Overview)

项目采用**模块化 (Modularization)** 结构，严格区分**核心层**和**业务层**，以实现高内聚、低耦合。

### 1. 模块结构

| 模块类别 | 模块名称 | 职责描述 |
| :--- | :--- | :--- |
| **应用入口** | `:app` | 依赖注入根、全局导航图 (NavHost)、Application 入口。 |
| **核心层** | `:core:model` | 纯 Kotlin 数据模型 (KMP-Ready)。 |
| | `:core:designsystem` | 统一的 Compose 主题、颜色、字体、通用 UI 组件。 |
| | `:core:network` | Retrofit 配置、API 接口定义。 |
| | `:core:datastore` | Token、用户偏好等键值存储。 |
| | `:core:database` | Room 数据库配置、Entities 和 DAOs。 |
| | `:core:data` | **Repository (仓库模式)**：协调 Network、DB、DataStore，提供统一数据源。 |
| | `:core:common` | 扩展函数、BaseViewModel、Result 封装、导航路由定义。 |
| **业务层** | `:feature:splash` | 启动逻辑：判断登录状态并跳转。 |
| | `:feature:auth` | 登录/注册逻辑与 UI。 |
| | `:feature:home` | 主页/仪表盘逻辑与 UI。 |

### 2. 数据流 (UDF)

本项目遵循 **单向数据流 (Unidirectional Data Flow)** 原则：
`UI (Composable) -> ViewModel -> Repository -> Data Sources