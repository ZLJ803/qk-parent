package com.qk.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * @author ZLJ
 * @date 2025/10/8 9:18
 * @Description
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Role {
    private Integer id;
    private String name;
    private String label;
    private String remark;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
