/**
 * @author zap
 */
public class MyClass {


	public static void main(String[] args) {
		String str1 = "abc";
		String str2 = "abc";
		String str3 = "abc";
		String str4 = "abc";
		System.out.println(str1.intern());
		System.out.println(str2.intern());
		System.out.println(str3.intern());
		System.out.println(str4.intern());
		System.out.println("  ");
		//str2 ;
		str4 = "zzz";
		System.out.println(str1.intern());
		System.out.println(str2.intern());
		System.out.println(str3.intern());
		System.out.println(str4.intern());
	}
}
