package delta.xiaofan.learning.learning.basic.flow;

public class SwitchTypes {
	int day = 2;
	String type;
	String fruit = "🍐";
	final String PEACH = "🍑";
	String mango = "🥭"; // 实际未使用, 用于演示 case 不能是普通变量

	void main() {
		IO.println("传统 switch 写法");
		switch (day) {
			case 1:
				IO.println("第1天, 今天休息☕️");
				break;
			case 2:
				IO.println("第2天, 今天休息🍵");
				break;
			case 3:
				IO.println("第3天, 今天是工作日💻");
				break;
			default:
				IO.println("第" + day + "天");
				break; // 最后一块, 可写可不写, 写不写后面 switch 都会结束
		}
		// 打印: 第2天, 今天休息🍵

		IO.println("==========");
		IO.println("如果忘了加 break, 就会发生case穿透");
		switch (day) {
			case 1:
				IO.println("第1天, 今天休息☕️");
			case 2:
				IO.println("第2天, 今天休息🍵");
			case 3:
				IO.println("第3天, 今天是工作日👨‍💻");
			default:
				IO.println("第" + day + "天");
		}
		/* 打印:
			第2天, 今天休息🍵
			第3天, 今天是工作日👨‍💻
			第2天
		 */

		IO.println("==========");
		IO.println("JDK 14+ 新写法, 不加 break 也不会穿透");
		switch (day) {
			case 1 -> IO.println("第1天, 今天休息☕️");
			case 2 -> IO.println("第2天, 今天休息🍵");
			case 3 -> IO.println("第3天, 今天是工作日👨‍💻");
			default -> IO.println("第" + day + "天");
		}
		// 打印: 第2天, 今天休息🍵

		/* 不能混用新写法和旧写法, 编译不通过:
		switch (day) {
			case 1 -> IO.println("第1天, 今天休息☕️");
			case 2 -> IO.println("第2天, 今天休息🍵");
			case 3 -> IO.println("第3天, 今天是工作日👨‍💻");
			default:
				IO.println("第" + day + "天");
		}
		 */

		IO.println("==========");
		IO.println("switch 表达式, 注意返回值不用 return 而是 yield");
		type = switch (day) {
			case 1, 2 -> "休息日";
			case 3 -> "工作日";
			default -> {
				IO.println("无法查询: " + day);
				yield "未知";
			}
		};
		IO.println("当前日期类型: " + type); // 打印: 当前日期类型: 休息日

		/*
		// switch 表达式必须覆盖所有可能, 不然编译错误. 但普通 switch 不会
		type = switch (day) {
			case 1, 2 -> "休息日";
			case 3 -> "工作日";
		}

		// 如果 switch 表达式用 return, 会编译错误: 'java: 尝试从 switch 表达式返回'
		type = switch (day) {
			case 1, 2 -> "休息日";
			case 3 -> "工作日";
			default -> {
				return "未知";
			}
		};
		*/

		IO.println("==========");
		IO.println("switch(String)");
		IO.print(fruit + ": ");
		switch (fruit) {
			case "🍎" -> IO.println("苹果");
			case "🍐" -> IO.println("梨子");
			case "🍌" -> IO.println("香蕉");
			case "🍊" -> IO.println("橘子");
			case PEACH -> IO.println("桃子"); // 使用常量, 不会报错
			// case mango -> IO.println("芒果"); // 这行会编译报错, case 后面跟着的是编译器常量
			default -> IO.println("未知");
		}
		IO.println("==========");

		/* 编译错误, 不支持这些类型
		long l = 1L;
		double d = 1.D;
		boolean b = true;
		switch(l) {}
		switch(d) {}
		switch(b) {}
		*/
	}
}
