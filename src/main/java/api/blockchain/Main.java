package api.blockchain;

import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpServer;

import api.blockchain.controllers.UsuarioHandler;
import api.blockchain.dao.ConnectionDB;

public class Main {
    public static void main(String[] args) throws Exception {

        // Inicializa o banco de dados e cria as tabelas necessárias
        ConnectionDB.inicializarBanco();

        // Configura o servidor HTTP e os endpoints
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/usuarios", new UsuarioHandler());
        server.setExecutor(null); 
        server.start();

        System.out.println("Servidor rodando em localhost:8080");
        
    }
}