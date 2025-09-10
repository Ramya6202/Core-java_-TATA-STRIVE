package Main;
import java.util.regex.*;

public class Regex {

    public static void main(String[] args) {
        Pattern P = Pattern.compile(".s");
        Matcher m = P.matcher("as");
        boolean p = m.matches();
        boolean b2 = Pattern.compile(".s").matcher("as").matches();
        boolean b3 = Pattern.matches(".s", "as");
        System.out.println(p + " " + b2 + " " + b3);
    }

}
