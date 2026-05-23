package cn.com.tg.controller.base;

import java.util.List;

import cn.com.tg.constant.ApiCloudConstant;
import cn.com.tg.exception.ApplicationException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;

/**
 * Controller基础父类
 *
 * @author xuja
 */
public class BaseController {


    /**
     * 参数检查共通
     *
     * @param result
     */
    protected void checkBindingResult(BindingResult result) {
        if (result.hasErrors()) {
            List<ObjectError> errorList = result.getAllErrors();
            ObjectError error = errorList.get(0);
            String field = ((FieldError) error).getField();
            throw new ApplicationException(ApiCloudConstant.ERROR_PARAM
                    , String.format(error.getDefaultMessage(), field));
        }
    }

    /**
     * 分页条件检查
     */
    public void pageCheck(Integer page, Integer count) {
        if (page != null && page < 1) {
            throw new ApplicationException(-10001, "page不能小于1");
        }
        if (count != null && count < 0) {
            throw new ApplicationException(-10001, "count不能小于0");
        }
    }
}
