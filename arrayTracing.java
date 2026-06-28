//Q3 Find the smallest element in: 45 75 53 23 86 45 52 45 26
public class arrayTracing {
    public static void main(String[] args) {
        int n[] ={45,75,53,23,86,45,52,45,26};
        int lowestElement=n[0];
        for(int num:n){
            if (lowestElement>num){
                lowestElement=num;
            }
        }
        System.out.println(lowestElement);
    }
}
