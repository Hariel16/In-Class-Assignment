import java.util.Arrays;
public class TaskThree {
    
    public static void main(String[] args) {
        int[]number={2,5,8,3,4,6,10,15,20,1,11};

	int x;

	int o=0;

	while (o<=number.length){
	
	for (int i=0;i<number.length-1;i++){
	if (number[i]>number[i+1]){
        x=number[i+1];
	number[i+1]=number[i];
        number[i]=x;
	}
	else{
	continue;
	}
	}
	o+=1;
	}

        System.out.println(Arrays.toString(number));



     }
}
