package FILEHANDLING;
class Login<T, U> {
    private T username;
    private U password;

    public Login(T username, U password) {
        this.username = username;
        this.password = password;
    }

    public boolean authenticate(T inputUser, U inputPass) {
        return username.equals(inputUser) && password.equals(inputPass);
    }
}
public class Task03 {
    public static void main(String[] args) {
        Login<String, String> user = new Login<>("hani", "100234");
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("Enter username: ");
        String u = sc.nextLine();
        System.out.print("Enter password: ");
        String p = sc.nextLine();
        if (user.authenticate(u, p)) {
            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid credentials. Program terminated.");
            System.exit(0);
        }
        sc.close();
    }
}