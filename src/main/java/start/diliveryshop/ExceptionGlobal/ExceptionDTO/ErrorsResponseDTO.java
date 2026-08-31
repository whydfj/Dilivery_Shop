package start.diliveryshop.ExceptionGlobal.ExceptionDTO;

public class ErrorsResponseDTO {

    private int status;
    private String message;

    public ErrorsResponseDTO(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public ErrorsResponseDTO() {
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
