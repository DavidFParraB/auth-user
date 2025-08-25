package co.com.bancolombia.usecase.usuario;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
@RequiredArgsConstructor
public class UsuarioUseCase {

    private final UsuarioRepository usuarioRepository;

    public Mono<Void> saveUsuario(Usuario usuario){
        return usuarioRepository.guardarUsuario(usuario).then();
    }

    public Flux<List<Usuario>> getAllUsuarios() {
        return usuarioRepository.getAllUsuarios();
    }

    public Mono<Usuario> getUsuarioByEmail(String email) {
        return usuarioRepository.getUsuarioByEmail(email);
    }

}
