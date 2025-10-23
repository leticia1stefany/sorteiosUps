package com.sorteasy.sorteasy.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.sorteasy.sorteasy.entity.Sorteio;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ParticipanteDTO {

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message = "O nome do participante não pode ser vazio")
    @Size(max = 150, message = "O nome do participante não pode ter mais de 150 caracteres")
    private String nome;

    @NotBlank(message = "O email do participante não pode ser vazio")
    @Size(max = 150, message = "O email do participante não pode ter mais de 150 caracteres")
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private Sorteio sorteio;

}
