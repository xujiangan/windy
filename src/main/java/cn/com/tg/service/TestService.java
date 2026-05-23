package cn.com.tg.service;

import cn.com.tg.pojo.RegesitoryPojo;
import cn.com.tg.pojo.SmsPojo;
import cn.com.tg.pojo.UserPojo;
import cn.com.tg.utils.SmsUtil;
import org.springframework.core.task.TaskExecutor;

import javax.annotation.Resource;
import java.util.Map;

/**
 * 用户业务逻辑层接口
 */
public interface TestService {

    /**
     * 手机短信发送

     * @return
     */
    Map<String, Object> sendSms();
}
