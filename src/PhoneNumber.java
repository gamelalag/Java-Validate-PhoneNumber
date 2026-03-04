import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PhoneNumber {
    private static String REGEX = "^\\(\\d{2}\\)-\\(0\\d{9}\\)$";
    public static boolean validate(String phonenumber){
        return phonenumber.matches(REGEX);
    }

}
