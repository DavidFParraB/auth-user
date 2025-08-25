package co.com.bancolombia.jpa;

import co.com.bancolombia.jpa.entity.UsuarioEntity;
import co.com.bancolombia.jpa.helper.AdapterOperations;
import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigInteger;
import java.util.List;

import org.reactivecommons.utils.ObjectMapper;
import org.springframework.stereotype.Repository;

@Repository
public class JPARepositoryAdapter extends AdapterOperations<Usuario, UsuarioEntity, BigInteger, JPARepository> implements UsuarioRepository
{

    public JPARepositoryAdapter(JPARepository repository, ObjectMapper mapper) {
        /**
         *  Could be use mapper.mapBuilder if your domain model implement builder pattern
         *  super(repository, mapper, d -> mapper.mapBuilder(d,ObjectModel.ObjectModelBuilder.class).build());
         *  Or using mapper.map with the class of the object model
         */
        super(repository, mapper, d -> mapper.map(d, Usuario.class/* change for domain model */));
    }

    @Override
    public Flux<List<Usuario>> getAllUsuarios() {
       return Flux.just(toList( repository.findAll()));
    }

    @Override
    public Mono<Usuario> getUsuarioByEmail(String email) {
        return Mono.just(toEntity( repository.findByEmail(email)));
    }

    @Override
    public Mono<Void> guardarUsuario(Usuario usuario) {
        repository.save(toData( usuario));
        return Mono.empty();
    }
}
