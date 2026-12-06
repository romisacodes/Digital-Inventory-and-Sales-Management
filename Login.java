
public class Login {

    private static final String USERNAME = "admin";
    private static final String PASSWORD = "1234";

    public static boolean authenticate(String username, String password) {

        return USERNAME.equals(username) && PASSWORD.equals(password);
    }
}
