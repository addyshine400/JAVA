public  class Arraylargest2{
    public static int getlargest(int []num){
        int largest = num[0];
        for( int i =0; i<num.length ; i++){

            if (largest < num[i]){
            largest = num[i];
        }
        }
        return largest;
    }

    public static void main(String[] args) {
        int [] num = { 3,5,7,12,2};
        System.out.println(" the largest num is = " + getlargest(num));
    }

}