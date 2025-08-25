package co.com.bancolombia.model.usuario.gateways;

import java.util.List;

import co.com.bancolombia.model.usuario.Usuario;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface UsuarioRepository {
    Mono<Void> guardarUsuario(Usuario usuario);

    Mono<Usuario> getUsuarioByEmail(String email);

    Flux<List<Usuario>> getAllUsuarios();
}
