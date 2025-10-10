package com.qk.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ZLJ
 * @date 2025/10/10 14:59
 * @Description
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@SuppressWarnings("all")
public class UserLoginDTO {
    private String username;
    private String password;
}
