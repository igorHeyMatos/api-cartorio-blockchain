package api.blockchain.utils;

import java.io.IOException;

import api.blockchain.dto.ApiResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;

// Classe utilitária para enviar respostas padronizadas da API
public class ResponseUtil {
    private static final ObjectMapper mapper = new ObjectMapper();

    // Método para enviar uma resposta de sucesso com os dados e a mensagem fornecidos
    public static void sucesso(HttpExchange exchange, int status, String msg, Object dados) throws IOException{
        enviar(exchange, status, new ApiResponse(true, msg, dados));
    }

    // Método para enviar uma resposta de erro com a mensagem fornecida
    public static void erro(HttpExchange exchange, int status, String msg) throws IOException{
        enviar(exchange, status, new ApiResponse(false, msg, null));
    }

    // Método privado para enviar a resposta formatada como JSON para o cliente
    public static void enviar(HttpExchange exchange, int status, ApiResponse response) throws IOException {
        String json = mapper.writeValueAsString(response);
        exchange.getResponseHeaders().add("Content-Type", "application/json");
        exchange.sendResponseHeaders(status, json.getBytes().length);
        exchange.getResponseBody().write(json.getBytes());
        exchange.getResponseBody().close();
    }
}
