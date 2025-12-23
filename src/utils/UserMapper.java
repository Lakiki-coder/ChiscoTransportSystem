import models.User;
import responses.RegisterUserResponse;


import java.util.Optional;

public class UserMapper {

    public static Optional<User> map(RegisterUser request) {

        User user = new User();

        user.setFullname(request.getFullname());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setGender(request.getGender());
        user.setAlternativeNumber(request.getAlternativeNumber());

        return Optional.of(user);
    }


    public static RegisterUserResponse response(User user){

        RegisterUserResponse response = new RegisterUserResponse();

        response.setFullname(user.getFullname());
        response.setEmail(user.getEmail());
        response.setGender(user.getGender());
        response.setPhone(user.getPhone());
        response.setAlternativeNumber(user.getAlternativeNumber());

        return response;
    }
}
