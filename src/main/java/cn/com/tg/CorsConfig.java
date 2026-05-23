//package cn.com.tg;
//
//import org.springframework.boot.SpringBootConfiguration;
//import org.springframework.web.servlet.config.annotation.CorsRegistry;
//import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
//
///**
// * springboot 跨域
// *
// * @ProjectName: []
// * @Package: [.]
// * @ClassName: []
// * @Description: [一句话描述该类的功能]
// * @Author: []
// * @CreateDate: [ ]
// * @UpdateUser: []
// * @UpdateDate: [ ]
// * @UpdateRemark: [说明本次修改内容]
// * @Version: [v1.0]  *
// */
//@SpringBootConfiguration
//public class CorsConfig implements WebMvcConfigurer {
//    @Override
//    public void addCorsMappings(CorsRegistry registry) {
//        //添加映射路径
//        registry.addMapping("/**")
//                //是否发送Cookie
//                .allowCredentials(true)
//                //设置放行哪些原始域   SpringBoot2.4.4下低版本使用.allowedOrigins("*")
//                .allowedOrigins("*")
//                //放行哪些请求方式
//                //.allowedMethods(new String[]{"GET", "POST", "PUT", "DELETE", "OPTIONS"})
//                .allowedMethods("*") //或者放行全部
//                //放行哪些原始请求头部信息
//                .allowedHeaders("*")
//                //暴露哪些原始请求头部信息
//                .exposedHeaders("*");
//    }
//}
