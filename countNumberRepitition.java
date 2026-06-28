public class countNumberRepitition {
    public static void main(String[] args) {
        int [] arr={10,20,10,30,10,40};
        int count=0;
        for (int i : arr) {
            if(i==10){
                count++;
            }
    }
    System.out.println( " 10 appears " + count +" times ");
        }
}
