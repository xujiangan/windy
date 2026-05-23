package cn.com.tg.controller;

import java.io.UnsupportedEncodingException;
import java.util.Map;

import cn.com.tg.annotation.Auth;
import cn.com.tg.base.ResponseResult;
import cn.com.tg.controller.base.ApiCloudController;
import cn.com.tg.pojo.RegesitoryPojo;
import cn.com.tg.pojo.SmsPojo;
import cn.com.tg.pojo.UserPojo;

import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 用户控制器
 *

 */
@RestController
@RequestMapping(value = "/api/v1/user")
public class UserController extends ApiCloudController {

    /**
     * 后台登录
     *
     * @param pojo
     * @param result
     * @return
     * */
    @RequestMapping(value = "/login",method = RequestMethod.POST)
    public ResponseResult<Map<String,Object>> login(@RequestBody @Validated({UserPojo.Login.class}) UserPojo pojo, BindingResult result){
        // 参数验证
        super.checkBindingResult(result);

        // 请求service
        Map<String,Object> resultMap =  userService.login(pojo);

        return new ResponseResult<>(resultMap);
    }

    /**
     * （POST-API）用户列表获取
     *
     * @param pojo   用户列表请求参数
     * @param result 参数验证结果
     * @return 返回JSON
     */
    @RequestMapping(value = "/query", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> getUserList(
            @RequestBody  UserPojo pojo, BindingResult result
    ) {
        // 参数校验
        super.checkBindingResult(result);

        // 验证分页
        this.pageCheck(pojo.getPage(), pojo.getCount());

        // 调用服务
        Map<String, Object> resultData = userService.getUserList(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）删除用户
     *
     * @param pojo   删除用户请求参数
     * @param result 参数验证结果
     * @return 返回JSON
     */
    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> deleteUser(
            @RequestBody @Validated({UserPojo.DeleteUser.class})  UserPojo pojo, BindingResult result
    ) {
        // 参数校验
        super.checkBindingResult(result);

        // 调用服务
        Map<String, Object> resultData = userService.deleteByUserId(pojo.getUserId());

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）新增用户
     *
     * @param pojo   新增用户请求参数
     * @param result 参数验证结果
     * @return 返回JSON
     */
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> addUser(
            @RequestBody @Validated({UserPojo.AddUser.class})  UserPojo pojo, BindingResult result
    ) {
        // 参数校验
        super.checkBindingResult(result);

        // 调用服务
        Map<String, Object> resultData = userService.addUser(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）编辑用户
     *
     * @param pojo   编辑用户请求参数
     * @return 返回JSON
     */
    @RequestMapping(value = "/update", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> updateUser(@RequestBody  UserPojo pojo) {
        // 参数校验
        //super.checkBindingResult(result);

        // 调用服务
        Map<String, Object> resultData = userService.editUser(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）企业注册
     *
     * @param pojo   注册请求参数
     * @param result 参数验证结果
     * @return 返回JSON
     */
    @RequestMapping(value = "/regesitory", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> regesitory(
            @RequestBody @Validated({RegesitoryPojo.Regesitory.class})  RegesitoryPojo pojo, BindingResult result
    ) {
        // 参数校验
        super.checkBindingResult(result);

        // 调用服务
        Map<String, Object> resultData = userService.regesitory(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）发送短信
     *
     * @param pojo
     * @return 返回JSON
     */
    @RequestMapping(value = "/sendSms", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> sendSms(@RequestBody SmsPojo pojo) {

        // 调用服务
        Map<String, Object> resultData = userService.sendSms(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * （POST-API）忘记密码
     *
     * @param pojo
     * @return 返回JSON
     */
    @RequestMapping(value = "/forgetPassword", method = RequestMethod.POST)
    public ResponseResult<Map<String, Object>> forgetPassword(@RequestBody @Validated({RegesitoryPojo.forgetPassword.class}) RegesitoryPojo pojo
            ,BindingResult result) {
        // 参数验证
        super.checkBindingResult(result);

        // 调用服务
        Map<String, Object> resultData = userService.forgetPassword(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * 跳转登录
     *
     * @param pojo
     * @return 是否跳转登录成功
     * */
    @RequestMapping(value = "/transferLoginPage",method = RequestMethod.GET)
    public ResponseResult<Map<String,Object>> transferLoginPage(@RequestParam String decryptedText,@RequestParam String currDate)  {
        // 调用服务
        Map<String, Object> resultData = userService.transferLoginPage(decryptedText,currDate);

        // 返回结果
        return new ResponseResult<>(resultData);
    }

    /**
     * 跳转登录post
     *
     * @param pojo
     * @return 是否跳转登录成功
     * */
    @RequestMapping(value = "/transferLoginPage",method = RequestMethod.POST)
    public ResponseResult<Map<String,Object>> transferLoginPage(@RequestBody  UserPojo pojo) {
        // 调用服务
        Map<String, Object> resultData = userService.transferLoginPagePost(pojo);

        // 返回结果
        return new ResponseResult<>(resultData);
    }
}
