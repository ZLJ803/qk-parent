package com.qk.dto.clue;

import com.qk.dto.page.PageDTO;
import com.qk.entity.Clue;
import lombok.*;

/**
 * @author ZLJ
 * @date 2025/10/14 8:56
 * @Description
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class ClueListDTO extends PageDTO {
    private Integer clueId;
    private String phone;
    private Integer status;
    private Integer channel;
    private String assignName;
}
