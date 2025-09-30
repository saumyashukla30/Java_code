class BasicArray{
    public static void main(String[] args) {
        int[] a={1,3,5,6,8,9};
        for(int i=0;i<5;i++){
            System.out.println(a[i]+" ");
        }
        int i=0;
        while(i<5){
            System.out.println(a[i]);
            i++;
        }
        int j=0;
        do{
        System.out.println(a[j]);
        j++;

        }
        while(j<5);
        // why you are using for loop when you print the array
        // TC is same
        //we know the number of iterations in for loop 
        //but in while we not know the number of iteration
    }
}