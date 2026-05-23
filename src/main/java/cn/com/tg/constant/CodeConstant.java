package cn.com.tg.constant;

import javax.print.DocFlavor;

/**
 * 系统级常量
 *

 */
public interface CodeConstant {


    //############################################################################
    //###########################   共通部分        ##############################
    // 正常返回
    public final static String OK_STR = "正常返回";
    // 部分正常
    // OPENID不存在
    public final static String API_OPNEID_NOT_FOUND_STR = "OPENID不存在";
    // 原始密码输入不正确
    public final static String WARN_UPDATE_SYS_ADMIN_PASSWORD_ERROR_STR = "账户或密码不正确";
    // 新密码与确认密码不一致
    public final static String WARN_SYS_ADMIN_INPUT_PASSWORD_ERROR_STR = "新密码与确认密码不一致";
    // SESSION_KEY不存在
    public final static String API_SESSIONKEY_NOT_FOUND_STR = "SESSION_KEY不存在";
    // 解密失败
    public final static String API_ENCRYPTION_FAIL_STR = "解密失败";

    //############################################################################
    //###########################   文件部分        ##############################
    // 文件夹创建异常
    public final static String ERROR_FILE_CREATE_STR = "文件夹创建异常";
    // 文件读取异常
    public final static String ERROR_FILE_READ_STR = "文件读取异常";
    // 文件内容为空
    public final static String ERROR_FILE_GET_SIZE_ZERO_STR = "文件内容为空";
    // 解密失败
    public final static int API_ENCRYPTION_FAIL = (-96969);

    /**
     * 新建投诉状态
     * */
    public final static int COMPLAINT_STATUS_NEW = 0;

    // BUSINESSTYPE
    public final static String API_BUSINESSTYPE_NOT_FOUND_STR = "渠道来源错误";

    // BUSINESSTYPE
    public final static String API_TYPE_NOT_FOUND_STR = "系统来源不能为空";

    // BUSINESSTYPE
    public final static String API_TYPE_ERROR_STR = "系统来源错误";

    public final static String API_TOKEN_NOT_FOUND_STR = "未找到token,请重新登录";

    public final static String API_TOKEN_ERROR_STR = "token不合法";
}
