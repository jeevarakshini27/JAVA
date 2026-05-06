import java.util.Scanner;
public class middlenumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if(n<100 || n>999){
            System.out.println("not a three digit number");
        }
        else {
            int mid =(n/10) %10;
                System.out.println("middle digit:" + mid);
            if(mid % 3 == 0){
                System.out.println("It is divisible by three");
            }
            else{
                System.out.println("It is not divisible by three");
            }
        }
    }
}

