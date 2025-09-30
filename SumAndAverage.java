import java.util.Scanner;

class SumAndAverage {
    public static void main(String[] args) {
        int size;
        Scanner sc=new Scanner(System.in);//system.in current system me data input lena
        System.out.println("Enter the size of Array: ");
        size=sc.nextInt();
        int[] a=new int[size];
        System.out.println("Enter the Elements of Array: ");
        for (int i = 0; i < size; i++) {
            a[i]=sc.nextInt();
        }
        System.out.println("Here your Elements of Array: ");
        for (int i = 0; i < a.length; i++) {
            System.out.println(a[i]);
        }
        int Sum = 0;
        for(int i=0;i<a.length;i++){
         Sum=Sum+a[i];
        }
        System.out.println("The sum of Elements is :"+Sum);
        double Avg=Sum/size;
        System.out.println("The Average of Array element is: "+Avg);
        sc.close();
    }
}
