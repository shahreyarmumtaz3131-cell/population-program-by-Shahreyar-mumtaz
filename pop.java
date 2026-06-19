import java.util.Scanner;
    /*
Write a program that keeps taking input
population of countries until the user
enters a zero or negative value.

*/
public class pop{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER THE POPULATION OF COUNTRIES");
               int[] population= new int[100];
               int total=0;
               int count=0;
               double avg;
          while(true){
          int pop=sc.nextInt();
        if(pop<=0){
            break;
        }
        population[count]=pop;
        total=total+pop;
        count++;
    }
       avg=1.0*total/count;
       System.out.println("TOTAL OF POPULATION IS:"+total);
       System.out.println("TOTAL COUNT IS:"+count);
       System.out.println("AVERAGE OF POPULATION IS:"+avg);

    //    Above average population values are:
        System.out.println("ABOVE AVERAGE POPULATION VALUES ARE:");
       for(int i=0;i<=count;i++){
        if(population[i]>avg){
            System.out.println(population[i]);
        }
       }

    }
}