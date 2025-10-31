package JavaPro;

public class RemoveSpaces {

	public static void main(String[] args) {
		
		String str = "I love India so much";
		
		String result = str.replaceAll("\\s", "");
		
		System.out.println(result);

	}

}
