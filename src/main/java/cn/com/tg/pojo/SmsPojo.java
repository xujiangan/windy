package cn.com.tg.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.BaseRequest;
import lombok.Data;

/**
 * 短信发送pojo
 *
 * @ProjectName: []
 * @Package: [.]
 * @ClassName: []
 * @Description: [一句话描述该类的功能]
 * @Author: []
 * @CreateDate: [ ]
 * @UpdateUser: []
 * @UpdateDate: [ ]
 * @UpdateRemark: [说明本次修改内容]
 * @Version: [v1.0]  *
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class SmsPojo extends BaseRequest {

    /**
     * 账户id
     * */
    private int userId;

    /**
     * 手机号
     * */
    private String phone;

    /**
     * 短信验证码
     * */
    private String smsCode;

    /**
     * 发送场景 1 注册 2 登录  3 忘记密码
     * */
    private int sendType;
}
