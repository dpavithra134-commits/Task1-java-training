import java.util.Scanner;
class Hr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter employee salaries:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        int highest = a[0];
        for (int i = 1; i < n; i++) {
            if (a[i] > highest) {
                highest = a[i];
            }
        }
        System.out.println("Highest Salary = " + highest);
    }
}
