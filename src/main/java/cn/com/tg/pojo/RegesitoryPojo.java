package cn.com.tg.pojo;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import cn.com.tg.base.BaseRequest;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import org.elasticsearch.common.inject.internal.InternalFactory;

/**
 * 注册请求对象
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class RegesitoryPojo extends BaseRequest {

    /**
     * 法人名称
     */
    @NotNull(message = "{v.notnull}", groups = {RegesitoryPojo.Regesitory.class})
    @NotEmpty(message = "{v.notempty}", groups = {RegesitoryPojo.Regesitory.class})
    private String userName;

    /**
     * 短信验证码
     */
    @NotNull(message = "{v.notnull}", groups = {RegesitoryPojo.forgetPassword.class})
    @NotEmpty(message = "{v.notempty}", groups = {RegesitoryPojo.forgetPassword.class})
    private String smsCode;

    /**
     * 场景 1 注册 2 登录 3 修改密码 暂时不用
     * */
    private Integer sendType;

    /**
     * 密码 默认123456
     */
    @NotNull(message = "{v.notnull}", groups = {RegesitoryPojo.Regesitory.class,RegesitoryPojo.forgetPassword.class})
    @NotEmpty(message = "{v.notempty}", groups = {RegesitoryPojo.Regesitory.class,RegesitoryPojo.forgetPassword.class})
    private String password = "123456";

    /**
     * 企业名称
     */
    @NotNull(message = "{v.notnull}", groups = {RegesitoryPojo.Regesitory.class})
    @NotEmpty(message = "{v.notempty}", groups = {RegesitoryPojo.Regesitory.class})
    private String ename;

    /**
     * 手机号
     */
    @NotNull(message = "{v.notnull}", groups = {RegesitoryPojo.Regesitory.class,RegesitoryPojo.forgetPassword.class})
    @NotEmpty(message = "{v.notempty}", groups = {RegesitoryPojo.Regesitory.class,RegesitoryPojo.forgetPassword.class})
    private String enterprisePhone;


    /**
     * 企业机构代码
     */
    private String codeNum;

    /**
     * 地址
     */
//    @NotNull(message = "{v.notnull}", groups = {RegesitoryPojo.Regesitory.class})
//    @NotEmpty(message = "{v.notempty}", groups = {RegesitoryPojo.Regesitory.class})
    private String address;

    /**
     * 注册
     */
    public interface Regesitory {
    }

    /**
     * 忘记密码
     * */
    public interface  forgetPassword{

    }
}
