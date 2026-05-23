package cn.com.tg.pojo;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import cn.com.tg.base.BaseRequest;
import cn.hutool.core.date.DateTime;
import lombok.Data;

/**
 * 用户关联Pojo
 */
@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class UserPojo extends BaseRequest {

    /**
     * 用户id 主键
     */
    @NotNull(message = "{v.notnull}", groups = {GetUserDetail.class, DeleteUser.class})
    private Integer userId;

    /**
     * 账户名
     */
    private String userName;

    /**
     * 用户名
     */
//    @NotNull(message = "{v.notnull}", groups = {Login.class,AddUser.class})
//    @NotEmpty(message = "{v.notempty}", groups = {Login.class,AddUser.class})
    private String accountName;

    /**
     * 用户类型 1 部门 2 企业
     * */
    @NotNull(message = "{v.notnull}", groups = {Login.class, AddUser.class})
    private Integer userType;

    /**
     * 密码
     */
    private String password;

    /**
     * 手机号
     * */
    private String phone;

    /**
     * 企业名称
     * */
    private String ename;

    /**
     * 验证码
     * */
    private String smsCode;

    /**
     * 场景 1 注册 2登录
     * */
    private Integer sendType;

//    /**
//     * 账户类型 1 普通 2 超级管理员 3 系统管理员
//     */
//    @NotNull(message = "{v.notnull}", groups = {GetUserDetail.class})
//    private Integer type;

    /**
     * 账户所属id
     */
    private Integer userRelId;

    /**
     * 部门id
     */
    private Integer departmentId;

    /**
     * 企业id
     */
    private Integer enterpriseId;

    /**
     * 待解密字符串
     * */
    private String decryptedText;

//    /**
//     * 解密接口请求时间
//     */
//    private DateTime lastTime;

    /**
     * 解密接口当前时间
     */
    private String currDate;

    /**
     * 登录
     */
    public interface Login {
    }

    /**
     * 获取账户列表
     */
    public interface GetUserList {
    }

    public interface GetUserDetail {
    }

    /**
     * 注册
     */
    public interface Regeist {
    }

    /**
     * 添加用户
     */
    public interface AddUser {
    }

    /**
     * 更新用户  暂无使用
     */
    public interface UpdateUser {
    }

    /**
     * 删除用户
     */
    public interface DeleteUser {
    }
}
