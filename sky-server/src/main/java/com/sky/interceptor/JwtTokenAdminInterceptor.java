package com.sky.interceptor;

import com.sky.constant.JwtClaimsConstant;
import com.sky.properties.JwtProperties;
import com.sky.util.JwtUtil;
import io.jsonwebtoken.Claims;
import lombok.NonNull;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 管理端JWT令牌校验拦截器
 * <p>
 * 作用: 在访问admin接口前校验请求头中的JWT, 校验失败返回401未授权
 */
@Slf4j
@Component
public class JwtTokenAdminInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtProperties jwtProperties;

    /**
     * 前置拦截方法, 在控制器方法执行之前执行
     *
     * @param request  请求对象
     * @param response 响应对象
     * @param handler  处理器对象
     * @return true 放行, false 拦截
     * @throws Exception 抛出的异常
     */
    @Override
    public boolean preHandle(@NonNull HttpServletRequest request, @NonNull HttpServletResponse response, @NonNull Object handler) throws Exception {
        // 判断拦截的是否是控制器中的方法 (排除静态资源等其他请求)
        if (!(handler instanceof HandlerMethod)) {
            return true;
        }

        // 从请求头中获取令牌
        String token = request.getHeader(jwtProperties.getHeader());
        try {
            // 使用密钥解析JWT, 获取载荷信息
            Claims claims = JwtUtil.parse(jwtProperties.getSecret(), token);
            // 从载荷中取出员工id
            Long empId = Long.valueOf(claims.get(JwtClaimsConstant.EMP_ID).toString());
            log.info("[JwtTokenAdminInterceptor] current employee id: {}", empId);
            return true; // 验证成功, 放行
        } catch (Exception e) {
            // token不存在, 过期, 解析失败等异常, 返回401未授权状态码
            response.setStatus(HttpStatus.SC_UNAUTHORIZED);
            return false;
        }
    }
}
