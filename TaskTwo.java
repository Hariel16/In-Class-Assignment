import java.util.Arrays;
public class TaskTwo {
    
    public static void main(String[] args) {
        int[]number={2,5,8,3,4,6,10,15,20,1,11};

	int x;

        x=number[1];
	number[1]=number[0];
        number[0]=x;

        System.out.println(Arrays.toString(number));



     }
}
