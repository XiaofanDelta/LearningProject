package nothing.xiaofan_delta.learning.basic;

public class WrapperBoxing {

	/**
	 * 输入一个int, 比较 int1 和 int2
	 *
	 * @param num 输入值
	 */
	public void compareInts(int num) {
		Integer int1 = num;
		Integer int2 = Integer.valueOf(num);
		IO.println("int1 用 " + num + " 字面量直接赋值: " + int1 + " (哈希: " + System.identityHashCode(int1) + ")");
		IO.println("int2 用 Integer.valueOf(" + num +") 转为 Integer 赋值: " + int2 + " (哈希: " + System.identityHashCode(int2) + ")");
		IO.println("int1 == int2 吗? " + (int1 == int2));
		IO.println("int1.equals(int2)? " + (int1.equals(int2)));
		IO.println("==========");
	}

	/**
	 * 输入两个 bool 并比较
	 *
	 * @param bool1 第一个 bool
	 * @param bool2 第二个 bool
	 */
	public void compareBooleans(Boolean bool1, Boolean bool2) {
		IO.println("bool1: " + bool1 + " (哈希: " + System.identityHashCode(bool1) + ")");
		IO.println("bool2: " + bool2 + " (哈希: " + System.identityHashCode(bool2) + ")");
		IO.println("bool1 == bool2? " + (bool1 == bool2));
		IO.println("bool1.equals(bool2)? " + (bool1.equals(bool2)));
		IO.println("==========");
	}

	/**
	 * 输入两个 double 并比较
	 *
	 * @param double1 第一个 double
	 * @param double2 第二个 double
	 */
	public void compareDoubles(Double double1, Double double2) {
		IO.println("double1: " + double1 + " (哈希: " + System.identityHashCode(double1) + ")");
		IO.println("double2: " + double2 + " (哈希: " + System.identityHashCode(double2) + ")");
		IO.println("double1 == double2? " + (double1 == double2));
		IO.println("double1.equals(double2)? " + (double1.equals(double2)));
		IO.println("==========");
	}

	// 主方法
	void main() {
		compareInts(100); // 我猜: true
		compareInts(127); // 我猜: true
		compareInts(128); // 我猜: false
		compareBooleans(true, true); // 我猜: true
		compareDoubles(0.1D, 0.1D); // 我猜: false
	}
}
