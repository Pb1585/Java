import java.util.Optional;

public class OptionlDemo {

    public Optional<String> getUsername(Integer id) {
        String name = null;
        if (id == 101) {
            name = "prudhvi";
        } else if (id == 102) {
            name = "Bolla";
        } else if (id == 103) {
            name = "PB";
        }

        return Optional.ofNullable(name);
    }


    public static void main(String[] args) {
        OptionlDemo od = new OptionlDemo();
        Optional<String> os = od.getUsername(2000);
        if (os.isPresent()) {
            System.out.println(os.get());
        } else {
            System.out.println("data not found");
        }
    }

}
