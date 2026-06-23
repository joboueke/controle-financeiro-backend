package com.projeto.despesaPessoal.service;

import com.projeto.despesaPessoal.entity.Usuario;
import com.projeto.despesaPessoal.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

import java.util.List;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository){ this.usuarioRepository = usuarioRepository;}

    public List<Usuario> listarUsuarios(){return usuarioRepository.findAll();}

    public Usuario obterUsuarioPeloId(Integer id){return usuarioRepository.findById(id).orElse(null);}

    public Usuario salvarUsuario(Usuario usuario){
        return usuarioRepository.save(usuario);
    }

    public void deletarUsuario(Integer id){
        usuarioRepository.deleteById(id);
    }
    public Optional<Usuario> login(
            String email,
            String senha
    ) {

        return usuarioRepository
                .findByEmailAndSenha(email, senha);

    }
}
