import java.util.Scanner;

public class Day43 {

    public static void main(String[] args) {
       Scanner n = new Scanner(System.in);
        System.out.print("masukkan angka\t:");
        int angka = n.nextInt();
        
        for(int i = 1; i <= angka; i++)
            if (i % 3 ==0 && i % 5 ==0){
            System.out.println(i + " kelipatan 3 dan 5 ");
         }else if(i %3 == 0){
            System.out.println(i + " kelipatan 3 ");
        } else if (i % 5 ==0){
            System.out.println(i + " kelipatan 5 ");
        }
    
    }
    
}
