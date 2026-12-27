package delta.xiaofan.learning.learning.basic.operators;

public class IncrementDecrement {
	int a = 1;
	byte b = 127;
	int m = 5;
	int n = 12;
	int p = 5;
	int q;
	Integer boxed = 127;

	void printA() {
		IO.println("a = " + a);
	}

	void postIncreaseAlone() {
		IO.println("a++;");
		a++;
		printA();
	}

	void postIncrement() {
		IO.println("a++: " + (a++));
		printA();
	}

	void preIncreaseAlone() {
		IO.println("++a;");
		++a;
		printA();
	}

	void preIncrement() {
		IO.println("++a: " + (++a));
		printA();
	}

	void main() {
		printA(); // 1
		postIncreaseAlone(); // a = a + 1 (2)
		preIncreaseAlone(); // a = a + 1 (3)
		IO.println("==========");

		a = 4;
		printA(); // 4
		postIncrement(); // return a (4), a = a + 1 (5)
		preIncrement(); // a = a + 1 (6), return a (6)
		preIncrement(); // a = a + 1 (7), return a (7)
		postIncrement(); // return a (7), a = a + 1 (8)
		IO.println("==========");

		// 注: 此部分代码仅供演示, 实际代码绝对不要这样写, 时间久了你可能自己都不知道结果是什么
		IO.println("m = " + m);
		IO.println("n = " + n);
		IO.println("p = " + p);
		IO.println("q = " + q);
		IO.println("-----");
		IO.println("m = m++;");
		m = m++; // m++ [ return m (5), m = m + 1 (6) ] -> m = <return> 5
		IO.println("m = " + m); // 5
		IO.println("-----");
		IO.println("q = p++ + ++p;");
		q = p++ // return p (5), p = p + 1 (6)
				+ ++p; // ++p [ p = p + 1 (7), return p (7) ] -> q = <return> 5 + <return> 7 = 12
		IO.println("p = " + p); // 7
		IO.println("q = " + q); // 12
		IO.println("-----");
		IO.println("n = n-- - --n;");
		n = n-- // return n (12), n = n - 1 (11)
				- --n; // --n [ n = n - 1 (10), return n (10) ] -> n = <return> 12 - <return> 10 = 2
		IO.println("n = " + n);
		IO.println("==========");

		IO.println("(byte类型) b = " + b);
		IO.println("b++;");
		b++; // b = b + 1 (128), 由于是 byte, 128 会溢出至 -128
		IO.println("b = " + b); // -128
		IO.println("==========");

		IO.println("(Integer包装类) boxed = " + boxed); // 127
		boxed++; // Integer 127 先拆箱成 int 127, 127 + 1 = 128, int 128 再装箱成 Integer 128
		IO.println("boxed = " + boxed); // 128
		IO.println("==========");
	}
}
