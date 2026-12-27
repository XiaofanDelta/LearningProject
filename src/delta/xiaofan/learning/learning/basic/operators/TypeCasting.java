package delta.xiaofan.learning.learning.basic.operators;

public class TypeCasting {
	byte byte_max = 127;
	int int_max = 2147483647;
	long long_max = 9223372036854775807L;
	long long_min = -9223372036854775808L;
	char char_max = '\uFFFF';
	long l = int_max;
	double d = l;
	float f = long_max;
	byte b = byte_max;
	int i = 'A';
	// short s = 'A';
	// 编译错误, 'A' 不能自动转为 short

	void main() {
		IO.println("int_max = " + int_max);
		IO.println("l = int_max: " + l);
		IO.println("d = l: " + d);
		IO.println("==========");
		IO.println("(int) 9.99 = " + (int) 9.99); // 9
		IO.println("(int) -9.99 = " + (int) -9.99); // -9
		IO.println("-----");
		IO.println("(int) long_max = " + (int) long_max); // -1
		// Long.MAX_VALUE 二进制为 0111...1111 (0后面跟着63个1), 截断为 32 位就是 1111...1111, 即 -1
		IO.println("(int) -long_max = " + (int) -long_max); // 1
		// -Long.MAX_VALUE 二进制位 1000...0001 (1后面跟着62个0以及一个1), 截断为 32 位就是 0000...0001, 即 1
		IO.println("(int) long_min = " + (int) long_min); // 0
		// Long.MIN_VALUE 二进制为 1000...0000 (1后面跟着63个0), 截断为 32 位就是 0000...0000, 即 0
		IO.println("(int) 1e22 = " + (int) 1e22); // 2147483647
		IO.println("(int) -1e22 = " + (int) -1e22); // -2147483648
		IO.println("(int) Double.NaN = " + (int) Double.NaN); // 0
		IO.println("-----");
		IO.println("(byte) 128 = " + (byte) 128); // 128 超出 byte 上界 127, 截断取低 8 位 -> -128
		IO.println("(byte) 129 = " + (byte) 129); // 同理, 129 的低 8 位按补码解释 -> -127
		IO.println("(byte) 130 = " + (byte) 130); // 130 的低 8 位按补码解释 -> -126
		IO.println("(byte) 200 = " + (byte) 200); // 200 的低 8 位按补码解释 -> -56
		IO.println("-----");
		IO.println("(short) 'A' = " + (short) 'A'); // A 为 U+0041, 即 0x0041, 65
		IO.println("int i = 'A': " + i);
		IO.println("(char) ('a' + 2) = " + (char) ('a' + 2)); // 'a' 的码位往后推 2 位就是 'c'
		IO.println("(short) char_max = " + (short) char_max); // -1
		// U+FFFF 二进制为 1111 1111 1111 1111 (无符号数), 转为 short (有符号数)时, 首位的 1 从代表 32768 变成 代表 -32768 的补码, 结果就变成了 -1
		IO.println("(short) '耀' = " + (short) '耀' + " ('耀'为\\u8000)"); // -32768
		IO.println("==========");
		IO.println("long_max = " + long_max); // 9223372036854775807
		IO.println("float f = long_max: " + f); // 9.223372E18
		IO.println("==========");
		IO.println("b = " + b);
		IO.println("b += 1;");
		b += 1;
		IO.println("b = " + b);
		// b = b + 1;
		// 编译错误, b + 1 是 int, 不能直接赋值给 byte
	}
}
