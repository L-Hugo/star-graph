package cn.itcast.star.graph.core.interceptor;

import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import cn.itcast.star.graph.core.dto.common.Result;
import cn.itcast.star.graph.core.dto.common.ResultCode;
import cn.itcast.star.graph.core.utils.JWTUtils;
import cn.itcast.star.graph.core.utils.UserUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

/**
 * JWT token 校验过滤器
 *
 * @author miukoo
 * @since 2024-08-12 09:59:06
 */
@Component
public class UserInterceptor implements HandlerInterceptor {

    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        try {
            // 需要授权
            String token = request.getHeader(HttpHeaders.AUTHORIZATION);
            System.out.println("========111=========>:"+token);
            boolean authed = false;
            if (StrUtil.isNotBlank(token)) {
                // 校验 Token 是否有效
                if (JWTUtils.verify(token)) {
                    UserUtils.setUser(JWTUtils.getUser(token));
                    authed = true;
                }
            }
            // Token 无效，直接返回响应
            if(!authed) {
                writeErrMsg(response);
                return false;
            }
        } catch (Exception e) {
            writeErrMsg(response);
            return false;
        }
        return true;
    }

    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable Exception ex) throws Exception {
        UserUtils.removeUser();
    }

    public static void writeErrMsg(HttpServletResponse response) {
        response.setStatus(HttpStatus.UNAUTHORIZED.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());

        try (PrintWriter writer = response.getWriter()) {
            String jsonResponse = JSONUtil.toJsonStr(Result.failed(ResultCode.ACCESS_UNAUTHORIZED));
            writer.print(jsonResponse);
            writer.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
