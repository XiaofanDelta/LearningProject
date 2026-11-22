# Learning-Progress - Java 学习进度

本文档记录个人 Java 学习路径的当前状态。进度分为“基础概念”与“实战应用”两部分。

## 基础语法与流程控制

 - [x] 环境配置与 Hello World 输出
 - [HelloWorld.java](../src/nothing/xiaofan_delta/learning/basic/HelloWorld.java)
 - [x] 变量与基本数据类型 (`int`, `float`, `double`, `long`, `boolean`, `char`)
 - [ValueTypes.java](../src/nothing/xiaofan_delta/learning/basic/ValueTypes.java)
 - [x] 基本类型包装类与自动装箱/拆箱 (`Integer`, `Double`, `Boolean`)
 - [WrapperTypes.java](../src/nothing/xiaofan_delta/learning/basic/wrapper/WrapperTypes.java)
 - [WrapperBoxing.java](../src/nothing/xiaofan_delta/learning/basic/wrapper/WrapperBoxing.java)
 - [WrapperUnboxing.java](../src/nothing/xiaofan_delta/learning/basic/wrapper/WrapperUnboxing.java)
 - [ ] `String`、`StringBuilder`、`StringBuffer` 的基本使用
 - [StringBasics.java](../src/nothing/xiaofan_delta/learning/basic/string/StringBasics.java)
 - [x] 运算符与类型转换 (算术、逻辑、自增自减、强制类型转换)
 - [ArithmeticOperators.java](../src/nothing/xiaofan_delta/learning/basic/operators/ArithmeticOperators.java)
 - [LogicOperators.java](../src/nothing/xiaofan_delta/learning/basic/operators/LogicOperators.java)
 - [IncrementDecrement.java](../src/nothing/xiaofan_delta/learning/basic/operators/IncrementDecrement.java)
 - [TypeCasting.java](../src/nothing/xiaofan_delta/learning/basic/operators/TypeCasting.java)
 - [x] 流程控制 (`if-else`, `switch`, `while`, `for`, `break`, `continue`)
 - [IfElse.java](../src/nothing/xiaofan_delta/learning/basic/flow/IfElse.java)
 - [SwitchTypes.java](../src/nothing/xiaofan_delta/learning/basic/flow/SwitchTypes.java)
 - [Loops.java](../src/nothing/xiaofan_delta/learning/basic/flow/Loops.java)
 - [ ] 控制台交互 (`Scanner`, `Random`)
 - [ ] 数组基础 (一维数组、二维数组、内存模型)
 - [ ] 方法定义、参数传递与返回值
 - [ ] 方法重载与可变参数
 - [ ] 包 (`package`) 与导入 (`import`)
 - [ ] 注释规范与 Javadoc 基础

## 面向对象 (OOP)

 - [ ] 类的定义与对象的实例化 (`new`)
 - [ ] 构造器与私有构造器防实例化
 - [ ] 封装与访问修饰符 (`private`、默认、`protected`、`public`)
 - [ ] 静态成员 (`static` 字段、`static` 方法、`static` 代码块)
 - [ ] 常量的定义 (`static final`)
 - [ ] 继承 (`extends`) 与多态
 - [ ] 方法重写 (`@Override`) 与向上/向下转型
 - [ ] `Object` 常用方法 (`toString`, `equals`, `hashCode`)
 - [ ] 抽象类与抽象方法 (`abstract`)
 - [ ] 接口 (`interface`) 与函数式接口 (`@FunctionalInterface`)
 - [ ] 接口默认方法、静态方法与私有方法
 - [ ] 枚举 (`enum`) 的基础使用与 `switch` 表达式
 - [ ] 接口与抽象类的设计取舍
 - [ ] 内部类、静态内部类、局部内部类与匿名内部类

## Java 修饰符专题

 - [ ] 访问修饰符可见范围：`private`、默认、`protected`、`public`
 - [ ] 非访问修饰符：`static`、`final`、`abstract`
 - [ ] 线程相关修饰符：`synchronized`、`volatile`
 - [ ] 序列化与本地方法：`transient`、`native`
 - [ ] 浮点与接口方法：`strictfp`、`default`
 - [ ] 继承控制：`sealed`、`non-sealed`
 - [ ] 修饰符组合限制（如 `abstract` 不能与 `final` 同用）
 - [ ] 顶层类、成员、局部变量可用修饰符的差异
 - [ ] 接口字段与方法的隐含修饰符
 - [ ] 修饰符对重写、继承、线程安全和序列化的影响

## 集合与泛型

 - [ ] 泛型的使用 (`List<T>`, `Map<K, V>`)
 - [ ] 泛型类、泛型方法与泛型接口
 - [ ] 泛型通配符 (`<? extends T>`, `<? super T>`)
 - [ ] 类型擦除与泛型限制
 - [ ] 集合框架 (List, Set, Map) 的基本操作
 - [ ] 迭代器 (`Iterator`) 与增强 `for` 循环
 - [ ] `Queue`、`Deque` 与 `Stack` 的基本使用
 - [ ] `Collections` 工具类与 `Comparator`
 - [ ] Stream API 的链式操作 (`filter`, `map`, `skip`, `toList`)
 - [ ] `ArraysLists` 与 `LinkedList` 的底层区别
 - [ ] `HashMap` 的底层原理 (哈希冲突、红黑树)
 - [ ] `HashSet`、`TreeSet`、`LinkedHashMap` 的特点

## 异常处理与文件 IO

 - [ ] 异常体系 (`Throwable`, `Error`, `Exception`, `RuntimeException`)
 - [ ] `try-catch-finally` 捕获异常
 - [ ] 主动抛出异常 (`throw`) 与异常链传递 (`Caused by`)
 - [ ] `throws` 声明异常
 - [ ] `try-with-resources` 自动关闭资源
 - [ ] 自定义异常类
 - [ ] 文件读写基础 (`Path`, `Files`)
 - [ ] 字节流与字符流的区别
 - [ ] 缓冲流、转换流与对象序列化基础
 - [ ] NIO 基础概念 (`Path`, `Files`, `Channel`, `Buffer`)

## 进阶特性与现代 Java

 - [ ] `record` 不可变数据类
 - [ ] `sealed` 密封类以及 `non-sealed` (控制继承)
 - [ ] 现代 `switch` 表达式与 `yield`
 - [ ] Lambda 表达式与方法引用
 - [ ] 函数式接口与常用函数式接口 (`Function`, `Consumer`, `Supplier`, `Predicate`)
 - [ ] `Optional` 的基本使用
 - [ ] 日期时间 API (`LocalDate`, `LocalDateTime`, `DateTimeFormatter`)
 - [ ] `var` 局部变量类型推断
 - [ ] 文本块 (`"""`) 的基本使用
 - [ ] 反射 (`Reflection`) 与动态代理
 - [ ] 注解 (`Annotation`) 的自定义与解析
 - [ ] Javadoc 文档注释规范与生成
 - [ ] `transient`、`native`、`strictfp`、`default` 等修饰符的综合使用
 - [ ] 模块系统 (`module-info.java`) 基础认知

## 并发与底层

 - [ ] 线程的基础认知与生命周期
 - [ ] `Thread` 与 `Runnable` 的多线程实践
 - [ ] `synchronized` 锁与 `volatile` 关键字
 - [ ] Java 内存模型 (JMM) 基础
 - [ ] 原子类与 CAS 基础 (`AtomicInteger`)
 - [ ] 线程池与 `java.util.concurrent` 包
 - [ ] 并发集合 (`ConcurrentHashMap`, `CopyOnWriteArrayList`)
 - [ ] `CompletableFuture` 异步编程基础
 - [ ] 虚拟线程 (`Virtual Threads`) 基础认知

## 工程化与测试

 - [ ] Maven 或 Gradle 基础
 - [ ] JUnit 单元测试基础
 - [ ] 日志框架基础 (`java.util.logging` 或 SLF4J)
 - [ ] Git 基础操作与提交规范
 - [ ] 代码规范与命名习惯
 - [ ] 简单项目结构与分层思想