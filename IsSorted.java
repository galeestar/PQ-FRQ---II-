import java.util.Scanner;

public class IsSorted  {
    
    public boolean IsSorted(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < arr[i - 1]) {
                return false;
                

public static void main(String[] args) {
   try (Scanner sc = new Scanner(System.in)) { // Using try-with-resources
   // Ask the user to input the number of elements in the array
   System.out.print("Enter the number of elements: ");
   int n = sc.nextInt();
   
   // Create an array to store the input elements
   int[] arr = new int[n];

   // Read the array elements from the user
   System.out.println("Enter the elements:");
    for (int i = 0; i < n; i++) {
        arr[i] = sc.nextInt();
    }
    
    // Create an object of IsSorted and call the IsSorted method
    IsSorted obj = new IsSorted();
    boolean result = obj.IsSorted(arr);
    
    // Print whether the array is sorted or not
    if (result) {
        System.out.println("The array is sorted.");
    } else {
        System.out.println("The array is not sorted.");
    }    
}

