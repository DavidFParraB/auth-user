package co.com.bancolombia.api.dto;

import lombok.Data;

@Data
public class UusarioDTO {
    private String nombres;
    private String apellidos;
    private String fechaNacimiento;
    private String direccion;
    private String telefono;
    private String email;
    private Float salarioBase;
}
