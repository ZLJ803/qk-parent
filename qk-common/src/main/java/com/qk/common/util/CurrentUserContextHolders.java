package com.qk.common.util;

/**
 * @author ZLJ
 * @date 2025/10/14 20:47
 * @Description
 */
public class CurrentUserContextHolders {
    private static final ThreadLocal<Integer> USER_CONTEXT = new ThreadLocal<>();

    private CurrentUserContextHolders() {
    }

    // 存
    public static void set(Integer userId) {
        USER_CONTEXT.set(userId);
    }

    // 取
    public static Integer get() {
        return USER_CONTEXT.get();
    }

    // 移除
    public static void remove() {
        USER_CONTEXT.remove();
    }
}
