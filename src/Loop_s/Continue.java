package Loop_s;

public class Continue {
    static void main(){
        for(int i=1;i<=30; i++){
            System.out.println(i);
            if(i==12) continue;
            System.out.println("Good Morning");
        }
    }
}
