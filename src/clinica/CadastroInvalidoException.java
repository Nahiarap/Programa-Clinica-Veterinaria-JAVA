package clinica;

/**
 * Exceção lançada quando ocorre algum erro de validação durante o cadastro
 * de um animal, sinalizando que a operação deve ser interrompida.
 */
public class CadastroInvalidoException extends Exception {
    public CadastroInvalidoException(String message) {
        super(message);
    }
}
