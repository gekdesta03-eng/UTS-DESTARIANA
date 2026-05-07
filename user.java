public class user {

    protected String username;
    protected String password;

    public user(String username, String password) {

        this.username = username;
        this.password = password;
    }

    public boolean login(String user, String pass) {

        return username.equals(user) &&
               password.equals(pass);
    }
}