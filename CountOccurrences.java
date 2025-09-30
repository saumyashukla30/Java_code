class CountOccurrences {
    public static void main(String[] args) {
        int [] arr = {1, 2, 3, 4, 2, 5, 2};
        int num=4,count=0;
        for(int value:arr){
            if(value==num){
                count++;
            }
        }
        System.out.println("The number of occurrences of "+num+" is: "+count);
    }
}
