package cn.com.tg.exception;

/**
 * 全局异常处理类
 *

 */
public class ApplicationException extends RuntimeException {
    /**
     * 错误码
     */
    public Integer errCode;

    /**
     * 构造函数
     *
     * @param errCode 错误码
     * @param message 错误描述
     */
    public ApplicationException(Integer errCode, String message) {
        super(message);
        this.errCode = errCode;
    }

    /**
     * 获取系统异常错误码
     */
    public Integer getErrCode() {
        return errCode;
    }

    /**
     * 设置系统异常错误码
     */
    public void setErrCode(Integer errCode) {
        this.errCode = errCode;
    }
}
