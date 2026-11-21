package nothing.xiaofan_delta.learning.basic;

/**
 * 变量与基本数据类型
 */
public class ValueTypes {
	/**
	 * 一个布尔值(boolean)
	 * 默认值为 false
	 */
	public boolean booleans;

	/**
	 * 一个字节(byte)
	 * 默认值为 0
	 */
	public byte bytes;

	/**
	 * 一个短整形(short)
	 * 默认值为 0
	 */
	public short shorts;

	/**
	 * 一个整形(integer)
	 * 默认值为 0
	 */
	public int ints;

	/**
	 * 一个长整形(long)
	 * 默认值为 0
	 */
	public long longs;

	/**
	 * 一个单精度浮点数(float)
	 * 默认值为 0.0
	 */
	public float floats;

	/**
	 * 一个双精度浮点数(double)
	 * 默认值为 0.0
	 */
	public double doubles;

	/**
	 * 一个字符(character)
	 * 默认值为 NUL 控制字符(U+0000, 不可见)
	 */
	public char chars;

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

	// 主方法
	void main() {
		IO.println("现在还没有给变量赋值");
		print();
		setValues();
		print();
	}
}
