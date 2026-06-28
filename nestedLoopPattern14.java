import java.util.Scanner;
public class nestedLoopPattern14 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter rows to be printed=");
        int rows= sc.nextInt();
      for(int i =1;i<=rows;i++){
            for(int j =1;j<=i;j++){
               // if (i==3&&j==2||i==4&&j==2||i==4&&j==3) {
                     if (j == 1 || j == i || i == rows) {
                    System.out.print("|*|");                    
                }else{System.out.print("   ");}
            }System.out.println();
         }sc.close();
    }
}
