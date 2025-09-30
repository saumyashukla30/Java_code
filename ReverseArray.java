import java.util.Scanner;

class ReverseArray {
    public static void main(String[] args) {
        // int[] a={1,2,3,4,5,6};
        // System.out.println("Reverse Array: ");
        // for(int i=4;i>=0;i--){
        //     System.out.println(a[i]+" ");
        // }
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
        System.out.println("Here your Reverse Elements of Array: ");
        for (int i =a.length-1; i>=0; i--) {
            System.out.println(a[i]+"");
        }
        sc.close();
    }
}
