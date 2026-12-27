package delta.xiaofan.learning.learning.basic.packages;

import java.util.TimeZone;
import java.time.*;
import static java.lang.Math.PI;
import delta.xiaofan.learning.learning.LearningProject;
import java.lang.String;
import java.util.Date;
// import java.sql.Date; // 编译错误, Date 有歧义, 这时得用限定全名

public class ImportBasics {
	void main() {
		IO.println("使用 import java.util.TimeZone 导入 TimeZone 类");
		IO.println("目前时区 (TimeZone.getDefault().getID()):  " + TimeZone.getDefault().getID());
		IO.println();
		IO.println("使用 import java.time.* 导入 java.time 里面所有类, 但不含子包");
		IO.println("当前本地时间 (LocalDateTime.now()): " + LocalDateTime.now());
		IO.println();
		IO.println("使用 import static java.lang.Math.PI 导入 PI 字段");
		IO.println("PI = " + PI);
		IO.println();
		IO.println("使用 import delta.xiaofan.learning.learning.LearningProject 导入我自己的类");
		IO.println("作者 (new LearningProject().AUTHOR_NAME): " + new LearningProject().AUTHOR_NAME);
		IO.println();
		IO.println("也可以不用导入, 使用全限定名");
		IO.println("随机 UUID (java.util.UUID.randomUUID()): " + java.util.UUID.randomUUID());
		IO.println();
		IO.println("java.lang 自动导入");
		IO.println("Integer 类型最大值 (Integer.MAX_VALUE) = " + Integer.MAX_VALUE);
		IO.println();
		IO.println("如果真的 import java.lang.String 也没事, 多一段罢了");
		IO.println("String.valueOf(1) = " + String.valueOf(1));
		IO.println();
		IO.println("使用 import java.util.Date 又同时使用 import java.sql.Date 会编译错误, Date有歧义");
		IO.println("所以我只 import java.util.Date");
		IO.println("Date(0) = " + new Date(0));
		IO.println("java.sql.Date.valueOf(LocalDate.now()) = " + java.sql.Date.valueOf(LocalDate.now()));
	}
}
