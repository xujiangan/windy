package cn.com.tg.controller;

import cn.com.tg.base.ResponseResult;
import cn.com.tg.controller.base.ApiCloudController;
import cn.com.tg.pojo.RegesitoryPojo;
import cn.com.tg.pojo.SmsPojo;
import cn.com.tg.pojo.UserPojo;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 用户控制器
 *

 */
@RestController
@RequestMapping(value = "/api/v1/test")
public class TestController extends ApiCloudController {



    /**
     * （POST-API）发送短信
     *
     * @return 返回JSON
     */
    @RequestMapping(value = "/sendSms", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> sendSms() {

        // 调用服务
        Map<String, Object> resultData = testService.sendSms();

        // 返回结果
        return new ResponseResult<>(resultData);
    }
}
