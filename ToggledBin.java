import java.util.Scanner;

public class ToggledBin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        String bin=Integer.toBinaryString(n);
        //System.out.println(bin);
        StringBuilder tog=new StringBuilder();

        for(char c:bin.toCharArray()){
            if(c=='0'){
                tog.append('1');
            }
            else
            {
                tog.append('0');
            }
        }

        int res=Integer.parseInt(tog.toString(),2);

        System.out.println(res);

    }
    
}
