package com.qk.management.web.filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

/**
 * @author ZLJ
 * @date 2025/10/11 10:32
 * @Description
 */
//@WebFilter("/*")
public class MyFilter implements Filter {
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        System.out.println("---------过滤器执行了吗-----------");
        chain.doFilter(request,response);
    }
}
