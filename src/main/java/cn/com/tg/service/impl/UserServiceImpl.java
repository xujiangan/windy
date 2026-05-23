package cn.com.tg.service.impl;

import java.util.*;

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
import cn.com.tg.service.UserService;
import cn.com.tg.utils.DateUtil;
import cn.com.tg.utils.EncryptUtil;
import cn.com.tg.utils.SmsUtil;
import cn.com.tg.utils.TokenUtils;
import cn.hutool.core.date.DateTime;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.usertype.UserType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * 用户业务逻辑实现类
 */
@Slf4j
@Service("userService")
public class UserServiceImpl extends ApiCloudServiceImpl implements UserService {

    /**
     * logback 日志
     */
    private static final Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    /**
     * 比对校验超时时间
     */
    @Value("${transfer.time}")
    private int transferTime;

    /**
     * 后台登录
     *
     * @param pojo
     * @return
     */
    @Override
    @Transactional
    public Map<String, Object> login(UserPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        UserEntity userEntity = new UserEntity();
        // 1.根据登录名查询用户账户信息
        if (pojo.getUserType() == 2 && pojo.getSendType() == 2) {
            userEntity = userRepository.getUserByPhone(pojo.getPhone());
        } else {
            userEntity = userRepository.getUserByName(pojo.getUserName());
        }

        // 2.验证平台账户存在
        if (userEntity != null) {
            // 验证码登录场景
            if (pojo.getUserType() == 2 && pojo.getSendType() == 2) {
                // 判断短信验证码是否存在
                if (StringUtils.isNotEmpty(pojo.getSmsCode())) {
                    SmsEntity smsCode = smsRepository.getSmsCode(pojo.getPhone(), 2);
                    if (null == smsCode) {
                        resultData.put("errCode", (-500));
                        resultData.put("msg", "短信验证码不存在，请重新发送");
                        return resultData;
                    }

                    if (!pojo.getSmsCode().equals(smsCode.getSmsCode())) {
                        resultData.put("errCode", (-500));
                        resultData.put("msg", "短信验证码不正确");
                        return resultData;
                    }
                    // 生产token
                    String token = TokenUtils.token(pojo.getUserName(), pojo.getSmsCode());
                    userEntity.setAccessToken(token);
                    resultData.put("data", userEntity);
                    return resultData;
                }
            }

            // 2验证密码是否为空
            if (StringUtils.isEmpty(pojo.getPassword())) {
                resultData.put("errCode", ApiCloudConstant.WARN_UPDATE_SYS_ADMIN_PASSWORD_ERROR);
                resultData.put("msg", CodeConstant.WARN_UPDATE_SYS_ADMIN_PASSWORD_ERROR_STR);
                return resultData;
            }

            // 2.2 验证新旧密码是否一致
            // String newPassword = EncryptUtil.encodeByMD5(pojo.getPassword());
            if (!userEntity.getPassword().equals(pojo.getPassword())) {
                resultData.put("errCode", ApiCloudConstant.WARN_SYS_ADMIN_INPUT_PASSWORD_ERROR);
                resultData.put("msg", CodeConstant.WARN_UPDATE_SYS_ADMIN_PASSWORD_ERROR_STR);
                return resultData;
            }

            // 验证手机号是否一致
            if (pojo.getUserType() == 2 && pojo.getSendType() == 2) {
                if (!userEntity.getPhone().equals(pojo.getPhone())) {
                    resultData.put("errCode", -10019);
                    resultData.put("msg", "该账户手机号未注册");
                    return resultData;
                }
            }

            if (pojo.getUserType() == 1) {
                if (null == userEntity.getDepartmentId()) {
                    resultData.put("errCode", -10020);
                    resultData.put("msg", "该账户没有绑定部门,请核查账户类型是否为部门账户");
                    return resultData;
                }
                // 查询部门信息
                DepartmentEntity department = departmentRepository.getByIdI(DepartmentEntity.class, userEntity.getDepartmentId());
                if (department != null) {
                    userEntity.setDepartmentName(department.getName());
                }
            } else {
                if (null == userEntity.getEnterpriseId()) {
                    resultData.put("errCode", -10020);
                    resultData.put("msg", "该账户不是企业账户，无法登录");
                    return resultData;
                }
                // 查询企业信息
                EnterpriseEntity department = enterpriseRepository.getByIdI(EnterpriseEntity.class, userEntity.getEnterpriseId());
                if (department != null) {
                    userEntity.setEnterpriseName(department.getEname());
                }
            }


            // 生产token
            String token = TokenUtils.token(pojo.getUserName(), pojo.getPassword());
            userEntity.setAccessToken(token);
            resultData.put("data", userEntity);
            return resultData;
        }

        // 3.返回登录结果
        resultData.put("errCode", (-10016));
        resultData.put("msg", "登录账户不存在");
        return resultData;
    }

    /**
     * 新增用户
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> addUser(UserPojo pojo) {
        Integer result = 0;
        Map<String, Object> resultData = new HashMap<>(16);
        // 查询用户是否存在
        UserEntity userByName = userRepository.getUserByName(pojo.getUserName());
        if (userByName != null) {
            throw new ApplicationException(-10022, "该登录账户已存在");
        }

        // 查询手机号是否存在
        UserEntity userPhone = userRepository.getUserByPhone(pojo.getPhone());
        if (userPhone != null && userPhone.getPhone().equals(pojo.getPhone())) {
            throw new ApplicationException(-10024, "手机号已被添加");
        }

        // 判断是否为部门用户
        if (pojo.getUserType() == 1) {
            result = userRepository.saveI(assemblyAddUserPojo(pojo));
        } else {
            resultData.put("errCode", (-10023));
            resultData.put("msg", "用户管理不能新增企业账户!");
        }
        if (result <= 0) {
            resultData.put("errCode", (-10020));
            resultData.put("msg", "新增用户失败!");
        }
        return resultData;
    }

    /**
     * 编辑用户
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> editUser(UserPojo pojo) {
        // by lixingxing

        Map<String, Object> resultData = new HashMap<>(16);
        UserEntity userById = userRepository.getByIdI(UserEntity.class, pojo.getUserId());
        if (userById == null) {
            throw new ApplicationException(-10024, "用户不存在");
        }

        // 查询用户是否存在
        UserEntity userByName = userRepository.getUserByName(pojo.getUserName());
        if (userByName != null) {
            // 判断当前用户是否是自己
            if (!userByName.getUserName().equals(pojo.getUserName())) {
                // 查询手机号是否存在
                UserEntity userPhone = userRepository.getUserByPhone(pojo.getPhone());
                if (userPhone != null && userPhone.getPhone().equals(pojo.getPhone())) {
                    throw new ApplicationException(-10024, "手机号已被添加");
                }
            }
        }

        userRepository.saveOrUpdate(assemblyUpdateUserPojo(pojo));
        // 企业用户
        if (pojo.getUserType() == 2) {
            enterpriseRepository.saveOrUpdate(assembleUpdateEnterPojo(pojo));
        }


        return resultData;
    }

    /**
     * 企业注册
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> regesitory(RegesitoryPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        // 查询用户是否存在
        UserEntity userByName = userRepository.getUserByName(pojo.getUserName());
        if (userByName != null) {
            throw new ApplicationException(-10032, "用户名称已经注册，请核实");
        }

        // 查询手机号是否存在
        UserEntity userPhone = userRepository.getUserByPhone(pojo.getEnterprisePhone());
        if (userPhone != null && userPhone.getPhone().equals(pojo.getEnterprisePhone())) {
            throw new ApplicationException(-10033, "手机号已被添加");
        }

        // 验证码登录场景
        if (pojo.getSendType() == 1) {
            // 判断短信验证码是否存在
            if (StringUtils.isNotEmpty(pojo.getSmsCode())) {
                SmsEntity smsCode = smsRepository.getSmsCode(pojo.getEnterprisePhone(), 1);
                if (null == smsCode) {
                    resultData.put("errCode", (-500));
                    resultData.put("msg", "短信验证码不存在，请重新发送");
                    return resultData;
                }

                if (!pojo.getSmsCode().equals(smsCode.getSmsCode())) {
                    resultData.put("errCode", (-500));
                    resultData.put("msg", "短信验证码不正确");
                    return resultData;
                }
            }
        }

        // 插入企业信息表
        EnterpriseEntity enterpriseEntity = new EnterpriseEntity();
        // 法人
        enterpriseEntity.setUserName(pojo.getUserName());
        // 企业名称
        enterpriseEntity.setEname(pojo.getEname());
        // 手机号
        if (StringUtils.isNotEmpty(pojo.getEnterprisePhone())) {
            enterpriseEntity.setContact(pojo.getEnterprisePhone());
        }

        // 机构码
        if (StringUtils.isNotEmpty(pojo.getCodeNum())) {
            enterpriseEntity.setCodeNum(pojo.getCodeNum());
        }

        // 地址
        if (StringUtils.isNotEmpty(pojo.getAddress())) {
            enterpriseEntity.setAddress(pojo.getAddress());
        }
        enterpriseEntity.setDeleted(0);
        enterpriseEntity.setCreateTime(new DateTime());
        enterpriseEntity.setUpdateTime(new DateTime());
        Integer enterpriseResult = enterpriseRepository.saveI(enterpriseEntity);

        // 先插入用户账户表
        UserEntity userEntity = new UserEntity();
        // 企业账户就是手机号
        userEntity.setUserName(pojo.getEnterprisePhone());
        // 企业名称
        userEntity.setAccountName(pojo.getEname());
        //userEntity.setPassword(EncryptUtil.encodeByMD5(pojo.getPassword()));
        // 密码
        userEntity.setPassword((pojo.getPassword()));
        // 手机号
        if (StringUtils.isNotEmpty(pojo.getEnterprisePhone())) {
            userEntity.setPhone(pojo.getEnterprisePhone());
        }
        // 企业权限
        userEntity.setRoleId(3);
        // 企业id
        userEntity.setEnterpriseId(enterpriseResult);
        // 企业用户
        userEntity.setUserType(2);
        userEntity.setDeleted(0);
        userEntity.setCreateTime(new DateTime());
        userEntity.setUpdateTime(new DateTime());
        Integer userResult = userRepository.saveI(userEntity);
        if (userResult <= 0 || enterpriseResult <= 0) {
            resultData.put("errCode", (-10031));
            resultData.put("msg", "注册失败!");
        } else {
            resultData.put("data", userEntity);
        }
        return resultData;
    }

    /**
     * 组装新增用户参数
     *
     * @param pojo
     * @return
     */
    private UserEntity assemblyAddUserPojo(UserPojo pojo) {
        UserEntity userEntity = new UserEntity();
        userEntity.setUserName(pojo.getUserName());
        userEntity.setAccountName(pojo.getAccountName());
        userEntity.setPassword(pojo.getPassword());
        userEntity.setPhone(pojo.getPhone());
        if (pojo.getUserType() == 1) {
            if (pojo.getDepartmentId() == 1) {
                userEntity.setRoleId(1);
            } else {
                userEntity.setRoleId(2);
            }
            userEntity.setDepartmentId(pojo.getDepartmentId());

        }
        if (pojo.getUserType() == 2) {
            userEntity.setRoleId(3);
            userEntity.setEnterpriseId(pojo.getEnterpriseId());
        }
        userEntity.setUserType(pojo.getUserType());
        // 默认2

        userEntity.setDeleted(0);
        userEntity.setCreateTime(new DateTime());
        userEntity.setUpdateTime(new DateTime());
        return userEntity;
    }

    /**
     * 组装修改用户参数
     *
     * @param pojo
     * @return
     */
    private UserEntity assemblyUpdateUserPojo(UserPojo pojo) {
        // by lixingxing
        UserEntity userByName = userRepository.getByIdI(UserEntity.class, pojo.getUserId());

        userByName.setAccountName(pojo.getAccountName());
        userByName.setPhone(pojo.getPhone());
        userByName.setPassword(pojo.getPassword());
        userByName.setUserType(pojo.getUserType());
        if (pojo.getUserType() == 1) {
            userByName.setUserName(pojo.getUserName());
            userByName.setDepartmentId(pojo.getDepartmentId());
        }
        if (pojo.getUserType() == 2) {
            userByName.setUserName(pojo.getPhone());
            userByName.setEnterpriseId(pojo.getEnterpriseId());
        }
        userByName.setUpdateTime(new DateTime());
        return userByName;
    }

    /**
     * 组装修改企业信息参数
     */
    private EnterpriseEntity assembleUpdateEnterPojo(UserPojo pojo) {
        EnterpriseEntity entity = null;

        // 查询企业信息
        entity = enterpriseRepository.getByIdI(EnterpriseEntity.class, pojo.getEnterpriseId());
        if (entity == null) {
            entity = new EnterpriseEntity();
        }
        entity.setId(pojo.getEnterpriseId());
        // 法人名称对应用户名
        entity.setUserName(pojo.getAccountName());
        entity.setContact(pojo.getPhone());
        entity.setUpdateTime(new Date());
        return entity;
    }

    /**
     * 查询用户列表
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> getUserList(UserPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        List<Map<String, Object>> userList = new ArrayList<>();

        // 根据条件获取人员列表总数
        int totalCount = userRepository.getUserCount(pojo);
        resultData.put("totalCount", totalCount);
        if (totalCount > 0) {
            // 根据条件获取人员列表
            userList = userRepository.getUserList(pojo);
        }
        resultData.put("list", userList);
        return resultData;
    }

    /**
     * 删除用户
     *
     * @param userId
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> deleteByUserId(Integer userId) {
        Map<String, Object> resultData = new HashMap<>();
        // 根据用户id删除用户信息
        int result = userRepository.deleteByUserId(userId);
        if (result <= 0) {
            resultData.put("errCode", (-10019));
            resultData.put("msg", "删除用户失败!");
        }
        return resultData;
    }

    /**
     * 手机验证码发送
     *
     * @param pojo
     * @return
     */
    @Transactional
    @Override
    public Map<String, Object> sendSms(SmsPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);
        try {
            // 开始发送短信
            if (StringUtils.isEmpty(pojo.getPhone()) || pojo.getPhone().length() != 11) {
                resultData.put("errCode", (-10079));
                resultData.put("msg", "请传入正确手机号！");
                return resultData;
            }

            SmsEntity sms = smsRepository.getSmsCode(pojo.getPhone(), pojo.getSendType());
            if (sms != null) {
                // 判断上一次的时间
                long time = sms.getCreateTime().getTime();
                long currTime = System.currentTimeMillis();
                if ((currTime - time) < 1 * 60 * 1000L) {
                    resultData.put("errCode", (-10078));
                    resultData.put("msg", "短信请求太频繁，请稍后再试！");
                    return resultData;
                }
            }

            String smsCode = SmsUtil.generatorRandomNUmber();
            SmsUtil.sendCode(pojo.getPhone(), smsCode);

//            // 记录短信验证码
            SmsEntity smsEntity = new SmsEntity();
            smsEntity.setSmsCode(smsCode);
            smsEntity.setPhone(pojo.getPhone());
            smsEntity.setSendType(pojo.getSendType());
            smsEntity.setCreateTime(new DateTime());
            smsEntity.setUpdateTime(new DateTime());
            smsRepository.saveI(smsEntity);
            resultData.put("code", (200));
            resultData.put("msg", "发送短信成功!");

        } catch (Exception e) {
            logger.error("手机短信发送接口异常", e);
            resultData.put("errCode", (-10080));
            resultData.put("msg", "发送短信异常");
        }

        return resultData;
    }


    /**
     * 忘记密码
     * 1. 验证是否注册
     * 2. 验证是否企业用户
     * 3. 发短信验证吗
     * 4. 重置密码
     */
    @Transactional
    @Override
    public Map<String, Object> forgetPassword(RegesitoryPojo regesitoryPojo) {
        Map<String, Object> resultData = new HashMap<>(16);

        // 根据手机号验证是否注册过
        UserEntity user = userRepository.getUserByPhone(regesitoryPojo.getEnterprisePhone());
        if (user != null) {
            // 判断是否为企业用户
            if (2 != user.getUserType()) {
                throw new ApplicationException(-10032, "该手机号已被非企业用户占用，请核实");
            }
        } else {
            throw new ApplicationException(-10032, "该用户未注册，请先注册");
        }

        // 判断短信验证码是否存在
        boolean flag = getStringObjectMap(regesitoryPojo, 3, resultData);

        if (flag) {
            // 重置密码 (根据用户手机号)
            user.setPassword(regesitoryPojo.getPassword());
            user.setUpdateTime(new DateTime());
            userRepository.update(user);
        }
        return resultData;
    }

    /**
     * 跳转登录
     * <p>
     * 1. 解密，获得手机号和日期参数；
     * 2. 比对日期是否一致；
     * 3. 与当前时间比不能超过五分钟；
     * 4. 拿到手机号到我们数据库里判断用户是否存在；
     * 5. 存在的用户判断是否登录过（session中是否有token, token是否过期）
     */
    @Transactional
    @Override
    public Map<String, Object> transferLoginPage(String decryptedText, String currDate) {
        Map<String, Object> resultData = new HashMap<>(16);

        // 验证获取需要待解密的字符串
        if (StringUtils.isEmpty(decryptedText)) {
            resultData.put("errCode", (-500));
            resultData.put("msg", "未获取到需要解密的字符串");
            return resultData;
        }

        try {
            // 开始对解密字符串进行解密
            String splitString = EncryptUtil.decryptByPrivateKey(decryptedText.replace(" ", "+"));
            // 按照,分割手机号和时间
            if (StringUtils.isEmpty(splitString)) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "解密后的用户信息不存在");
                return resultData;
            }

            // 如18612439614,20240912114544
            String[] splitStringArray = splitString.split(",");
            // 手机号
            String phone = splitStringArray[0];
            // 解密时间
            String decryptedTime = splitStringArray[1];
            // 解密时间与请求时间进行比较，是否一致
            if (!decryptedTime.equals(currDate)) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "解密时间与请求时间不一致");
                return resultData;
            }

            // 解密时间与当前时间是否超过5分钟
            String decryptedTimeNew = DateUtil.strToStrDate(decryptedTime);
            long culucateNumber = DateUtil.getIntevalMinutes1(decryptedTimeNew);
            if (culucateNumber > transferTime) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "登录超时,请重试");
                return resultData;
            }

            // 根据手机号判断账户是否存在
            UserEntity user = userRepository.getUserByPhone(phone);
            if (user == null) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "登录账户不存在");
                return resultData;
            }

            // 生产token
            String token = TokenUtils.token(user.getUserName(), user.getPassword());
            user.setAccessToken(token);

            // 判断用户token是否存在
            if (StringUtils.isEmpty(token)) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "登录账户不存在");
                return resultData;
            }

            // 验证token是否超时
            boolean verify = TokenUtils.verify(token);
            if (!verify) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "登录账户token已超时");
                return resultData;
            }

            // 登录成功返回登录信息
            resultData.put("data", user);
        } catch (Exception ex) {
            logger.error("跳转登录异常", ex);
            resultData.put("errCode", (-500));
            resultData.put("msg", "跳转登录异常");
            return resultData;
        }
        return resultData;
    }

    /**
     * 跳转登录
     * <p>
     * 1. 解密，获得手机号和日期参数；
     * 2. 比对日期是否一致；
     * 3. 与当前时间比不能超过五分钟；
     * 4. 拿到手机号到我们数据库里判断用户是否存在；
     * 5. 存在的用户判断是否登录过（session中是否有token, token是否过期）
     */
    @Transactional
    @Override
    public Map<String, Object> transferLoginPagePost(UserPojo pojo) {
        Map<String, Object> resultData = new HashMap<>(16);

        // 验证获取需要待解密的字符串
        if (StringUtils.isEmpty(pojo.getDecryptedText())) {
            resultData.put("errCode", (-500));
            resultData.put("msg", "未获取到需要解密的字符串");
            return resultData;
        }

        try {
            // 开始对解密字符串进行解密
            String splitString = EncryptUtil.decryptByPrivateKey(pojo.getDecryptedText());
            // 按照,分割手机号和时间
            if (StringUtils.isEmpty(splitString)) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "解密后的用户信息不存在");
                return resultData;
            }

            // 如18612439614,20240912114544
            String[] splitStringArray = splitString.split(",");
            // 手机号
            String phone = splitStringArray[0];
            // 解密时间
            String decryptedTime = splitStringArray[1];
            // 解密时间与请求时间进行比较，是否一致
            if (!decryptedTime.equals(pojo.getCurrDate())) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "解密时间与请求时间不一致");
                return resultData;
            }

//            // 解密时间与当前时间是否超过5分钟
            String decryptedTimeNew = DateUtil.strToStrDate(decryptedTime);
            long culucateNumber = DateUtil.getIntevalMinutes1(decryptedTimeNew);
            if (culucateNumber > transferTime) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "登录超时,请重试");
                return resultData;
            }

            // 根据手机号判断账户是否存在
            UserEntity user = userRepository.getUserByPhone(phone);
            if (user == null) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "登录账户不存在");
                return resultData;
            }

            // 生产token
            String token = TokenUtils.token(user.getUserName(), user.getPassword());
            user.setAccessToken(token);

            // 判断用户token是否存在
            if (StringUtils.isEmpty(token)) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "登录账户不存在");
                return resultData;
            }

            // 验证token是否超时
            boolean verify = TokenUtils.verify(token);
            if (!verify) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "登录账户token已超时");
                return resultData;
            }

            // 登录成功返回登录信息
            resultData.put("data", user);
        } catch (Exception ex) {
            logger.error("跳转登录异常", ex);
            resultData.put("errCode", (-500));
            resultData.put("msg", "跳转登录异常");
            return resultData;
        }
        return resultData;
    }

    /**
     * 验证短信验证码 公用
     */
    private boolean getStringObjectMap(RegesitoryPojo regesitoryPojo, int sendType, Map<String, Object> resultData) {
        if (StringUtils.isNotEmpty(regesitoryPojo.getSmsCode())) {
            SmsEntity smsCode = smsRepository.getSmsCode(regesitoryPojo.getEnterprisePhone(), sendType);
            if (null == smsCode) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "短信验证码不存在，请重新发送");
                return false;
            }

            assert smsCode != null;
            if (!regesitoryPojo.getSmsCode().equals(smsCode.getSmsCode())) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "短信验证码不正确");
                return false;
            }

            // 判断上一次的时间
            long time = smsCode.getCreateTime().getTime();
            long currTime = System.currentTimeMillis();
            if ((currTime - time) > 5 * 60 * 1000L) {
                resultData.put("errCode", (-500));
                resultData.put("msg", "验证码已超时，请重新请求验证码");
                return false;
            }

            return true;
        } else {
            resultData.put("errCode", (-500));
            resultData.put("msg", "请传入验证码");
            return false;
        }
    }
}
