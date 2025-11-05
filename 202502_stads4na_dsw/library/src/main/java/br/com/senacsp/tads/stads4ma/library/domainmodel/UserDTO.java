package br.com.senacsp.tads.stads4ma.library.domainmodel;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Builder
public class UserDTO {

   private @Setter @Getter UUID id;

   @NotBlank(message="Nome é obrigatorio")
    @Size(max=30, message = "O email deve ter no maximo 100 caracter")
    @Email(message = "O email deve ser valido")
    private @Setter @Getter String email;

    @NotBlank(message="Nome é Password é obrigatorio")
    @Size(min=6,max=12, message = "O Password deve ter no maximo 12 caracter")
    private @Setter @Getter String password;

    public static UserDTO fromEntity(User user){
        if (user == null) return null;
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }

    public static User fromDTO(UserDTO user){
        return UserDTO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .password(user.getPassword())
                .build();
    }

}
