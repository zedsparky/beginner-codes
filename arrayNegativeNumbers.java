/*Q4Count how many negative numbers exist in: 
{1 -4 5 -9 -2} */
public class arrayNegativeNumbers {
    public static void main(String[] args) {
        int list[]={1,-4,5,-9,-2};
        int count =0;
        for(int negative:list)
          if (negative<0){
            System.out.println(negative);
            count++;
          }
          System.out.println("count="+count);  
    } 
}
