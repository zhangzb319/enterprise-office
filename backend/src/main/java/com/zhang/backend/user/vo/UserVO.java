package com.zhang.backend.user.vo;

import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserVO {

    private Long deptId;

    private String detpName;

    private String employeeNo;

    private String username;

    private String realName;

    private String avatar;

    private String nickname;

    private String email;

    private String phone;

    private String jobTitle;

    private String status;

    private OffsetDateTime createdAt;

    private OffsetDateTime updatedAt;
}
