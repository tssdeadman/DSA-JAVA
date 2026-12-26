package PatternProblem;

public class PatternOne {
    public static void main(String[] args) {
//        pattern01(5);
//        patternQ2(5);
//        patternQ3(5);
//        patternQ4(5);
          patternQ5(5);
    }
    static void pattern01(int n){
        for(int row=1; row<=n;row++){
            for(int s=1; s<=n-row; s++){
                System.out.print(" ");
            }
            for(int col=1;col<=row;col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void patternQ2(int n){
        for(int row =1; row<=n; row++){
            for(int s=n-1; s>n-row; s--){
                System.out.print(" ");
            }
            for(int col=n; col>=row; col--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void patternQ3(int n){
        for(int row = 1; row<=n;row++){
            for(int s=1; s<=n-row;s++){
                System.out.print(" ");
            }
            for(int col=1; col<=2*row-1;col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void patternQ4(int n){
        for(int row=1; row<=n; row++){
            for(int s=1;s<row;s++){
                System.out.print(" ");
            }
            for(int col=1;col<=(2*n)-(2*row-1);col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void patternQ5(int n){
        for(int row=1; row<=2*n;row++){
            int totalC = row>n ? row-n:n;
            for(int col=row;col<=totalC;col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
