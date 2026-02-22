import java.util.Scanner;

public class forr{
    public static void main(String[]args){
        Scanner sc= new Scanner(System.in);
         System.out.println("Ingresa el numero con el que quieras que vaya sumando");
         int serie= sc.nextInt();
         System.out.println("Ingresa el numero con el que quieras parar");
         int detener = sc.nextInt();

        for(int i=0; i<=detener; i+=serie){
            System.out.println(i);

        }
    }

}