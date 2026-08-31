package start.diliveryshop.ExceptionGlobal;

import jakarta.persistence.OptimisticLockException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import start.diliveryshop.ExceptionGlobal.ExceptionDTO.ErrorsResponseDTO;
import start.diliveryshop.model.OrderProduct.Exception.OrderProductExeptionNotFound;
import start.diliveryshop.model.Orders.Exception.OrderExceptionNotFound;
import start.diliveryshop.model.Product.Exception.ProductExceptionNotFound;
import start.diliveryshop.model.Storage.Exception.StorageExceptionNotFound;
import start.diliveryshop.model.StorageProduct.Exception.StorageProductExceptionNotFound;
import start.diliveryshop.model.User.Exception.UserExeptionNotFound;

import java.util.stream.Collectors;

@RestControllerAdvice
public class ExceptionHandlerGlobal {

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<ErrorsResponseDTO> ExceptionRaceCondition409(ObjectOptimisticLockingFailureException ex){
        ErrorsResponseDTO responseDTO = new ErrorsResponseDTO(
                409,
                "Попробуйте позже, данный товар недостпен"
        );
        return  ResponseEntity.status(HttpStatus.CONFLICT).body(responseDTO);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorsResponseDTO> ExceptionValidation400(MethodArgumentNotValidException ex) {
        String cleanMessage = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(FieldError::getDefaultMessage)
                .collect(Collectors.joining(", "));

        if(cleanMessage.isEmpty()){
            cleanMessage = "Некорректные параметры запроса";
        }

        ErrorsResponseDTO errors = new ErrorsResponseDTO(
                400,
                cleanMessage
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorsResponseDTO> ExceptIllegalArgument400(IllegalArgumentException ex){
        ErrorsResponseDTO errors = new ErrorsResponseDTO(
                400,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

    @ExceptionHandler(UserExeptionNotFound.class)
    public ResponseEntity<ErrorsResponseDTO> UserExceptionNotFound404(UserExeptionNotFound ex) {
        ErrorsResponseDTO errors = new ErrorsResponseDTO(
                404,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errors);
    }

    @ExceptionHandler(OrderProductExeptionNotFound.class)
    public ResponseEntity<ErrorsResponseDTO> OrderProductExceptionNotFound404(OrderProductExeptionNotFound ex) {
        ErrorsResponseDTO errors = new ErrorsResponseDTO(
                404,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errors);
    }

    @ExceptionHandler(StorageProductExceptionNotFound.class)
    public ResponseEntity<ErrorsResponseDTO> StorageProductExceptionNotFound404(StorageProductExceptionNotFound ex) {
        ErrorsResponseDTO errors = new ErrorsResponseDTO(
                404,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errors);
    }

    @ExceptionHandler(ProductExceptionNotFound.class)
    public ResponseEntity<ErrorsResponseDTO> ProductExceptionNotFound404(ProductExceptionNotFound ex) {
        ErrorsResponseDTO errors = new ErrorsResponseDTO(
                404,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errors);
    }

    @ExceptionHandler(StorageExceptionNotFound.class)
    public ResponseEntity<ErrorsResponseDTO> StorageExceptionNotFound404(StorageExceptionNotFound ex) {
        ErrorsResponseDTO errors = new ErrorsResponseDTO(
                404,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errors);
    }

    @ExceptionHandler(OrderExceptionNotFound.class)
    public ResponseEntity<ErrorsResponseDTO> OrderExceptionNotFound404(OrderExceptionNotFound ex) {
        ErrorsResponseDTO errors = new ErrorsResponseDTO(
                404,
                ex.getMessage()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errors);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorsResponseDTO> ExceptionServer500(Exception ex){
        ErrorsResponseDTO errors = new ErrorsResponseDTO(
                500,
                "Ошибка на сервере"
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errors);
    }


}
