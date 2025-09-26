package Problem_1;

public class Factors {
    private static int sumOfSeqeunce(int ceiling, int n){
        if(n > ceiling){
            return 0;
        }else if(n * 2 > ceiling - 1){
            return n;
        }else{
            int seqNumber = (ceiling - 1)/n;
            return n * ((seqNumber) * (seqNumber + 1)/ 2);
        }
    }

    public static int sumOfFactorsOfThreeAndFive(int ceiling){
        int sum = 0;

        sum += sumOfSeqeunce(ceiling, 3);
        sum += sumOfSeqeunce(ceiling, 5);
        sum -= sumOfSeqeunce(ceiling, 15);

        return sum;
    }
}
