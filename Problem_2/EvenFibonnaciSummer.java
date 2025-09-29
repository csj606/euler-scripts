package Problem_2;

public class EvenFibonnaciSummer {
    private int fibCeiling;

    public EvenFibonnaciSummer(int c){
        setFibCeiling(c);
    }

    private void setFibCeiling(int c){
        if(c > 0){
            fibCeiling = c;
        }else{
            c = 0;
        }
    }

    public int returnSum(){
        int sum = 0;
        int prev = 0;
        int cur = 2;
        while(cur < fibCeiling){
            sum += cur;
            int placeholder = cur;
            cur = (4* cur) + prev;
            prev = placeholder;
        }
        return sum;
    }


}
