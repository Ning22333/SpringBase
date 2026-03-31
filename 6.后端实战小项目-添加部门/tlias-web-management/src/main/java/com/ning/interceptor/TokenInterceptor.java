package com.ning.interceptor;

import com.ning.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
//令牌校验拦截器
@Component
@Slf4j
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //1.获取请求路径
        String requestURI = request.getRequestURI();
        //2.判断请求路径是否是login，如果是就放行
//        if (requestURI.contains("/login")) {
//            log.info("登录请求，放行");
//            return true;
//        }
        //3.请求路径不是login就获取Token
        String token = request.getHeader("token");
        System.out.println(token);
        //4.判断Token是否存在，如果不存在，说明用户没有登录，返回错误信息(响应401状态码)
        if (token == null || token.isEmpty()) {
            log.info("令牌为空，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        //5.如果Token存在，校验令牌，如果校验失败->返回错误信息(响应401状态码)
        try{
            JwtUtils.ParseToken(token);
        }catch (Exception e) {
            log.info("r令牌非法，响应401");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }
        //6.校验通过，放行
        log.info("令牌合法，放行");
        return true;
    }
}
