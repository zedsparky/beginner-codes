//find array smallest element problem
public class arraySMallestELement {
public static void main (){
    int age[]={45,75,53,23,86,45,52,45,26};
    int lowestAge=age[0];
    for (int ages:age){
        if (lowestAge>ages){
            lowestAge=ages;
        }
    }
System.out.println(lowestAge);
}
}