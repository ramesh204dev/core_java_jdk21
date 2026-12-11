package core_java_jdk21;

/*
 * Integer is immuatable class 
 * default IntegerCache -128 to 127
 * you can increase the cache using -XX:AutoBoxCacheMax=500 
 * javac 
 * java 
 */
public class TestInegerCache {

	public static void main(String[] args) {
		System.out.println("Main started");
		Integer a = 200;
		Integer b=200;
		
		System.out.println(a==b);
		System.out.println(a.equals(b));

	}

}
