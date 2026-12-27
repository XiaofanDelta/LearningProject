package delta.xiaofan.learning.learning.basic.string;

public class StringBasics {
	String hello1 = "Hello";
	String hello2 = "Hello";

	// new String("Hello") 可能创建 2 个对象: 参数 "Hello" 是字面量(类加载时进串池),
	// new 出来的这个副本不在串池里, 指向它的 hello3 自然是"另一个对象"
	String hello3 = new String("Hello");

	// intern() 不把 hello3 变成池内对象, 而是返回串池里那个已有的 "Hello"
	String hello4 = hello3.intern();

	// 两个字面量拼接 -> 编译期常量折叠 -> 直接放进串池
	String hello5 = "Hell" + "o";

	// 普通变量, 编译器不认为它是常量, 拼接推迟到运行期
	String helloPrefix = "Hell";
	String hello6 = helloPrefix + "o";

	// final + 字面量初始化 = 编译期常量, 参与常量折叠
	final String helloFinalPrefix = "Hell";
	String hello7 = helloFinalPrefix + "o";

	void main() {
		IO.println("========== 值 ==========");
		IO.println("hello1(使用字面量): " + hello1);
		IO.println("hello2(使用字面量): " + hello2);
		IO.println("hello3[使用 new String()]: " + hello3);
		IO.println("hello4[使用 new String().intern()]: " + hello4);
		IO.println("hello5(使用两个字面量拼接): " + hello5);
		IO.println("helloPrefix: " + helloPrefix);
		IO.println("helloFinalPrefix: " + helloFinalPrefix);
		IO.println("hello6(使用一个普通变量和一个字面量拼接): " + hello6);
		IO.println("hello7(使用一个 final 变量和一个字面量拼接): " + hello7);

		IO.println("========== == 与 equals ==========");
		IO.println("hello1 == hello2? " + (hello1 == hello2)); // true, 同一字面量只在串池里存一份
		IO.println("hello1 == hello3? " + (hello1 == hello3)); // false, hello3 是 new 出来的池外对象
		IO.println("hello1.equals(hello3)? " + hello1.equals(hello3)); // true, 字符序列相同
		IO.println("hello1 == hello4? " + (hello1 == hello4)); // true, intern() 返回串池里那个对象
		IO.println("hello1 == hello5? " + (hello1 == hello5)); // true, 编译期折叠成常量, 进串池
		IO.println("hello1 == hello6? " + (hello1 == hello6)); // false, 运行期拼接产生新对象
		IO.println("hello1.equals(hello6)? " + hello1.equals(hello6)); // true, 字符序列相同
		IO.println("hello1 == hello7? " + (hello1 == hello7)); // true, final 常量参与折叠, 进串池

		IO.println("========== 身份哈希 ==========");
		IO.println("identityHashCode(hello1) = " + System.identityHashCode(hello1));
		IO.println("identityHashCode(hello2) = " + System.identityHashCode(hello2));
		IO.println("identityHashCode(hello3) = " + System.identityHashCode(hello3));
		IO.println("identityHashCode(hello4) = " + System.identityHashCode(hello4));
		IO.println("identityHashCode(hello5) = " + System.identityHashCode(hello5));
		IO.println("identityHashCode(hello6) = " + System.identityHashCode(hello6));
		IO.println("identityHashCode(hello7) = " + System.identityHashCode(hello7));

		IO.println("========== 不可变性的证据 ==========");
		IO.println("执行 helloPrefix.toUpperCase(): " + helloPrefix.toUpperCase()); // HELL
		IO.println("当前 helloPrefix: " + helloPrefix); // Hell, 原对象纹丝不动
		helloPrefix = helloPrefix.toUpperCase();
		IO.println("执行 helloPrefix = helloPrefix.toUpperCase() 后 helloPrefix: " + helloPrefix); // HELL
	}
}