package com.qk.common;

import lombok.Builder;
import lombok.Data;

import java.util.List;


/**
 * @author ZLJ
 * @date 2025/9/29 17:40
 * @Description
 */
@Data
@Builder
@SuppressWarnings("All")
public class PageResult<T> {
    private Integer total;
    private List<T> rows;
}
