public class UserService {

    UserRepository repository = new UserRepository();

    public String getName() {
        return repository.getUserName();
    }

}
