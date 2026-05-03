package api.blockchain.services;

import java.util.List;

import api.blockchain.exceptions.CpfDuplicadoException;
import api.blockchain.exceptions.MenorIdadeException;
import api.blockchain.models.Usuario;
import api.blockchain.repositorys.UsuarioRepository;

public class UsuarioService {

    // Instância do repositório para acessar os dados dos usuários
    private UsuarioRepository repository = new UsuarioRepository();

    // Método para cadastrar um novo usuário, com validações de idade e CPF duplicado
    public void cadastrarUsuario(Usuario usuario) {
        if(usuario.getIdade() < 18) {
            throw new MenorIdadeException("Usuário deve ser maior de idade para se cadastrar");
        }

        if(repository.listarUsuarios().stream().anyMatch(u -> u.getCpf().equals(usuario.getCpf()))) {
            throw new CpfDuplicadoException("CPF já cadastrado");
        }

        repository.salvar(usuario);
    }

    // Método para listar todos os usuários cadastrados
    public List<Usuario> listarUsuarios() {
        return repository.listarUsuarios();
    }
}
