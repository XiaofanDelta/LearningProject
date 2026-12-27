package delta.xiaofan.learning.learning.basic.operators;

public class LogicOperators {
	void compares(int a, int b) {
		IO.println("a = " + a);
		IO.println("b = " + b);
		IO.println("a > b? " + (a > b));
		IO.println("a >= b? " + (a >= b));
		IO.println("a == b? " + (a == b));
		IO.println("a <= b? " + (a <= b));
		IO.println("a < b? " + (a < b));
		IO.println("a != b? " + (a != b));
		IO.println("==========");
	}

	/** 
	 * && 短路：右边不执行 
	 */
	void andShortCircuit(int x) {
		boolean r = false && (++x > 0);
		IO.println("false && (++x > 0) = " + r + ", x = " + x); // x = 0 时: false, x = 0
	}

	/** 
	 * & 非短路：右边一定执行 
	 */
	void andNonShortCircuit(int x) {
		boolean r = false & (++x > 0);
		IO.println("false & (++x > 0)  = " + r + ", x = " + x); // x = 0 时: false, x = 1
	}

	/**
	 * || 短路：右边不执行
	 */
	void orShortCircuit(int x) {
		boolean r = true || (++x > 0);
		IO.println("true || (++x > 0)  = " + r + ", x = " + x); // x = 0 时: true, x = 0
	}

	/**
	 * | 非短路：右边一定执行
	 */
	void orNonShortCircuit(int x) {
		boolean r = true | (++x > 0);
		IO.println("true | (++x > 0)   = " + r + ", x = " + x); // x = 0 时: true, x = 1
	}

	/**
	 * 异或: x ^ false = x
	 */
	void xor(int x) {
		boolean r = false ^ (++x > 0);
		IO.println("false ^ (++x > 0) = " + r + ", x = " + x); // x = 0 时: true, x = 1
	}

	/**
	 * 异或: x ^ true = !x
	 */
	void xor2(int x) {
		boolean r = true ^ (++x > 0);
		IO.println("true ^ (++x > 0) = " + r + ", x = " + x); // x = 0 时: false, x = 1
	}

	void main() {
		compares(10, 12); // false, false, false, true, true, true
		compares(10, 4); // true, true, false, false, false, true
		compares(10, 10); // false, true, true, true, false, false
		IO.println("true || (1 / 0 > 0) = " + (true || (1 / 0 > 0))); // true，没有除以零异常
		IO.println("false || true && false = " + (false || true && false)); // false
		IO.println("!(3 > 2) = " + (!(3 > 2))); // false
		IO.println("==========");
		IO.println("下面每行x初始值都为0:");
		andShortCircuit(0);
		andNonShortCircuit(0);
		orShortCircuit(0);
		orNonShortCircuit(0);
		xor(0);
		xor2(0);
		IO.println("-----");
		IO.println("false ^ true = " + (false ^ true)); // true
		IO.println("true ^ true  = " + (true ^ true));  // false
		IO.println("-----");
		IO.println("5 ^ 3 = " + (5 ^ 3)); // 6  (101 ^ 011 = 110), 按位异或
		IO.println("==========");
		IO.println("0.1 + 0.2 == 0.3 ? " + (0.1 + 0.2 == 0.3));
		IO.println("Math.abs(0.1 + 0.2 - 0.3) < 1e-9 ? " + (Math.abs(0.1 + 0.2 - 0.3) < 1e-9));
		IO.println("==========");
		IO.println("1 == 1 & 1 == 1 ? " + (1 == 1 & 1 == 1)); // true, 虽然能运行
		IO.println("1 == 1 & 2 == 4 ? " + (1 == 1 & 2 == 4)); // false, 但可读性较差
		IO.println("(1 == 1) && (1 == 1) ? " + ((1 == 1) && (1 == 1))); // true, 可读性很强
		IO.println("(1 == 1) && (2 == 4) ? " + ((1 == 1) && (2 == 4))); // false, 永远这样写
		IO.println("==========");
		IO.println("true ? 1 : 2 = " + (true ? 1 : 2));
		IO.println("false ? 1 : 2 = " + (false ? 1 : 2));
		IO.println("1 < 2 ? 1 : 2 = " + (1 < 2 ? 1 : 2) + " (可用来给出最小值)");
		IO.println("1 < 2 ? 2 : 1 = " + (1 < 2 ? 2 : 1) + " (可用来给出最大值)");
		IO.println("1 > 2 ? 1 : 2 = " + (1 > 2 ? 1 : 2) + " (可用来给出最大值)");
		IO.println("1 > 2 ? 2 : 1 = " + (1 > 2 ? 2 : 1) + " (可用来给出最小值)");
		IO.println("==========");
	}
}
