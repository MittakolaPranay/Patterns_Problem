//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void trianglePattern(int n) {
        for(int i = 1; i <= n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void invertedTriangle(int n){
        for(int i = 1; i <= n; i++){
            for(int j = n; j >= i; j--){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void halfPyramid(int n){
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public static void characterPattern(char n) {
        for(char i = 'A'; i <= n; i++) {
            for(char j = 'A'; j <= i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public static void hallowRectangle(int n) {
        for(int i = 1; i <= n; i ++){
            for(int j = 1; j <= n; j++) {
                if(i == 1 || j == 1 || i == n || j == n){
                    System.out.print("*  ");
                }else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }

    public static void invertedRotatedHalfPyramid(int n) {
        for(int i = 1; i <= n; i++){
            for(int j = n; j > i; j--){
                System.out.print("   ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print("*  ");
            }
            System.out.println();
        }
    }

    public static void invertedHalfPyramid(int n) {
        int num = 1;
        for(int i = 1; i <= n; i ++){
            for(int j = n; j >= i; j--){
                System.out.print(num++ + " ");
            }
            num = 1;
            System.out.println();
        }
    }

    public static void floydTriangle(int n) {
        int num = 1;
        for(int i = 1; i <= n; i++) {
            for(int j = 1; j <= i; j++){
                System.out.print(num++ + "   ");
            }
            System.out.println();
        }
    }

    public static void zeroOneTriangle(int n) {
        int num = 1;
        for(int i = 1; i <= n; i++){
            if(i % 2 != 0) {
                for(int j = 1; j <= i; j++) {
                    System.out.print(num + "  ");
                    if(num == 1) {
                        num = 0;
                    } else {
                        num = 1;
                    }
                }
            }else {
                for(int j = 1; j <= i; j++){
                    if(num == 1){
                        num = 0;
                    }else {
                        num = 1;
                    }
                    System.out.print(num + "  ");
                }
            }
            System.out.println();

        }
    }

    public static void butterfly(int n) {
        for(int i = 1; i <= n/2; i++){

            for(int j = 1; j <= i; j++){
                System.out.print("*  ");
            }

            for(int j = n/2; j > i; j--){
                System.out.print("   ");
            }

            for(int j = n/2; j > i; j--){
                System.out.print("   ");
            }

            for(int j = 1; j <= i; j++){
                System.out.print("*  ");
            }
            System.out.println();
        }
        for(int i = 1; i <= n/2; i++){
            for(int j = n/2; j>= i; j--){
                System.out.print("*  ");
            }
            for(int j = 2; j <= i; j++){
                System.out.print("   ");
            }
            for(int j = 2; j <= i; j++){
                System.out.print("   ");
            }
            for(int j = n/2; j >=i; j--){
                System.out.print("*  ");
            }

            System.out.println();
        }
    }

    public static void solidRhombus(int n) {
        for(int i = 1; i <= n; i++){
            for(int j = n; j >= i; j--){
                System.out.print("  ");
            }
            for(int j = 1; j <=n; j++){
                System.out.print("*  ");
            }
            System.out.println();
        }
    }

    public static void hallowRhombus(int n) {
        for(int i = 1; i <= n; i++) {
            for(int j = n; j>= i; j--){
                System.out.print("  ");
            }
            for(int j = 1; j <= n; j++){
                if(i == 1 || j == 1|| i == n || j == n){
                    System.out.print("$  ");
                }else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }

    public static void diamond(int n){
        for(int i = 1; i <= n/2; i++){
            for(int j = n/2; j > i; j--){
                System.out.print("   ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print("*  ");
            }
            for(int j = 2; j <= i; j++){
                System.out.print("*  ");
            }
            System.out.println();
        }
        for(int i = 1; i <= n/2; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("   ");
            }
            for(int j = n/2; j > i; j--){
                System.out.print("*  ");
            }
            for(int j = n/2-1; j > i; j--){
                System.out.print("*  ");
            }
            System.out.println();
        }
    }

    public static void numberPyramid(int n){
        for(int i = 1; i <= n; i++) {
            for(int j = n; j > i; j--){
                System.out.print("    ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print(i+"   ");
            }
            for(int j = 2; j <= i; j++){
                System.out.print(i+"   ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        
    }
}