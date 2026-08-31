package start.diliveryshop.model.User.Service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import start.diliveryshop.model.User.DTO.UserCreateDTO;
import start.diliveryshop.model.User.DTO.UserResponceDTO;
import start.diliveryshop.model.User.DTO.UserUpdateAdressDTO;
import start.diliveryshop.model.User.DTO.UserUpdateEmailDTO;
import start.diliveryshop.model.User.Exception.UserExeptionNotFound;
import start.diliveryshop.model.User.Mapper.UserMapper;
import start.diliveryshop.model.User.Repository.UserRepository;
import start.diliveryshop.model.User.User;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(UserCreateDTO userCreateDTO) {
        if(userRepository.existsByEmail(userCreateDTO.getEmail())){
            throw new IllegalArgumentException("такая почта уже есть");
        }

        if(userRepository.existsByPhone(userCreateDTO.getPhone())){
            throw new IllegalArgumentException("такой телефон уже есть");
        }

        return userRepository.save(UserMapper.convert_UserCreateDTO_TO_User(userCreateDTO));
    }

    public User findUserById(int id){
        return userRepository.findById(id).orElseThrow(() -> new UserExeptionNotFound("Пользователь по id="+id+" не найден"));
    }

    public List<UserResponceDTO> findUserall(){
        List<User> users = userRepository.findAll();
        List<UserResponceDTO> userResponceDTOs = new ArrayList<>();

        for(User user : users){
            userResponceDTOs.add(UserMapper.convert_User_TO_UserResponceDTO(user));
        }
        return userResponceDTOs;
    }

    public void deleteuserbyid(int id){
        userRepository.findById(id).orElseThrow(() -> new UserExeptionNotFound("Пользователь по id="+id+" не найден"));
        userRepository.deleteById(id);
    }

    @Transactional
    public User updateAdress(UserUpdateAdressDTO updateAdressDTO,int id) {
        User user = userRepository.findById(id).orElseThrow(()-> new UserExeptionNotFound("Пользователь по id="+id+" не найден"));
        user.setAdress(updateAdressDTO.getAdress());
        return userRepository.save(user);
    }

    @Transactional
    public User updateEmail(UserUpdateEmailDTO updateEmailDTO, int id) {
        if(userRepository.existsByEmail(updateEmailDTO.getEmail())){
            throw new IllegalArgumentException("такая почта уже есть");
        }
        User user = userRepository.findById(id).orElseThrow(()-> new UserExeptionNotFound("Пользователь по id="+id+" не найден"));
        user.setEmail(updateEmailDTO.getEmail());
        return userRepository.save(user);
    }



}
