public class practise2 {
	public static void main(String[] args){
		String str1="HELLO";
		String str2=new String("WORLD");
		String result= str1+" "+str2;
		System.out.println(result);
		int length=result.length();
		System.out.println(length);
		char ch = result.charAt(1);
		System.out.println(ch);
		System.out.println(str1.replace('L', 'b'));
        String sentence ="Life Is Going Good!";
        String sub = sentence.substring(0,4);
        System.out.println(sub);
        System.out.println(sentence. toLowerCase());
        System.out.println(sentence. toUpperCase());
        String s="   Hii I m there";
        System.out.println(s.trim());

        String exp1="JAVA";
        System.out.println(exp1.compareTo("C"));
        System.out.println(exp1.compareTo("PYTHON"));
        System.out.println(exp1.compareTo("JAVA"));
	}
}

