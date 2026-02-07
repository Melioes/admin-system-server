
package com.example.demo.config;

import com.example.demo.utils.JwtUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.example.demo.utils.ThreadLocalUtil;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Map;

@Component
public class JwtInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 1. 放行预检请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) return true;

        // 2. 获取 AccessToken
        String token = request.getHeader("token");

        try {
            // 3. 校验 Token
            // 如果解析失败（过期、伪造），会直接抛出异常进入 catch
            Map<String, Object> claims = JwtUtils.parseToken(token);

            // 4. 存入 ThreadLocal 供后续 Service 使用
            ThreadLocalUtil.set(claims);

            return true;
        } catch (Exception e) {
            // 5. 💡 核心：只要 Token 出错，直接给 401
            // 前端拦截器捕捉到 401 后，会拿着 RefreshToken 来找我们要新票
            response.setStatus(401);
            return false;
        }
    }
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
        // 3. 💡 必须清理！防止内存泄漏
        // 请求处理完毕后，释放当前线程绑定的资源
        ThreadLocalUtil.remove();
    }
}