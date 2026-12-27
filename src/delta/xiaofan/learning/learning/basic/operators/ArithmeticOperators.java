package delta.xiaofan.learning.learning.basic.operators;

public class ArithmeticOperators {
	int max = Integer.MAX_VALUE;
	int x = 11;

	void printX() {
		IO.println("x = " + x);
	}

	void main() {
		IO.println("==========");
		IO.println("1 / 2 = " + (1 / 2)); // 0
		IO.println("1 / 2.0 = " + (1 / 2.0)); // 0.5
		IO.println("1 / 2D = " + (1 / 2D)); // 0.5
		IO.println("(double) 1 / 2 = " + ((double) 1 / 2)); // 0.5
		IO.println("==========");
		IO.println("7 / 2 = " + 7 / 2); // 3
		IO.println("7 % 2 = " + 7 % 2); // 1
		IO.println("-7 % 2 = " + -7 % 2); // -1
		IO.println("7 % -2 = " + 7 % -2); // 1
		IO.println("10 / 3 * 3 = " + 10 / 3 * 3); // 9
		IO.println("Integer.MAX_VALUE + 1 = " + (max + 1)); // -2147483648
		IO.println("Integer.MAX_VALUE + 1L = " + (max + 1L)); // 2147483648
		IO.println("==========");
		printX(); // 11

		IO.println("x += 4;");
		x += 4; // 11 + 4 = 15
		printX(); // 15

		IO.println("x -= 3;");
		x -= 3; // 15 - 3 = 12
		printX(); // 12

		IO.println("x *= 5;");
		x *= 5; // 12 * 5 = 60
		printX(); // 60

		IO.println("x /= 6;");
		x /= 6; // 60 / 6 = 10
		printX(); // 10

		IO.println("x %= 2;");
		x %= 2; // 10 % 2 = 0
		printX(); // 0
		IO.println("==========");
		IO.println("\"1\" + 1 + 1 = \"" + ("1" + 1 + 1) + "\""); // 111
		IO.println("1 + 1 + \"1\" = \"" + (1 + 1 + "1") + "\""); // 21
		IO.println("1 + 1 + \"1\" + 1 + 1 = \"" + (1 + 1 + "1" + 1 + 1) + "\""); // 2111
	}
}
