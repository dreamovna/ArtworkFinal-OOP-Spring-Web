package com.example.Artwork.config;

import com.example.Artwork.model.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;

public class AuthInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                             Object handler) throws Exception {
        User user = (User) request.getSession().getAttribute("user");
        if (user == null) {
            response.sendRedirect("/login");
            return false;
        }
        if (request.getRequestURI().startsWith("/ui") && !"ADMIN".equals(user.getRole())) {
            response.sendRedirect("/shop");
            return false;
        }
        return true;
    }
}