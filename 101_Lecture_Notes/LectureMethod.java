/* 
    Lecture note example - Methods
*/
import java.util.Scanner;
class LectureMethod{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Number 1:");
        int bum1 = sc.nextInt();
        System.out.println("Number 2:");
        int bum2 = sc.nextInt();
        System.out.println();
        
        int num1srd = srd(bum1);
        System.out.println(num1srd);
        System.out.println(srd(bum2));
        
        System.out.println(absolute(bum1));
        System.out.println(absolute(bum2));
	}
	
	public static int srd(int a){
	    return a*a;
	}
	public static int absolute(int a){
	    if (a<0){
	        a = a*(-1);
	        return a;
	    }
	    else{
	        return a;
	    }
	}
	
}