package presentation;

public class TestHash {
    public static void main(String[] args) {
        String password = "123456";

        int hash = 7;
        for (int i = 0; i < password.length(); i++) {
            hash = hash * 31 + password.charAt(i);
        }

        System.out.println(hash);
    }
}
