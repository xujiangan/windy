package cn.com.tg.service;

import java.io.UnsupportedEncodingException;
import java.util.Map;

import cn.com.tg.pojo.RegesitoryPojo;
import cn.com.tg.pojo.SmsPojo;
import cn.com.tg.pojo.UserPojo;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户业务逻辑层接口
 */
public interface UserService {

    /**
     * 后台登录
     *
     * @param pojo
     * @return
     */
    Map<String, Object> login(UserPojo pojo);

    /**
     * 查询用户列表
     */
    Map<String, Object> getUserList(UserPojo pojo);

    /**
     * 新增用户
     */
    Map<String, Object> addUser(UserPojo pojo);

    /**
     * 编辑用户
     */
    Map<String, Object> editUser(UserPojo pojo);

    /**
     * 企业注册
     */
    Map<String, Object> regesitory(RegesitoryPojo pojo);

    /**
     * 删除用户
     */
    Map<String, Object> deleteByUserId(Integer userId);

    /**
     * 手机短信发送
     *
     * @param pojo
     * @return
     */
    Map<String, Object> sendSms(SmsPojo pojo);


    /**
     * 忘记密码
     * 1. 验证是否注册
     * 2. 验证是否企业用户
     * 3. 发短信验证吗
     * 4. 重置密码
     */
    Map<String, Object> forgetPassword(RegesitoryPojo regesitoryPojo);

    /**
    * 跳转登录
     *
     * 1. 解密，获得手机号和日期参数；
     * 2. 比对日期是否一致；
     * 3. 与当前时间比不能超过五分钟；
     * 4. 拿到手机号到我们数据库里判断用户是否存在；
     * 5. 存在的用户判断是否登录过（session中是否有token, token是否过期）
    * */
    Map<String,Object> transferLoginPage(String decryptedText,String currDate);

    /**
     * 跳转登录post
     * 1. 解密，获得手机号和日期参数；
     * 2. 比对日期是否一致；
     * 3. 与当前时间比不能超过五分钟；
     * 4. 拿到手机号到我们数据库里判断用户是否存在；
     * 5. 存在的用户判断是否登录过（session中是否有token, token是否过期）
     * */
    Map<String,Object> transferLoginPagePost(UserPojo pojo);
}
