package com.infnet.dtos;

import com.infnet.model.Endereco;

public record EnderecoRequestDTO(
        String rua,
        String numero,
        String bairro,
        String cidade,
        String estado,
        String cep
) {
    public static Endereco toDomain(EnderecoRequestDTO dto){
        return new Endereco(
                dto.rua,
                dto.numero,
                dto.bairro,
                dto.cidade,
                dto.estado,
                dto.cep
        );
    }
}
