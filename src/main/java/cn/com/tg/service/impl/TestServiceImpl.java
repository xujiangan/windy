package cn.com.tg.service.impl;

import cn.com.tg.constant.ApiCloudConstant;
import cn.com.tg.constant.CodeConstant;
import cn.com.tg.entity.DepartmentEntity;
import cn.com.tg.entity.EnterpriseEntity;
import cn.com.tg.entity.SmsEntity;
import cn.com.tg.entity.UserEntity;
import cn.com.tg.exception.ApplicationException;
import cn.com.tg.pojo.RegesitoryPojo;
import cn.com.tg.pojo.SmsPojo;
import cn.com.tg.pojo.UserPojo;
import cn.com.tg.service.TestService;
import cn.com.tg.service.UserService;
import cn.com.tg.utils.SmsUtil;
import cn.com.tg.utils.TokenUtils;
import cn.hutool.core.date.DateTime;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.task.TaskExecutor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.*;

/**
 * 用户业务逻辑实现类
 */
@Slf4j
@Service("testService")
public class TestServiceImpl extends ApiCloudServiceImpl implements TestService {
    @Resource
    private TaskExecutor taskExecutor;
    /**
     * 手机短信发送
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> sendSms() {
        Map<String, Object> resultData = new HashMap<>(16);
        resultData.put("code", (200));
        resultData.put("msg", "发送短信成功!");

        // 将发送邮件交给线程池去执行
        taskExecutor.execute(() -> {
            try {
                SmsUtil.sendCode("18260031044","123456");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        return resultData;
    }
}
