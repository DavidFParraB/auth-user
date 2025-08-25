package co.com.bancolombia.api.mapper;
import java.util.List;

import org.mapstruct.Mapper;

import co.com.bancolombia.api.dto.UusarioDTO;
import co.com.bancolombia.model.usuario.Usuario;

@Mapper(componentModel = "spring")
public interface UserDTOMapper {

    UusarioDTO toResponse(Usuario usuario);

    List<UusarioDTO> toResponseList (List<Usuario> usuarios);

    Usuario toModel(UusarioDTO createUusarioDTO);

}
