package nothing.xiaofan_delta.learning.basic;

public class ObjectValueTypes {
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
	 * 一个字符串(string)
	 * 默认值为 null
	 */
	public String strings;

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
		strings = "Hello World";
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
		IO.println(strings);
		IO.println("==========");
	}

	// 主方法
	void main() {
		print();
		setValues();
		print();
	}
}
