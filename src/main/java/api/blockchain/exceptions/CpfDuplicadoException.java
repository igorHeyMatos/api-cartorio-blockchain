package api.blockchain.exceptions;

// Exceção personalizada para CPF duplicado
public class CpfDuplicadoException extends ValidationException {
    public CpfDuplicadoException(String message) {
        super(message);
    }

}
