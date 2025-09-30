// difference bettween the sum of even and odd number in java
class DiffSumOfEvenOdd {
    public static void main(String[] args) {
        
    
    int[] arr={1,2,3,4,5};
    int evensum=0,oddsum=0;
    for(int num:arr){
        if(num%2==0) evensum+=num;
        else oddsum+=num;
    }
    System.out.println(evensum-oddsum);
    }
}
