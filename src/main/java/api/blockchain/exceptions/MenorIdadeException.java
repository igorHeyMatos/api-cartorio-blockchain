package api.blockchain.exceptions;

// Exceção personalizada para menor idade
public class MenorIdadeException extends ValidationException{
    public MenorIdadeException(String message) {
        super(message);
    }
}
