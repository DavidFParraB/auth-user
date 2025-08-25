package co.com.bancolombia.api;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.usecase.usuario.UsuarioUseCase;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    public RouterFunction<ServerResponse> routerFunction(UsuarioUseCase usuarioUseCase) {
        return route(GET("/api/usecase/path"),
                req -> ServerResponse.ok().body(usuarioUseCase.getAllUsuarios(), Usuario.class))
                .andRoute(POST("/api/usecase/path"),
                        req -> req.bodyToMono(Usuario.class)
                                .flatMap(usuario -> usuarioUseCase.saveUsuario(usuario)
                                        .then(ServerResponse.status(HttpStatus.OK).build()))
                                .onErrorResume(e -> ServerResponse.status(HttpStatus.INTERNAL_SERVER_ERROR).build()));
    }
    
}