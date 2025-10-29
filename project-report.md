前后端分离通讯录项目报告

1. 引言

1.1 项目目标与范围

本项目旨在构建一个功能完善、多用户的通讯录应用。核心目标是实践并掌握现代Web开发中的前后端分离架构。项目范围包括用户认证（注册与登录）和核心的联系人管理功能（增、删、改、查），并包含搜索和分页等高级功能。

1.2 技术栈

后端: Java 1.8, Spring Boot 2.7.5, Spring Data JPA, MySQL 5.7+

前端: Vue.js 3, Vue Router, Pinia, Axios, Element Plus UI库

开发工具: IntelliJ IDEA, VS Code, Maven

2. 系统架构设计

2.1 前后端分离模型

本项目严格遵循前后端分离的设计思想。

前端 (客户端): 一个运行在浏览器中的Vue.js单页面应用(SPA)，负责UI渲染和用户交互。

后端 (服务端): 一个Spring Boot应用，通过RESTful API暴露业务逻辑和数据接口。它不关心前端的具体实现。

数据库: MySQL数据库，作为持久化层，存储所有用户和联系人数据。

通讯: 前后端之间通过HTTP协议进行通讯，数据交换格式为JSON。

2.2 高层架构图

[ 用户浏览器 (Vue.js) ] <--- HTTP/JSON ---> [ Web服务器 (Spring Boot) ] <--- JDBC ---> [ MySQL数据库 ]


3. 数据库设计

3.1 实体关系图 (ERD)

本系统包含两个核心实体：用户(User) 和 联系人(Contact)。

一个用户可以拥有多个联系人。

一个联系人只属于一个用户。
这是一个典型的一对多关系。

+-----------+       1      N      +-------------+
|   User    |--------------------|   Contact   |
+-----------+                     +-------------+
| PK id     |                     | PK id       |
| username  |                     | FK user_id  |
| password  |                     | name        |
+-----------+                     | phoneNumber |
                                  | email       |
                                  | address     |
                                  +-------------+


3.2 数据库表结构

users 表
| 列名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | 用户唯一标识 |
| username | VARCHAR(255) | NOT NULL, UNIQUE | 用户名 |
| password | VARCHAR(255) | NOT NULL | 加密后的密码 |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | 创建时间 |

contacts 表
| 列名 | 数据类型 | 约束 | 描述 |
| :--- | :--- | :--- | :--- |
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | 联系人唯一标识 |
| user_id | BIGINT | NOT NULL, FOREIGN KEY (users.id) | 所属用户的外键 |
| name | VARCHAR(255) | NOT NULL | 姓名 |
| phone_number | VARCHAR(50) | NOT NULL | 电话号码 |
| email | VARCHAR(255) | NULL | 邮箱（可选） |
| address | VARCHAR(255) | NULL | 地址（可选） |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | 创建时间 |

4. API 设计

所有API均遵循统一的JSON返回格式: { "code": ..., "message": "...", "data": ... }

功能

HTTP方法

URI

描述

请求体 (JSON)

成功响应 (200 OK)

用户注册

POST

/api/users/register

创建新用户

{ "username": "...", "password": "..." }

{"code":200, "message":"...", "data":null}

用户登录

POST

/api/users/login

用户认证，返回Token

{ "username": "...", "password": "..." }

{"code":200, "message":"...", "data":{"token":"..."}}

获取联系人

GET

/api/contacts

获取分页/搜索的联系人列表

N/A

{"code":200, "message":"...", "data":{...}}

新增联系人

POST

/api/contacts

为当前用户创建新联系人

{ "name":"...", "phoneNumber":"..." }

{"code":200, "message":"...", "data":{...}}

更新联系人

PUT

/api/contacts/{id}

根据ID更新联系人信息

{ "name":"...", "phoneNumber":"..." }

{"code":200, "message":"...", "data":{...}}

删除联系人

DELETE

/api/contacts/{id}

根据ID删除联系人

N/A

{"code":200, "message":"...", "data":null}

5. 实现细节

5.1 后端关键实现

分层架构: 项目采用 Controller - Service - Repository 的经典三层架构，职责清晰，易于维护。

密码安全: 使用Spring Security的BCryptPasswordEncoder对用户密码进行哈希加密存储，确保了密码的安全性。

数据隔离: 在ContactService的所有方法中，都强制传入userId作为查询和操作的必要条件，从根本上保证了用户只能访问自己的数据。

认证机制: 实现了一个基于内存的TokenService来模拟JWT认证流程。用户登录后获得Token，后续所有需要权限的请求都必须在请求头中携带此Token。

全局异常处理: 通过@ControllerAdvice实现全局异常处理器，统一处理参数校验、资源未找到、认证失败等异常，并返回标准化的JSON错误信息。

5.2 前端关键实现

单文件应用: 为了简化部署和演示，整个前端应用被构建在一个index.html文件中，通过CDN引入Vue、Element Plus等依赖库。

状态管理: 使用Pinia管理全局用户状态（主要是认证Token）。Token同时存储在localStorage中，以实现持久化登录。

API封装: 使用Axios进行HTTP请求，并通过设置请求拦截器（interceptor），自动为每个发往后端的请求附加上Authorization头，简化了组件内的代码。

路由保护: 利用Vue Router的导航守卫router.beforeEach，在每次路由跳转前检查用户登录状态。如果用户未登录就尝试访问受保护的页面（如通讯录主页），会被自动重定向到登录页。

组件化: 页面被拆分为Login, Register, ContactList等逻辑组件，并通过可复用的弹窗组件来处理新增和编辑操作，提高了代码的复用性。

6. 系统使用指南

6.1 环境准备

安装JDK 1.8+

安装Maven 3.6+

安装MySQL 5.7+

安装Node.js 16+ (虽然本项目前端为单文件，但这是Vue开发的标准环境)

安装一个代码编辑器如IntelliJ IDEA (后端) 和 VS Code (前端)。

6.2 部署步骤

数据库: 打开MySQL客户端，执行项目根目录下的database.sql脚本，创建数据库address_book_db和所需的表。

后端:

打开后端项目backend/。

修改src/main/resources/application.properties文件，将数据库的用户名和密码改为你自己的配置。

在项目根目录运行mvn spring-boot:run或通过IDE启动AddressBookApplication。

前端:

用浏览器（推荐Chrome）直接打开frontend/index.html文件。

即可看到登录页面。

6.3 功能截图

(此处应附上系统各主要功能的截图，如登录页、注册页、通讯录主页、新增/编辑弹窗、搜索结果等)

7. 总结与反思

通过本次项目，我深入实践了前后端分离的开发模式。从系统设计、数据库建模、API定义到前后端编码实现，我对一个完整的Web应用开发流程有了更全面的理解。

后端: 学会了如何利用Spring Boot快速构建RESTful API，并通过分层设计和依赖注入来组织代码。对JPA的数据操作和密码安全处理有了更深刻的认识。

前端: 掌握了Vue 3的组合式API（Composition API），并学会使用Vue Router进行路由管理，Pinia进行状态管理。通过封装Axios服务，体会到了模块化开发在前端项目中的重要性。

最大的挑战在于确保前后端之间的接口契约得到严格遵守，以及实现一个安全可靠的数据隔离方案。通过这个项目，我的全栈开发能力得到了显著提升。