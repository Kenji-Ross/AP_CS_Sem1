/*
    Lecture note example - Random!!
*/

class LectureRandom{
    public static void main(String args[]) {
        // Your Code Goes here!
        System.out.println((int)(Math.random()*2));
        System.out.println(Math.random()*5);
        System.out.println(Math.random()*20+15);
        System.out.println(Math.random()*(2523-1472)+1472);
        System.out.println((int)(Math.random()*(513-(-342))-342));
        double num1 = Math.random()*(75-30)+30;
        double num2 = Math.random()*(160-80)+80;
        System.out.println((int)(Math.random()*(num2-(num1))+num1));
        
	}
}
