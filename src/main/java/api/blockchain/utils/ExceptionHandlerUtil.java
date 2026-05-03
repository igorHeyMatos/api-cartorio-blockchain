package api.blockchain.utils;

import java.io.IOException;

import com.sun.net.httpserver.HttpExchange;

import api.blockchain.exceptions.CpfDuplicadoException;
import api.blockchain.exceptions.MenorIdadeException;

// Classe utilitária para lidar com exceções e enviar respostas de erro apropriadas
public class ExceptionHandlerUtil {
    public static void handle(HttpExchange exchange, Exception e) throws IOException{
        if(e instanceof MenorIdadeException){
            // Se a exceção for de menor idade, retorna um erro 409 com a mensagem da exceção
            ResponseUtil.erro(exchange, 409, e.getMessage());
        } else if(e instanceof CpfDuplicadoException){
            // Se a exceção for de CPF duplicado, retorna um erro 409 com a mensagem da exceção
            ResponseUtil.erro(exchange, 409, e.getMessage());
        }else{
            // Para outras exceções, imprime o stack trace e retorna um erro 500 de erro interno no servidor
            e.printStackTrace();
            ResponseUtil.erro(exchange, 500, "Erro interno no servidor");
        }
    }
}
