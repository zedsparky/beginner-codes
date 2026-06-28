/* Q2 Find the sum of: 10 20 30 40 50
Expected: 150*/

public class arraySum {
   public static void main(String[] args) {
    int sum =0;   
    int[] num ={10,20,30,40,50};
    for(int s:num){
        sum+=s;
    }
     System.out.println(sum);
    }
    }