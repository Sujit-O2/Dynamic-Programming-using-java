import java.util.Arrays;

public class Stairchain {
    public static void main(String[] args) {
          int [] ll=new int[4];
        Arrays.fill(ll,-1);
        
        System.out.println(memorization(3,ll));
        System.out.println(tabulation(3));
    }
   public static int memorization(int i, int[] ll){

        if(i<=2) return i;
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
        aa[2]=2;
        for(int i=3;i<=a;i++){
            aa[i]=aa[i-1]+aa[i-2];
        }
        return aa[a];
    }  
}
