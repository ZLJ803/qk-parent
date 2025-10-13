package com.qk.dto.clue;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ZLJ
 * @date 2025/10/13 18:29
 * @Description
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClueDTO {
    private String phone;
    private Integer channel;
    private Integer gender;
    private Integer activityId;
    private String name;
    private Integer age;
    private String wechat;
    private String qq;

}
