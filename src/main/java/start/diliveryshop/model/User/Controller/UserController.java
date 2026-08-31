package start.diliveryshop.model.User.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import start.diliveryshop.model.User.DTO.UserCreateDTO;
import start.diliveryshop.model.User.DTO.UserResponceDTO;
import start.diliveryshop.model.User.DTO.UserUpdateAdressDTO;
import start.diliveryshop.model.User.DTO.UserUpdateEmailDTO;
import start.diliveryshop.model.User.Mapper.UserMapper;
import start.diliveryshop.model.User.Service.UserService;
import start.diliveryshop.model.User.User;

import java.util.List;

@Tag(name = "Пользователь и его информация")
@RestController
public class UserController {

    UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/user")
    @Operation(summary = "Cоздать пользователя", description = "создает пользователя с помощью json")
    public ResponseEntity<UserResponceDTO> createUser(@Valid @RequestBody UserCreateDTO dto) {
        return ResponseEntity.ok(UserMapper.convert_User_TO_UserResponceDTO(userService.createUser(dto)));
    }

    @GetMapping("/user/{id}")
    @Operation(summary = "Получить пользователя по id", description = "выводит одного пользователя по id")
    public ResponseEntity<UserResponceDTO> getUserByID(@PathVariable int id){
        return ResponseEntity.ok(UserMapper.convert_User_TO_UserResponceDTO(userService.findUserById(id)));
    }

    @GetMapping("/users")
    @Operation(summary = "Получить всех пользователей", description = "возвращает полный список пользователей")
    public List<UserResponceDTO> getalluser(){
        return userService.findUserall();
    }

    @DeleteMapping("/user/{id}")
    @Operation(summary = "Удалить пользователя по id",description = "удаляет пользователя по его id" )
    public void deleteUserByID(@PathVariable int id){
        userService.deleteuserbyid(id);
    }

    @PutMapping("/user/adres/{id}")
    @Operation(summary = "изменяет адресс пользователю",description = "изменяет адресс пользователю по его id" )
    public ResponseEntity<UserResponceDTO> updateUserAdressById(@PathVariable int id,@Valid @RequestBody UserUpdateAdressDTO dto){
        return ResponseEntity.ok(UserMapper.convert_User_TO_UserResponceDTO(userService.updateAdress(dto,id)));
    }

    @PutMapping("/user/email/{id}")
    @Operation(summary = "изменяет почту пользователю",description = "изменяет почту пользователю по его id" )
    public ResponseEntity<UserResponceDTO> updateUserEmailById(@PathVariable int id,@Valid @RequestBody UserUpdateEmailDTO dto){
        return ResponseEntity.ok(UserMapper.convert_User_TO_UserResponceDTO(userService.updateEmail(dto,id)));
    }


}
