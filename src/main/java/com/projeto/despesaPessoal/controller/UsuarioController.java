package com.projeto.despesaPessoal.controller;

import com.projeto.despesaPessoal.entity.Usuario;
import com.projeto.despesaPessoal.service.UsuarioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/usuario")
public class UsuarioController {
    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService){this.usuarioService = usuarioService;}

    @GetMapping("/listarUsuarios")
    public ResponseEntity <List<Usuario>> listarUsuarios(){
        return new ResponseEntity<>(usuarioService.listarUsuarios(), HttpStatus.OK);
    }

    @GetMapping("/obterUsuarioPeloId/{idUsuario}")
    public ResponseEntity <Usuario> obterUsuarioPeloId(@PathVariable Integer idUsuario ){
        return ResponseEntity.ok(usuarioService.obterUsuarioPeloId(idUsuario));
    }

    @PostMapping("/adicionarUsuario")
    public ResponseEntity<Usuario> adicionarUsuario(@RequestBody Usuario usuario){
        Usuario novoUsuario = usuarioService.salvarUsuario(usuario);
        return new ResponseEntity<>(novoUsuario, HttpStatus.CREATED);
    }

    @PutMapping("/editarUsuario")
    public ResponseEntity<Usuario> editarUsuario(@RequestBody Usuario usuario){
        Usuario usuarioAtualizado = usuarioService.salvarUsuario(usuario);
        return ResponseEntity.ok(usuarioAtualizado);
    }

    @DeleteMapping("/apagarUsuario/{id}")
    public ResponseEntity<Void> apagarUsuario(@PathVariable Integer id){
        usuarioService.deletarUsuario(id);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("/login")
    public ResponseEntity<Usuario> login(
            @RequestBody Usuario usuario
    ) {

        return usuarioService.login(
                        usuario.getEmail(),
                        usuario.getSenha()
                )
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).build());

    }
}
