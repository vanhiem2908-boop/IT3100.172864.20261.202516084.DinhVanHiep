package hust.soict.computerscience.garbage;
import java.util.Random;

public class concatenationInLoops {
    public static void main(String[] args) {
        Random r = new Random(123);
        long start = System.currentTimeMillis();

        String s = "";
        for (int i = 0; i < 10000; i++) {
            s += r.nextInt(2);
        }
        System.out.println("String length: "+ s.length());

        System.out.println("String: " +
                (System.currentTimeMillis() - start) + " ms");

        r = new Random(123);
        start = System.currentTimeMillis();

        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < 10000; i++) {
            sb.append(r.nextInt(2));
        }

        s = sb.toString();
        System.out.println("StringBuffer: " +
                (System.currentTimeMillis() - start) + " ms");

        r = new Random(123);
        start = System.currentTimeMillis();

        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 10000; i++) {
            builder.append(r.nextInt(2));
        }

        s = builder.toString();
        System.out.println("StringBuilder: " +
                (System.currentTimeMillis() - start) + " ms");
    }
}
