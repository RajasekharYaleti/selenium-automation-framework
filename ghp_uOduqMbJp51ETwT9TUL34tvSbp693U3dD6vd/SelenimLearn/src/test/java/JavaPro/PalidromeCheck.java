package JavaPro;

public class PalidromeCheck {

	public static void main(String[] args) {
	  String str = "madam";
	  
	  String reverse = new StringBuilder(str).reverse().toString();
	  
	  if(str.equals(reverse)) {
		  System.out.println(str +" :is palidrome is reversed");
	  }else {
		  System.out.println(str +" :is palidrome is not reversed");
	  }

	}

}
