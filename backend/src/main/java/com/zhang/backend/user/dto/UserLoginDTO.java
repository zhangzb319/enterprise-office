package com.zhang.backend.user.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserLoginDTO {

    @NotBlank
    @Size(min = 3, max = 64, message = "用户名长度需在 3 到 64 之间")
    private String username;

    @NotBlank
    @Size(min = 6, max = 8, message = "密码长度需在 6 到 20 之间")
    private String password;
}
