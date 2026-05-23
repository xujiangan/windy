package cn.com.tg.annotation;


import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Auth验证注解
 *
 * @author xuja
 */
//注解会在class字节码文件中存在，在运行时可以通过反射获取到
@Retention(RetentionPolicy.RUNTIME)
//定义注解的作用目标**作用范围字段、枚举的常量/方法
@Target({ElementType.FIELD, ElementType.METHOD})
//说明该注解将被包含在javadoc中
@Documented
public @interface Auth {

    /**
     * 是否需要Token验证：默认：需要true
     */
    boolean needToken() default true;
    /**
     * 是否允许第三方平台接入：默认：不需要false
     */
    boolean allowOtherSys() default false;


    /**
     * 允许小程序调用
     */
    boolean allowWxApplet() default false;
}
