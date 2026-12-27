/*
这是本文件的身份, 表示这个 java 文件在 delta.xiaofan.learning.learning.basic.packages 包下

package 声明之前只允许有注释和空行, 它是文件里第一条真正的语句

默认包(没写package的), 不能被有包的类引用

包名必须和目录结构对应, 例如本类必须放在 src/nothing/xiaofan_delta/learning/basic/packages/ 下
若移动了文件却没改 package 行(或反过来):

单文件编译时: 单文件编译不检查目录, 所以能编译通过

运行时: java 按包名找 class 文件: java -cp out a.b.Foo
会报 Error: Could not find or load main class a.b.Foo
因为它找的是 out/a/b/Foo.class, 而文件不在那个路径

别人按包名找它: 编译期"cannot find symbol"
同在 a.b 包里的另一个类 import a.b.Foo 时, javac 沿 sourcepath 找 a/b/Foo.java, 找不到

Maven: 立刻报错, 编译会失败

IDE: 有 "Package name does not correspond to file path" 检查, 会划红线(不过可以忽略或关闭)
 */
package delta.xiaofan.learning.learning.basic.packages;

import delta.xiaofan.learning.learning.basic.packages.utils.DemoHelper;

public class PackageBasics {
	DemoHelper helper = new DemoHelper(); // 子包类需要 import
	EmoHelper helper2 = new EmoHelper(); // 同包类不需要 import

	void main() {
		helper.hello();
		helper2.hello();
	}
}
