public class UserServiceTest {

    public static void main(String[] args) {

        UserService service = new UserService();

        String name = service.getName();

        if (name.equals("John")) {
            System.out.println("Test Passed");
        } else {
            System.out.println("Test Failed");
        }

    }

}