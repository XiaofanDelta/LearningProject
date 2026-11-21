package nothing.xiaofan_delta.learning.basic.wrapper_types;

public class WrapperUnboxing {
	// 包装类
	Integer int_boxed = 129;
	Integer int_boxed2 = 129;
	Double double_boxed = 13.1;
	Boolean bool_boxed = true;
	Character char_boxed = '?';
	Character char_boxed_undefined;

	// 显式拆箱
	int int_unboxed = int_boxed.intValue();
	double double_unboxed = double_boxed.doubleValue();
	boolean bool_unboxed = bool_boxed.booleanValue();
	char char_unboxed = char_boxed.charValue();

	// 隐式拆箱
	int i = int_boxed;
	int j = i + int_boxed;
	boolean k = int_boxed > 0; // 在比较时拆箱

	// 主方法
	void main() {
		IO.println("========== 引用比较 ==========");
		IO.println("Integer int_boxed: " + int_boxed);
		IO.println("Integer int_boxed2: " + int_boxed2);
		IO.println("int_boxed == int_boxed2? " + (int_boxed == int_boxed2)); // false, 比较引用
		IO.println("int_boxed.intValue() == int_boxed2.intValue()? "
				+ (int_boxed.intValue() == int_boxed2.intValue())); // true, 绕开缓存比数值

		IO.println("========== 显式拆箱 ==========");
		IO.println("intValue(): " + int_unboxed);
		IO.println("doubleValue(): " + double_unboxed);
		IO.println("booleanValue(): " + bool_unboxed);
		IO.println("charValue(): " + char_unboxed);
		IO.println("int_boxed == " + int_unboxed + "? " + (int_boxed == int_unboxed)); // true, 隐式拆箱后比数值

		IO.println("========== 隐式拆箱 ==========");
		IO.println("赋值: int i = int_boxed -> " + i);
		IO.println("算术: j = i + int_boxed -> " + j);
		IO.println("比较: k = int_boxed > 0 -> " + k);

		IO.println("========== 浮点特例 ==========");
		IO.println("0.0 == -0.0? " + (0.0 == -0.0)); // true, 值相同
		IO.println("Double.valueOf(0.0).equals(Double.valueOf(-0.0))? "
				+ Double.valueOf(0.0).equals(Double.valueOf(-0.0))); // false, 位不同
		IO.println("Double.NaN == Double.NaN? " + (Double.NaN == Double.NaN)); // false, NaN 永远不等于自己
		IO.println("Double.valueOf(Double.NaN).equals(Double.valueOf(Double.NaN))? "
				+ Double.valueOf(Double.NaN).equals(Double.valueOf(Double.NaN))); // true, 位相同

		IO.println("========== NPE 现场 (最后一行，故意崩) ==========");
		char value = char_boxed_undefined; // 拆箱 null, 必然抛 NPE
		/*
		!!! 出现异常 !!!
		Exception in thread "main" java.lang.NullPointerException:
			Cannot invoke "java.lang.Character.charValue()" because "this.char_boxed_undefined" is null
			at nothing.xiaofan_delta.learning.basic.WrapperUnboxing.main(WrapperUnboxing.java:xx)
		*/
	}
}