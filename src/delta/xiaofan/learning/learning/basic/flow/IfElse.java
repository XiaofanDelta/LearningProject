package delta.xiaofan.learning.learning.basic.flow;

public class IfElse {
	int a = 0;
	int b = 0;
	int c = 0;
	int d = 0;
	int x = 5;

	void main() {
		IO.println("==========");
		IO.println("基础写法");
		if (a == 0) IO.println("a为0");
		if (b == 0) IO.println("b为0"); else IO.println("b不为0");
		if (c > 0) IO.println("c大于0"); else if (c < 0) IO.println("c小于0"); // 注: 这样写会导致 c == 0 时什么也不输出
		if (d > 0) IO.println("d大于0"); else if (d < 0) IO.println("d小于0"); else IO.println("d不大于也不小于0");

		IO.println("==========");
		IO.println("和上面等效的写法, 更清晰, 也能写更多");
		if (a == 0) {
			IO.println("a为0");
		}

		if (b == 0) {
			IO.println("b为0");
		} else {
			IO.println("b不为0");
		}

		if (c > 0) {
			IO.println("c大于0");
		} else if (c < 0) {
			IO.println("c小于0");
		} // 注: 这样写会导致 c == 0 时什么也不输出

		if (d > 0) {
			IO.println("d大于0");
		} else if (d < 0) {
			IO.println("d小于0");
		} else {
			IO.println("d不大于0也不小于0");
		}

		IO.println("==========");
		// 悬空 else 坑
		if (a < 0)
			if (b > 0) IO.println("A");
			else
				IO.println("B");

		// else 总和最近的且未匹配的 if 配对, 所以可整理为:
		if (a < 0) {
			if (b > 0) {
				IO.println("A");
			} else {
				IO.println("B");
			}
		}
		// 结果: 什么也不输出
		IO.println("==========");

		// 补充说明:
		// if (x = 5) {} // 编译错误: int 不能转为 boolean. 这是新手容易犯的错误, = 是赋值, == 才是比较
		// if (1) {} // 编译错误: Java 的 if 条件必须是 boolean, 不像 C 那样接收非 0
		// Javascript 真的有点神, if 条件里什么都可以放, 并且只要里面不是 null/undefined/false/""/0/-0/0n/NaN 都可以通过, 你哪怕放个 [] 都可以过
	}
}
