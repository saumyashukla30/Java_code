class countgreater {
    public static void main(String[] args) {
        int[] arr={1,14,25,37,40,14};
        int x=14,count=0;
        for(int num:arr){
            if(num>x) count++;
        }
        System.out.println(count);
    }
}
