package delta.xiaofan.learning.learning.basic.flow;

public class Loops {
	int m = 1;
	int n = 1;
	int o = 5;
	int p = 10;
	int q = 10;
	int r = 10;
	int loopTimes = 0;

	void whileNone() {
		IO.println("while (false) {}");
		while (m < 0) {
			IO.println("while 执行");
		} // 不会执行
		IO.println("==========");
	}

	void doWhileNone() {
		IO.println("do {} while (false)");
		do {
			IO.println("do-while 执行");
		} while (n < 0); // 执行一次
		IO.println("==========");
	}

	void whileLoops() {
		IO.println("while 循环");
		while (o > 1) {
			IO.println("o = " + o);
			o--;
		}
		IO.println("==========");
	}

	void forLoops() {
		IO.println("for 循环");
		for (
			int i = 5; // 初始化, 仅执行一次
			i > 1; // 条件, 每次判断 ( i = 5, 4, 3, 2, 1), 最后一次判断 false 跳出循环
			i-- // 更新表达式, 循环体结束立即执行一次
		) {
			IO.println("i = " + i);
		}
		// IO.println("i = " + i); // 这里访问不到 i
		IO.println("==========");
	}

	void whileBreak() {
		IO.println("while 循环, 在 p > 14 时 break");
		while (true) {
			IO.println("p++: " + p++);
			IO.println("p = " + p); // 会打到 15
			if (p > 14) {
				break;
			}
			IO.println("-----"); // 这里在 p > 14 时 break, 轮不到这行, 所以最后一个循环不打印这行
		}
		IO.println("==========");
	}

	void whileContinue() {
		IO.println("while 循环, 在 q <= 14 时循环, 在 q == 12 时 continue");
		while (q <= 14) {
			IO.println("q++: " + q++);
			IO.println("q = " + q); // 会打到 15
			if (q == 12) {
				IO.println("---<>---");
				continue; // 跳过剩下的语句 (-----不会被打印)
			}
			IO.println("-----"); // 注意! 这里是判断 q <= 14 时循环, 轮得到这行, 所以最后一个循环打印这行
		}
		IO.println("==========");
	}

	void forBreak() {
		IO.println("for 循环, 在 i > 14 时 break");
		for (int i = 10; /* 这里也可以写一个 true */; i++) {
			IO.println("i = " + i); // 会打到 15
			if (i > 14) {
				break;
			}
			IO.println("-----"); // 和 while 同理, 最后一轮不打印这行
		}
		IO.println("==========");
	}

	void forContinue() {
		IO.println("for 循环, 在 i <= 14 时循环, 在 i == 12 时 continue");
		for (int i = 10; i <= 14; i++) {
			IO.println("i = " + i); // !!! 这里只会打到 14
			if (i == 12) {
				IO.println("---<>---");
				continue;
			}
			IO.println("-----"); // 和 while 同理, 最后一轮打印这行
		}
		IO.println("==========");
	}

	void deadLoopDemo() {
		IO.println("while 循环演示写错地方造成的死循环, 仅演示, 所以增加安全阀防止卡死");
		while (r <= 14) {
			IO.println("r = " + r);
			IO.println("当前循环次数: " + ++loopTimes);
			if (r == 12) {
				IO.println("---<>---");
				if (loopTimes > 20) {
					IO.println("!!! 循环次数已超 20, 终止 while !!!");
					break; // 如果没有这个 if, 就会卡进死循环
				}
				continue; // 当 r == 12 时, 重新开始循环, 之后一直进入此分支, 一直 continue, 永远轮不到后面的 r++
			}
			IO.println("r++: " + r++);
			IO.println("-----");
		}
		IO.println("==========");
	}

	/**
	 * 流程(过长, 可不看):
	 * i = 0 -> i++ (1) -> j = 0 -> j++ (1) -> j++ (2) -> i++ (1) -> j = 0 -> j++ (1) -> j++ (2) -> i++ (2) -> j = 0 -> j++ (1) -> break
	 * 即 打印 7 行: i=0 的 j=0, 1 ,2 、 i=1 的 j=0, 1, 2 、 i=2 的 j=0
	 */
	void loopLabel() {
		IO.println("通过标签来跳出多层循环");
		outer:
		for (int i = 0; i < 3; i++) {
			inner:
			for (int j = 0; j < 3; j++) {
				if (i == 2 && j == 1) {
					break outer;
				}
				IO.println("i = " + i + ", j = " + j); // 只打印到 i = 2, j = 0
				continue inner; // 这句可以删掉, 和不加的效果完全相同
			}
		}
		IO.println("==========");
	}

	void main() {
		whileNone();
		doWhileNone();
		whileLoops();
		IO.println("可以转为 for, 更简洁");
		forLoops();
		whileBreak();
		whileContinue();
		forBreak();
		forContinue();
		deadLoopDemo();
		loopLabel();
	}
}
