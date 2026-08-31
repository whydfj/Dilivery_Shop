package start.diliveryshop.model.User.Mapper;

import start.diliveryshop.model.User.DTO.UserCreateDTO;
import start.diliveryshop.model.User.DTO.UserResponceDTO;
import start.diliveryshop.model.User.User;

public class UserMapper {
    public static User convert_UserCreateDTO_TO_User(UserCreateDTO userCreateDTO) {
        return new User(
                userCreateDTO.getUsername(),
                userCreateDTO.getAge(),
                userCreateDTO.getEmail(),
                userCreateDTO.getAdress(),
                userCreateDTO.getPhone());
    }

    public static UserResponceDTO convert_User_TO_UserResponceDTO(User user) {
        return new UserResponceDTO(user.getId(), user.getUsername(), user.getAge(), user.getEmail(), user.getAdress(), user.getPhone());
    }


}
