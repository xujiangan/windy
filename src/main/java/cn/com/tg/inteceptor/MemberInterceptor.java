package cn.com.tg.inteceptor;

import java.lang.reflect.Method;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import cn.com.tg.annotation.Auth;
import cn.com.tg.constant.CodeConstant;
import cn.com.tg.exception.ApplicationException;
import cn.com.tg.utils.TokenUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.http.HttpStatus;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

/**
 * @author xujiangan
 * @title: Auth
 * @description: TODO 后面会用Shiro来处理权限，目前使用此处做token权限校验
 * @date 2020-06-07 11:01:10
 */
@Slf4j
public class MemberInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        log.info("[START    =====>]" + request.getRequestURI());
        try {
            // token验证
            this.userLoginValidate(request, response, handler);
            return true;
        } catch (ApplicationException e) {
            log.error(e.toString());
            throw new ApplicationException(e.errCode, e.getMessage());
        }
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {
        log.info("[END    =====>]" + request.getRequestURI());
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {
    }

    /**
     * 是否登录校验
     *
     * @param request
     * @throws ApplicationException
     */
    private boolean userLoginValidate(HttpServletRequest request, HttpServletResponse response, Object handler) throws ApplicationException {
        // 获取接口TOKEN值
        String accessToken = request.getHeader("token");
        // 0 前端 1 后台
        String type = request.getHeader("type");
        // scyhb
        String businessType = request.getHeader("businessType");

        Auth verifyAuth = null;

        // 获取接口权限
        if (handler.getClass().isAssignableFrom(HandlerMethod.class)) {
            HandlerMethod handlerMethod = (HandlerMethod) handler;
            Method method = handlerMethod.getMethod();
            verifyAuth = method.getAnnotation(Auth.class);
        }

        if (StringUtils.isEmpty(accessToken)) {
            throw new ApplicationException(402, CodeConstant.API_TOKEN_NOT_FOUND_STR);
        }

        boolean verifyToken = TokenUtils.verify(accessToken);
        if (!verifyToken) {
            throw new ApplicationException(401, CodeConstant.API_TOKEN_ERROR_STR);
        }

        if (StringUtils.isEmpty(businessType) || !businessType.equalsIgnoreCase("scyhb")) {
            throw new ApplicationException(500, CodeConstant.API_BUSINESSTYPE_NOT_FOUND_STR);
        }

        if (type == null) {
            throw new ApplicationException(500, CodeConstant.API_TYPE_NOT_FOUND_STR);
        }

        if (!type.equals("0") && !type.equals("1")) {
            throw new ApplicationException(500, CodeConstant.API_TYPE_ERROR_STR);
        }

        //设置跨域
//        response.setHeader("Access-Control-Allow-Origin", "*");
//        response.setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE");
//        response.setHeader("Access-Control-Allow-Credentials", "true");
//        response.setHeader("Access-Control-Max-Age", "3600");
//        response.setHeader("Access-Control-Allow-Headers", "Origin, X-Requested-With, Content-Type, Accept");

        // 设置全局session,目前只存储token信息
        HttpSession session = request.getSession();
        session.setAttribute("token", accessToken);

        // 国际化设置
        String resLanguage = request.getLocale().getLanguage();
        Locale locale = new Locale(resLanguage);
        request.getSession().setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, locale);

        return true;

//        // 验证接口权限
//        if (verifyAuth != null) {
//            // false true
//            // 只允许后端调用
//           /* if (verifyAuth.allowOtherSys() && !verifyAuth.allowWxApplet()) {
//                throw new ApplicationException(CodeConstant.ERROR_NO_PERMISSION_STR);
//            }
//            if (!verifyAuth.allowOtherSys() && verifyAuth.allowWxApplet()) {
//                throw new ApplicationException(CodeConstant.ERROR_NO_PERMISSION_STR);
//            }*/
//
//            // 设置跨域
//            response.setHeader("Access-Control-Allow-Origin", "*");
//            response.setHeader("Access-Control-Allow-Credentials", "true");
//            response.setHeader("Access-Control-Max-Age", "3600");
//            response.setHeader("Access-Control-Allow-Headers", "Origin, X-Requested-With, Content-Type, Accept");
//
//            // 二期权限用Shiro
//
//            // 设置全局session,目前只存储token信息
//            HttpSession session = request.getSession();
//            session.setAttribute("accessToken", accessToken);
//
//            // 国际化设置
//            String resLanguage = request.getLocale().getLanguage();
//            Locale locale = new Locale(resLanguage);
//            request.getSession().setAttribute(SessionLocaleResolver.LOCALE_SESSION_ATTRIBUTE_NAME, locale);
//
//            return true;
//        } else {
//            log.warn("接口访问权限没有定义，请检查接口");
//            return false;
//        }
    }
}
