import java.util.*; 
class UserMainCode
{
public int addLastDigits(int input1,int input2)
{
if(input1<0)
input1=(-1)*input1;
if(input2<0)
input2=(-1)*input2;
return (input1%10)+(input2%10);
}
}

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        int a = sc.nextInt();
        if (!sc.hasNextInt()) return;
        int b = sc.nextInt();
        UserMainCode umc = new UserMainCode();
        System.out.println(umc.addLastDigits(a,b));
    }
}

