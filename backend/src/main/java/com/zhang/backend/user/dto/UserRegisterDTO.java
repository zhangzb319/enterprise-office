package com.zhang.backend.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRegisterDTO {

    @NotBlank(message = "用户名不能为空")
    @Size(min = 3, max = 64, message = "用户名长度需在 3 到 64 之间")
    @Pattern(regexp = "^[a-zA-Z_0-9]+$", message = "用户名只能包含字母数字和下划线")
    private String username;

    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度需在 6 到 20 之间")
    private String password;

    @Size(min = 2, max = 64, message = "真实姓名长度需在 2 到 64 之间")
    private String realName;

    @Email(message = "邮箱格式不正确")
    @Size(min = 5, max = 254, message = "邮箱长度需在 5 到 254 之间")
    private String email;
}
