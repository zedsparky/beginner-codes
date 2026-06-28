public class skipNegativeValues {
    public static void main(String[]args){
        int numbers[]={1,-4,5,-9,-2};
        for (int n: numbers){
            if (n<0){ 
                continue;
            }
            System.out.println(n);
    }
}
}