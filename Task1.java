import java.util.Scanner;
public class Task1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int sum = 0;
        int digitSum = 0;
        int reverse = 0;
        int primeCount = 0;
        int temp = Math.abs(number);
        int count = (number == 0) ? 1 : String.valueOf(Math.abs(number)).length();
        for(int i = 1; temp > 0; i++) {
        int digit = temp % 10;
        sum = sum + (int)Math.pow(digit, count);
        temp = temp / 10;
        reverse = reverse*10+digit;
        digitSum = digitSum + digit;        
        }
        for(int i = 1; i <= number; i++) {
        if(number % i == 0) {
        primeCount++;
        }
        }
        if(number > 1 && primeCount == 2) {
        System.out.println("Prime Number");
        } else {
         System.out.println("Not a Prime Number");
        }
        if(sum == Math.abs(number)){
            System.out.println(number +"Armstrong");
        }else{
            System.out.println(number +" not a Armstrong");
        }
        if(number == reverse){
            System.out.println(number +" is palindrome");
        }else{
            System.out.println(number +" is not a palindrome");

        }
        System.out.println("Sum of digits: " + digitSum);
        System.out.println("Reverce number :" + reverse);
        System.out.println("count:" +count); 
        if(number  > 0 ){
            System.out.print("Positive Integer");
        }else if( number  < 0 && number != 0){
            System.out.print("Negative Integer");
        }else{
            System.out.print("Zero");
        }
    }
}

        