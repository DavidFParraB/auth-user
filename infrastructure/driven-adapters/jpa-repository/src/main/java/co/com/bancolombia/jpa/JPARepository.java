package co.com.bancolombia.jpa;

import java.math.BigInteger;

import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.QueryByExampleExecutor;

import co.com.bancolombia.jpa.entity.UsuarioEntity;
public interface JPARepository extends CrudRepository<UsuarioEntity, BigInteger>, QueryByExampleExecutor<UsuarioEntity> {

    UsuarioEntity findByEmail(String email);

}
