package cn.com.tg.configuration;

import cn.com.tg.inteceptor.MemberInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurationSupport;


/**
 * @author xuja
 * @title: Auth
 * @date 2019/6/1420:18
 */
@Configuration
public class InterceptConfig extends WebMvcConfigurationSupport {


    /**
     * 添加拦截器
     *
     * @param registry
     */

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(getMemberInterceptor()).addPathPatterns("/**")
        .excludePathPatterns("/api/v1/user/login","/api/v1/user/regesitory","/api/v1/user/sendSms","/api/v1/test/sendSms","/api/v1/file/uploadEnterpriseFile","/api/v1/file/uploadDeparmentFile","/api/v1/user/forgetPassword","/api/v1/user/transferLoginPage");
        super.addInterceptors(registry);
    }

    /**
     * 规范参数格式
     *
     * @param registry
     */

    @Override
    protected void addFormatters(FormatterRegistry registry) {
        registry.addConverter(new DateConverter());
    }

    @Bean
    public MemberInterceptor getMemberInterceptor() {
        return new MemberInterceptor();
    }

}
