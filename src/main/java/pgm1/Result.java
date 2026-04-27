package pgm1;

public class Result {

	public static String Display(int a) {
		if(a<0 || a>100) {
			return "invalid";
		}else if(a < 40) {
			return "fail";
		}else {
			return "pass";
		}
	}
	
	public static void main(String [] args) {
		System.out.println(Result.Display(55));
	}
}
