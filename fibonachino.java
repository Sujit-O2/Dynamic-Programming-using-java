import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class fibonachino {
    public static void main(String[] args) {
        int [] ll=new int[11];
        Arrays.fill(ll,-1);
        
        // System.out.println(memorization(10,ll));
        System.out.println(tabulation(10));

        
    }
    public static int memorization(int i, int[] ll){

        if(i<=1) return i;
        if(ll[i]>-1)
        return ll[i];
        else return memorization(i-1,ll)+memorization(i-2,ll);

        

        

    }
    public static int tabulation(int a){
        if (a==0||a==1){
            return a;

        }
        int []aa=new int[a+1];
        aa[0]=0;
        aa[1]=1;
        for(int i=2;i<=a;i++){
            aa[i]=aa[i-1]+aa[i-2];
        }
        return aa[a];
    }
}
