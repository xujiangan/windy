package cn.com.tg.constant;

/**
 * 接口级常量
 *

 */
public class ApiCloudConstant implements CodeConstant{

    //############################################################################
    //###########################   共通异常部分    ##############################

    // 参数异常
    public final static int ERROR_PARAM = (-10001);
    // OPENID不存在
    public final static int API_OPNEID_NOT_FOUND = (-10002);
    // 原始密码输入不正确
    public final static int WARN_UPDATE_SYS_ADMIN_PASSWORD_ERROR = (-10003);
    // 新密码与确认密码不一致
    public final static int WARN_SYS_ADMIN_INPUT_PASSWORD_ERROR = (-10004);
    // SESSION_KEY不存在
    public final static int API_SESSIONKEY_NOT_FOUND = (-10006);
    // 文件夹创建异常
    public final static int ERROR_FILE_CREATE = (-13001);
    // 文件读取异常
    public final static int ERROR_FILE_READ = (-13009);
    // 文件内容为空
    public final static int ERROR_FILE_GET_SIZE_ZERO = (-13010);
}