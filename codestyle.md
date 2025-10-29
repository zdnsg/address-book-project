项目编码规范 (Code Style Guide)

主要参考来源:

Java (后端): Google Java Style Guide

JavaScript / Vue.js (前端): Vue.js Official Style Guide & Airbnb JavaScript Style Guide

本规范旨在确保项目代码的一致性、可读性和可维护性。所有团队成员应遵循此规范。

Ⅰ. 通用规范 (General)

适用于所有代码 (Java & JavaScript)。

命名 (Naming):

使用有意义的、清晰的英文单词命名。

避免使用无意义或过于简短的缩写。

常量名使用 UPPER_SNAKE_CASE (例如 MAX_CONNECTIONS)。

其他遵循各语言的具体规范 (见下文)。

格式化 (Formatting):

缩进: 使用 4 个空格 进行缩进，禁止使用 Tab 字符。

行长度: 尽量保持每行代码不超过 100-120 个字符。

大括号 ({}): 左大括号 ({) 不换行，右大括号 (}) 单独一行（K&R 风格）。

// Java 示例
if (condition) {
    doSomething();
} else {
    doSomethingElse();
}


// JavaScript 示例
if (condition) {
  doSomething();
} else {
  doSomethingElse();
}


空格: 在操作符 (+, -, *, /, =, ==, ===, etc.), 逗号 (,), 分号 (;) 后面添加空格。括号 ((), [], {}) 内侧不加空格。

注释 (Comments):

对复杂的逻辑、重要的决策或临时的解决方案添加必要的注释。

注释应解释代码 为什么 (why) 这样做，而不是 做了什么 (what) (代码本身应该自解释 what)。

Java 中使用 Javadoc (/** ... */) 为公共 API (类、方法) 添加文档注释。

避免无用或过时的注释。提交代码前清理 // TODO: 注释或创建对应的任务。

代码简洁性:

避免冗余代码 (DRY - Don't Repeat Yourself)。

保持函数/方法短小精悍，专注于单一职责 (SRP - Single Responsibility Principle)。

尽早返回 (Early Return) 以减少嵌套。

Ⅱ. Java (后端 - Spring Boot)**

基于 Google Java Style Guide。

源文件结构:

文件编码：UTF-8。

文件顺序：许可证/版权信息 (如有) -> package 语句 -> import 语句 -> 一个顶级类 (class, interface, enum)。

Import 语句:

不使用通配符导入 (import java.util.*;)，除非是静态导入 (import static ...*)。

导入顺序：所有 static 导入 -> 所有非 static 导入。按包名的 ASCII 顺序排列。

命名约定:

包名 (Package names): lower_snake_case (全小写，下划线分隔，但通常是单个单词如 com.example.addressbook.controller)。

类/接口/枚举名 (Class/Interface/Enum names): PascalCase (大驼峰，例如 AddressBookApplication, ContactService)。

方法名 (Method names): camelCase (小驼峰，例如 getContacts, registerUser)。

变量名 (Variable names): camelCase (小驼峰，例如 userId, contactDto)。

常量名 (Constant names): UPPER_SNAKE_CASE (例如 MAX_RETRIES)。

编程实践:

@Override 注解: 始终在覆盖父类或实现接口方法时使用 @Override。

异常处理: 不要捕获顶级的 Exception 或 Throwable (除非必要)，尽量捕获具体的异常。不要忽略异常 (空的 catch 块)。

访问修饰符: 最小化类和成员的可见性 (优先 private)。

成员顺序: 建议顺序：static 字段 -> 实例字段 -> 构造函数 -> static 方法 -> 实例方法。 公共方法优先于私有方法。

Lombok: 推荐使用 @Data, @Getter, @Setter, @NoArgsConstructor, @AllArgsConstructor 等注解减少样板代码，但需理解其背后原理。

Spring Boot 注解: 合理使用 @Service, @Repository, @Controller, @RestController, @Autowired, @Configuration, @Bean, @Value 等。

Ⅲ. JavaScript / Vue.js (前端)**

基于 Vue.js Official Style Guide 和 Airbnb JavaScript Style Guide。

通用 JavaScript (参考 Airbnb):

变量声明: 优先使用 const，只有当变量需要被重新赋值时才使用 let。禁止使用 var。

箭头函数 (=>): 优先使用箭头函数，除非需要 this 指向特定上下文 (如类的方法)。

模块 (import/export): 使用 ES6 模块语法。

解构赋值: 积极使用对象和数组解构来简化代码。

字符串: 优先使用模板字符串 (`...`) 而不是字符串拼接 (+)。

命名:

变量/函数名: camelCase (小驼峰)。

类/构造函数/Vue组件名: PascalCase (大驼峰)。

常量名: UPPER_SNAKE_CASE。

比较: 使用 === 和 !== 进行严格比较，禁止使用 == 和 !=。

Vue.js 特定 (参考 Vue 官方风格指南):

组件命名:

单文件组件 (.vue 文件) 文件名使用 PascalCase.vue (例如 ContactList.vue) 或 kebab-case.vue (例如 contact-list.vue)，项目内保持一致。

在模板中使用组件时，推荐使用 PascalCase (例如 <ContactList />) 或 kebab-case (例如 <contact-list />)，项目内保持一致。

Prop 定义:

Prop 名称在 JS 中使用 camelCase，在模板中使用 kebab-case。

必须为 Prop 提供详细定义 (类型 type, 默认值 default, 是否必需 required)，而不是简单的字符串数组。

// 推荐
props: {
  status: {
    type: String,
    required: true,
    validator: value => ['syncing', 'synced', 'error'].includes(value)
  },
  contactData: {
    type: Object,
    default: () => ({ name: '', phone: '' }) // 对象或数组默认值必须用工厂函数
  }
}
// 不推荐
// props: ['status', 'contactData']


v-for Key: 必须为 v-for 提供 key 属性，且 禁止 使用 index 作为 key (除非列表是纯静态且无顺序变化)。应使用列表项的唯一 ID。

<!-- 推荐 -->
<div v-for="item in items" :key="item.id">...</div>
<!-- 不推荐 -->
<!-- <div v-for="(item, index) in items" :key="index">...</div> -->


组件/实例选项顺序: 推荐遵循官方建议的顺序 (例如 name, components, props, data, computed, methods, watch, 生命周期钩子等)。

元素属性顺序: 推荐遵循官方建议的顺序 (例如 v-if, v-for, id, ref, key, v-model, 其他属性, v-on, 内容)。

指令缩写: 使用指令缩写 (: for v-bind:, @ for v-on:, # for v-slot: )。

单文件组件 (.vue) 结构: 保持 <template>, <script>, <style> 的顺序，并建议为 <style> 添加 scoped 属性以限制样式作用域。

代码审查 (Code Review):

所有代码在合并到主分支前应经过至少一位其他团队成员的审查。

审查重点在于规范遵守情况、代码逻辑、潜在 Bug、可读性和性能。

提出建设性意见，保持友好沟通。

工具辅助:

推荐在 IDE (IntelliJ IDEA, VS Code) 中安装并配置相应的 Linter 和 Formatter 插件 (例如 Checkstyle for Java, ESLint/Prettier for JavaScript/Vue) 来自动检查和格式化代码。

本规范并非一成不变，可根据项目实际情况和团队讨论进行调整和补充。