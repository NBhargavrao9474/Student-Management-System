
public class Patternn8 {

    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {

            for (char ch = 'E'; ch > (char)('E' - i); ch--) {
                System.out.print(" " + ch);
            }
            System.out.println();
        }

    }
}
