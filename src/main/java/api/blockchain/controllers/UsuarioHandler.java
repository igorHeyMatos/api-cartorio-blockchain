package api.blockchain.controllers;

import java.io.IOException;

import api.blockchain.models.Usuario;
import api.blockchain.services.UsuarioService;
import api.blockchain.utils.ExceptionHandlerUtil;
import api.blockchain.utils.ResponseUtil;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
public class UsuarioHandler implements HttpHandler {
    // Handler para o endpoint /usuarios, que lida com as requisições relacionadas aos usuários

    private UsuarioService service = new UsuarioService();
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        // Trata as requisições para o endpoint /usuarios
        try {
            String method = exchange.getRequestMethod();

            if("POST".equals(method)){
                // POST /usuarios - Cadastrar um novo usuário
                Usuario usuario = mapper.readValue(exchange.getRequestBody(), Usuario.class);
                service.cadastrarUsuario(usuario);
                ResponseUtil.sucesso(exchange, 201, "Usuário cadastrado com sucesso", null);
            } else if("GET".equals(method)){
                // GET /usuarios - Listar todos os usuários
                var usuarios = service.listarUsuarios();
                ResponseUtil.sucesso(exchange, 200, "Usuários listados com sucesso", usuarios);
            }
        } catch (Exception e) {
            // Trata as exceções e retorna a resposta adequada
            ExceptionHandlerUtil.handle(exchange, e);
        }
    }

}
