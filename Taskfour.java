import java.util.Scanner;
public class TaskFour {
public static int search(int[] number, int key) {
for (int i = 0; i < number.length; i++) {
if (number[i] == key) {
return i; 
}
}
return -1; 
}

public static void main(String[] args) {

Scanner input= new Scanner(System.in);

int[]number={2,5,8,3,4,6,10,15,20,1,11};
int key = input.nextInt();

int result = search(number, key);

if (result != -1) {
System.out.println("Element found at index: " + result);
} 
else {
System.out.println("Element not found.");
}
}
}