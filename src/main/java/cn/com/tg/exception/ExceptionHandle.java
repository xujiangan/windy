package cn.com.tg.exception;

import cn.com.tg.base.ResponseResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 异常处理器
 *

 */
@ControllerAdvice
public class ExceptionHandle {

    /**
     * logback 日志
     */
    private static final Logger logger = LoggerFactory.getLogger(ExceptionHandle.class);

    /**
     * 异常结果处理
     */
    @ExceptionHandler(Exception.class)
    @ResponseBody
    public ResponseResult handle(Exception e) {
        if (e instanceof ApplicationException) {
            ApplicationException applicationException = (ApplicationException) e;
            return new ResponseResult(applicationException.getErrCode(), applicationException.getMessage());
        } else {
            logger.error("系统异常 -原因:", e);
            return new ResponseResult(-1, "未知异常");
        }
    }
}
