package com.zhang.backend.user.vo;

import lombok.*;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserVO {

    private Long id;

    private List<String> roles;

    private Long deptId;

    private String deptName;

    private String employeeNo;

    private String username;

    private String realName;

    private String avatar;

    private String nickname;

    private String email;

    private String phoneNo;

    private String jobTitle;

    private String status;

    private OffsetDateTime createdAt;

    private OffsetDateTime updatedAt;
}
