package com.gs.gs_project.dto;

import com.gs.gs_project.enums.Role;
import lombok.Data;

@Data
public class UsuarioDTO {
    private String nome;
    private String email;
    private String senha;
    private Role perfil;
}


