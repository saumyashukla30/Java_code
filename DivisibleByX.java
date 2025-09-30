// count element divisible by x
class DivisibleByX {
    public static void main(String[] args) {
        int[] arr={10,15,20,25};
        int x=3;
         int count=0;
         for(int num:arr){
            if(num%x==0){
                count++;
            }
         }
         if(count==1){
            System.out.println("The numbers divisible by x is "+count);
         }
         else{
         System.out.println("The number is not at all divible by x");
         }
    }
}
