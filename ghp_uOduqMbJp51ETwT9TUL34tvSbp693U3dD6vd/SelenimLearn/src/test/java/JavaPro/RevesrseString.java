package JavaPro;

public class RevesrseString {

	public static void main(String[] args) {
		
		String str = "Rajasekhar Yaleti";
		
		String reverse = new StringBuilder(str).reverse().toString();
		
		System.out.println("Reverse String is: "+ reverse);

	}

}
