public class arrayFindLargestElement {
    public static void main(String[] args) {
       int[] arr = {45,75,53,23,86,45,52,45,26};
       int largest= arr[0]; 
       for (int i : arr) {
     if (i > largest) {
                largest = i;
            }
        }
        System.out.println("Largest element = " + largest);
    }
}