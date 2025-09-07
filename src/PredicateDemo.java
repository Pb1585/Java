import java.util.function.BiFunction;
import java.util.function.Predicate;

public class PredicateDemo {
    public static void main(String[] args) {
       BiFunction<Integer,Integer,Integer> bif = (a,b) -> a+b;
        System.out.println(bif.apply(1,3));
    }
}
