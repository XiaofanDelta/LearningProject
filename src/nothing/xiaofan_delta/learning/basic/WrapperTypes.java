package nothing.xiaofan_delta.learning.basic;

public class WrapperTypes {
	/**
	 * 一个布尔值(boolean)
	 * 默认值为 null
	 */
	public Boolean booleans;

	/**
	 * 一个字节(byte)
	 * 默认值为 null
	 */
	public Byte bytes;

	/**
	 * 一个短整形(short)
	 * 默认值为 null
	 */
	public Short shorts;

	/**
	 * 一个整形(integer)
	 * 默认值为 null
	 */
	public Integer ints;

	/**
	 * 一个长整形(long)
	 * 默认值为 null
	 */
	public Long longs;

	/**
	 * 一个单精度浮点数(float)
	 * 默认值为 null
	 */
	public Float floats;

	/**
	 * 一个双精度浮点数(double)
	 * 默认值为 null
	 */
	public Double doubles;

	/**
	 * 一个字符(character)
	 * 默认值为 null
	 */
	public Character chars;

	/**
	 * 给每个值设定值
	 *
	 */
	public void setValues() {
		booleans = true;
		bytes = 123;
		shorts = 1234;
		ints = 1234567890;
		longs = 12345678910L;
		floats = 12345.F;
		doubles = 1234.5678910D;
		chars = ';';
		IO.println("已经给变量设置好值了!");
	}

	/**
	 * 打印每个变量
	 *
	 */
	public void print() {
		IO.println("==========");
		IO.println(booleans);
		IO.println(bytes);
		IO.println(shorts);
		IO.println(ints);
		IO.println(longs);
		IO.println(floats);
		IO.println(doubles);
		IO.println(chars);
		IO.println("==========");
	}

	/**
	 * 打印各种类型的取值范围、位宽
	 *
	 */
	public void printTypesInfo() {
		IO.println("各种类型的取值范围、位宽");
		IO.println("==========");
		IO.println("Byte.MIN_VALUE: " + Byte.MIN_VALUE);
		IO.println("Byte.MAX_VALUE: " + Byte.MAX_VALUE);
		IO.println("Byte.SIZE: " + Byte.SIZE);
		IO.println("Byte.BYTES: " + Byte.BYTES);
		IO.println("Short.MIN_VALUE: " + Short.MIN_VALUE);
		IO.println("Short.MAX_VALUE: " + Short.MAX_VALUE);
		IO.println("Short.SIZE: " + Short.SIZE);
		IO.println("Short.BYTES: " + Short.BYTES);
		IO.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);
		IO.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE);
		IO.println("Integer.SIZE: " + Integer.SIZE);
		IO.println("Integer.BYTES: " + Integer.BYTES);
		IO.println("Long.MIN_VALUE: " + Long.MIN_VALUE);
		IO.println("Long.MAX_VALUE: " + Long.MAX_VALUE);
		IO.println("Long.SIZE: " + Long.SIZE);
		IO.println("Long.BYTES: " + Long.BYTES);
		IO.println("Float.MIN_VALUE: " + Float.MIN_VALUE);
		IO.println("Float.MAX_VALUE: " + Float.MAX_VALUE);
		IO.println("Float.SIZE: " + Float.SIZE);
		IO.println("Float.BYTES: " + Float.BYTES);
		IO.println("Double.MIN_VALUE: " + Double.MIN_VALUE);
		IO.println("Double.MAX_VALUE: " + Double.MAX_VALUE);
		IO.println("Double.SIZE: " + Double.SIZE);
		IO.println("Double.BYTES: " + Double.BYTES);
		IO.println("Character.MIN_VALUE(int): " + (int) Character.MIN_VALUE);
		IO.println("Character.MAX_VALUE(int): " + (int) Character.MAX_VALUE);
		IO.println("Character.SIZE: " + Character.SIZE);
		IO.println("Character.BYTES: " + Character.BYTES);
		IO.println("Boolean 没有 MIN_VALUE, MAX_VALUE, SIZE, BYTES, 因为它不是数值类型");
		IO.println("==========");
	}

	// 主方法
	void main() {
		IO.println("现在还没有给变量赋值");
		print();
		setValues();
		print();
		printTypesInfo();
	}
}
