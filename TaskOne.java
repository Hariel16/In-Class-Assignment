import java.util.Scanner;

public class TaskOne {
    public static void main(String[]a){


        int[]number={2,5,8,3,4,6,10,15,20,1,11};

        Scanner input= new Scanner(System.in);

        int nombre=input.nextInt();

        for(int i=0;i< number.length;i++){
            
             if (!(nombre!=number[i])){
                 int target=i;
                 System.out.println("The index is"+target);
                 break;

                

            }
            else if  (nombre!=number[i]){
                continue;


            }
            }

            

        }





    }

