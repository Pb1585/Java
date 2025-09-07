import java.util.StringJoiner;

public class StringJoinerDemo {

    public static void main(String[] args) {
        StringJoiner sj = new StringJoiner("-");
        sj.add("Prudhvvi");
        sj.add("Boll");
        System.out.println(sj);

        StringJoiner sj1 = new StringJoiner("-","%","%");

        sj1.add("Prudhvvi");
        sj1.add("Boll");
        System.out.println(sj1);


    }
}
