# Learning-Progress - Java 学习进度

记录个人 Java 学习路径的当前状态, 按 [ 基础语法 -> 面向对象 -> 集合与泛型 -> 异常与 IO -> 进阶特性 -> 并发 -> 工程化 ] 推进. 

 - 环境: JDK 25 (Oracle), IDE: IntelliJ IDEA
 - 最后更新: 2026-11-22

## 总览

| 章节                |    进度    |
| :------------------ | :--------: |
| 基础语法与流程控制  |   6 / 12   |
| 面向对象 (OOP)      |   0 / 14   |
| Java 修饰符专题     |   0 / 10   |
| 集合与泛型          |   0 / 12   |
| 异常处理与文件 IO   |   0 / 10   |
| 进阶特性与现代 Java |   1 / 14   |
| 并发与底层          |   0 / 9    |
| 工程化与测试        |   0 / 6    |
| **合计**            | **7 / 87** |

图例: 

 - `[x]` 已完成并验收
 - `[ ]` 未开始
 - `[⏳]` 进行中 (已有部分文件, 尚未验收) 

## 基础语法与流程控制

 - [x] 环境配置与 Hello World 输出
    - [HelloWorld.java](../src/nothing/xiaofan_delta/learning/basic/HelloWorld.java)
 - [x] 变量与基本数据类型 (`int`, `float`, `double`, `long`, `boolean`, `char`)
    - [ValueTypes.java](../src/nothing/xiaofan_delta/learning/basic/ValueTypes.java)
 - [x] 基本类型包装类与自动装箱/拆箱 (`Integer`, `Double`, `Boolean`)
    - [WrapperTypes.java](../src/nothing/xiaofan_delta/learning/basic/wrapper/WrapperTypes.java)
    - [WrapperBoxing.java](../src/nothing/xiaofan_delta/learning/basic/wrapper/WrapperBoxing.java)
    - [WrapperUnboxing.java](../src/nothing/xiaofan_delta/learning/basic/wrapper/WrapperUnboxing.java)
 - [⏳] `String`、`StringBuilder`、`StringBuffer` 的基本使用
    - [x] `String` 基础 (不可变性、串池、`==` vs `equals`、常量折叠) 
       - [StringBasics.java](../src/nothing/xiaofan_delta/learning/basic/string/StringBasics.java)
    - [ ] `String` 常用方法 (`substring`、`split`、`trim`、`format`) 
    - [ ] `StringBuilder` 与 `StringBuffer`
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
 - [x] 包 (`package`) 与导入 (`import`)
    - [DemoHelper.java](../src/nothing/xiaofan_delta/learning/basic/packages/utils/DemoHelper.java)
    - [EmoHelper.java](../src/nothing/xiaofan_delta/learning/basic/packages/EmoHelper.java)
    - [PackageBasics.java](../src/nothing/xiaofan_delta/learning/basic/packages/PackageBasics.java)
    - [ImportBasics.java](../src/nothing/xiaofan_delta/learning/basic/packages/ImportBasics.java)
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

 - [ ] 访问修饰符可见范围: `private`、默认、`protected`、`public`
 - [ ] 非访问修饰符: `static`、`final`、`abstract`
 - [ ] 线程相关修饰符: `synchronized`、`volatile`
 - [ ] 序列化与本地方法: `transient`、`native`
 - [ ] 浮点与接口方法: `strictfp`、`default`
 - [ ] 继承控制: `sealed`、`non-sealed`
 - [ ] 修饰符组合限制 (如 `abstract` 不能与 `final` 同用)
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
 - [ ] `ArrayList` 与 `LinkedList` 的底层区别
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
 - [x] 现代 `switch` 表达式与 `yield`
    - [SwitchTypes.java](../src/nothing/xiaofan_delta/learning/basic/flow/SwitchTypes.java)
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

## 附录: 易错点速查

 - 整数除法: `1 / 2` 得 `0`, 要小数需 `1 / 2.0` 或 `(double) 1 / 2`
 - `%` 结果符号跟随被除数: `-7 % 2 == -1`; 分页与环形索引建议用 `Math.floorMod`
 - `int` 溢出会翻面: `Integer.MAX_VALUE + 1 == -2147483648`, 需要时用 `long`
 - 包装类 `==` 比的是引用, 且 `Integer` 对 `-128~127` 有缓存; 比较值统一用 `equals`
 - 包装类为 `null` 时拆箱必抛 NPE: `Integer a = null; int b = a;`
 - `Boolean` 的 `==` 恒为 `true` (`TRUE`/`FALSE` 单例) , 不要被它惯坏
 - 浮点数不要用 `==` 比较、不要用来存金额: `0.1 + 0.2 != 0.3`
 - `&&`、`||` 会短路, 右侧可能完全不执行; `&`、`|` 一定执行
 - `i = i++` 结果不变; 一个表达式里多次自增要逐步推导, 生产代码禁止这样写
 - 窄化强转 = 取低位后按补码解释: `(byte) 200 == -56`
 - 浮点转整数: 向零截断; 超范围饱和到 `MAX_VALUE` / `MIN_VALUE`; `NaN` 转成 `0`
 - `char` 是 UTF-16 码元, 不能自动转 `short`; `char -> int` 是自动的
 - `switch` 不支持 `long` / `float` / `double` / `boolean`; `->` 写法不会穿透
 - `for` 里 `continue` 之后更新表达式仍会执行; `while` 里更新语句可能被跳过而变成死循环
 - 运行期字符串 `+` 会产生新对象、不进串池; `final` 常量参与编译期折叠
