package Problem_2;

public class Main {
    public static void main(String[] args){
        EvenFibonnaciSummer solution = new EvenFibonnaciSummer(4_000_000);
        System.out.println(solution.returnSum());
    }
}
