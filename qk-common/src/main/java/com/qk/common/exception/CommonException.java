package com.qk.common.exception;

import com.qk.common.enums.Code;

/**
 * @author ZLJ
 * @date 2025/10/10 10:56
 * @Description
 */
@SuppressWarnings("all")
public class CommonException extends BaseException {
    public CommonException(Code code) {
        super(code.getMsg());
    }

    public static void throwCommonException(Code code) {
        throw new CommonException(code);
    }
}
